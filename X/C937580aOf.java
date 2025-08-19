package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LivePlayActivityV2;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937580aOf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, long j, Bundle bundle, View view) throws JSONException {
        String string;
        ILiveMiscService iLiveMiscServiceLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LiveFeedMainMonitor.printFeedLog("feed", "playActivityStart", String.valueOf(j), "", "", "mEnterFrom");
        if (!C937480aOV.LIZ(context, j, bundle)) {
            C1EWD.LIZJ(4, "LiveEnterRoom", "preEnterRoomCheck 拦截");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bundle.putLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", jCurrentTimeMillis);
        if (C276370Alc.LIZ) {
            String strLIZJ = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_STREAM_DATA");
            if (!TextUtils.isEmpty(strLIZJ)) {
                bundle.remove("live.intent.extra.PULL_STREAM_DATA");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_STREAM_DATA", new BinderC280170Ark(strLIZJ));
            }
            Serializable serializableLIZIZ = C276370Alc.LIZIZ(bundle);
            if (serializableLIZIZ != null && (serializableLIZIZ instanceof StreamUrl)) {
                bundle.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new BinderC280170Ark(serializableLIZIZ));
            }
            String strLIZJ2 = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_SHARE_URL");
            if (!TextUtils.isEmpty(strLIZJ2)) {
                bundle.remove("live.intent.extra.PULL_SHARE_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(strLIZJ2));
            }
        }
        bundle.putInt("personalized_feed_backend_index", 0);
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        Intrinsics.checkNotNullExpressionValue(iLiveHostOuterServiceLJ, "getService(...)");
        if (iLiveHostOuterServiceLJ.isTeenModeON()) {
            Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            Intrinsics.checkNotNull(bundle2);
            String string2 = bundle2.getString("enter_from_merge", "");
            String string3 = bundle2.getString("enter_method", "");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from_merge", string2);
                jSONObject.put("enter_method", string3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sce.liv274", "pre1bun", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (C912940Zkv.LIZJ() != null && (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) != null) {
                iLiveMiscServiceLIZJ.monitorStatus("ttlive_teenmode_live_start_monitor", 1, jSONObject);
            }
        }
        Intent intent = new Intent(context, (Class<?>) LivePlayActivityV2.class);
        intent.putExtra("room_id", j);
        intent.putExtra("live_play_params", bundle);
        intent.putExtra("backurl", bundle.getString("backUrl"));
        intent.putExtra("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", jCurrentTimeMillis);
        boolean z = context instanceof Activity;
        if (!z) {
            intent.addFlags(268435456);
        }
        String string4 = bundle.getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
        if (!TextUtils.isEmpty(string4)) {
            intent.putExtra("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", string4);
        }
        Intrinsics.checkNotNull(intent);
        int i = bundle.getInt("live.intent.extra.BACK_TAB_INDEX", -1);
        if (i >= 0) {
            intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", C1271850j5o.LIZ(Integer.valueOf(i)));
            intent.putExtra("route_cid", "LivePlayActivityScene_businessIntent");
        }
        String string5 = null;
        if (bundle.containsKey("live.intent.extra.BACK_TAB_ID")) {
            intent.putExtra("live.intent.extra.BACK_TAB_ID", bundle.getString("live.intent.extra.BACK_TAB_ID", null));
        }
        if (bundle.containsKey("template_id")) {
            intent.putExtra("template_id", bundle.getString("template_id", null));
        }
        if (z && !TextUtils.isEmpty(bundle.getString("key_extra_origin_schema"))) {
            DeeplinkVendorHelper.LIZ(DeeplinkHandlerActivityLaunchOptimizeExp.LIZ(), context, intent, Uri.parse(bundle.getString("key_extra_origin_schema", "")));
        }
        if (!AppContextManager.INSTANCE.isDouyinLite() || !SettingsManager.getInstance().getBooleanValue("live_close_pre_create_surface", false)) {
            Live.getService().preCreateSurface(context, j, bundle);
        }
        Live.getService().prePullStream(j, bundle);
        if (!bundle.getBoolean("live_reenter_room", false)) {
            Live.getService().roomService().preEnterRoom(j, bundle);
        }
        Live.getService().roomService().prepareLiveFeedCache(j, bundle);
        if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
            if (!bundle.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false) && !bundle.getBoolean("live.intent.extra.EXTRA_VS_PRELOAD_IGNORED", false)) {
                Live.getService().getReplayPlayService().LIZ(j, bundle);
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("live.intent.extra.BG_URLS");
            if (stringArrayList != null && !stringArrayList.isEmpty()) {
                Live.getService().prepareReplayBackground(j, new ImageModel(null, stringArrayList));
            }
        }
        if (view == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            try {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                ContextCompat.startActivity(context, intent, c1eaqLIZ.toBundle());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.sce.liv274", "stplac", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        }
        try {
            Bundle bundle3 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle3 != null) {
                string = bundle3.getString("enter_from_merge", "");
                string5 = bundle3.getString("enter_method", "");
            } else {
                string = null;
            }
            C1131504Ny.LIZIZ(new C04O1(Boolean.TRUE, string5, string));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.sce.liv274", "rmo", "java/lang/Exception", ProfileManager.VERSION);
            C1131504Ny.LIZIZ(new C04O1(Boolean.FALSE, "", ""));
        }
    }
}
