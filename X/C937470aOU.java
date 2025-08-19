package X;

import Y.AObjectS116S0000000_22;
import Y.AObjectS191S0200000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.AwemeEnterParam;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam;
import com.ss.android.ugc.aweme.live.combine.roomenter.inspect.ParamInspectorManager;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aOU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937470aOU implements InterfaceC937570aOe {
    public final void LJ(Context context) {
        LiveHostOuterService.LJ().LJJJJJL(context);
    }

    public static void LIZ(Bundle bundle) {
        if (bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L) < 0) {
            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        }
    }

    public final void LIZJ(C923160a1P c923160a1P) {
        AbstractC923170a1Q abstractC923170a1Q;
        boolean z;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        String strValueOf = String.valueOf(c923160a1P.LIZIZ.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFromMerge=");
        String str = c923160a1P.LIZIZ.LJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        LiveFeedMainMonitor.printFeedLog("feed", "enterRoom", strValueOf, "", "", StringBuilderCache.release(sb));
        if (!LivePluginInstallOpt.LIZ() && ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS116S0000000_22(2))).booleanValue() && !iLiveOuterServiceLLLLLLIL.isLiveAvailable() && c923160a1P.LJ) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true);
            C1EWF.LIZIZ(4, "LiveEnterRoom", "pluginDownLoad");
            Context context = c923160a1P.LIZJ;
            Intrinsics.checkNotNullParameter(iLiveSDKService, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            C937290aOC c937290aOC = new C937290aOC(context, iLiveSDKService);
            ((InterfaceC937240aO7) ServiceCache.LIZIZ(InterfaceC937240aO7.class)).downLoadLivePlugin(c937290aOC.LIZ, c937290aOC.LIZIZ, new AObjectS191S0200000_19(c923160a1P, this, 9));
            return;
        }
        Bundle bundle = c923160a1P.LIZIZ();
        C1EWF.LIZIZ(4, "LiveEnterRoom", "enter_middle");
        Lazy lazy2 = ParamInspectorManager.LIZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        loop0: while (true) {
            boolean z2 = true;
            for (InterfaceC937510aOY interfaceC937510aOY : (List) ParamInspectorManager.LIZ.getValue()) {
                if (interfaceC937510aOY.LIZ(c923160a1P)) {
                    boolean zLIZIZ = interfaceC937510aOY.LIZIZ(bundle, c923160a1P);
                    if (!z2 || !zLIZIZ) {
                        z2 = false;
                    }
                }
            }
        }
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        if (LivePluginInstallOpt.LIZ() && !iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LiveWatcherUtils.enterRoom   ");
            String str2 = abstractC922680a0d.LJ;
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append("   ");
            String str3 = abstractC922680a0d.LJFF;
            if (str3 == null) {
                str3 = "";
            }
            sb2.append(str3);
            C1EWF.LIZIZ(4, "LivePluginInstallOpt", StringBuilderCache.release(sb2));
            iLiveOuterServiceLLLLLLIL.LJJJLZIJ(c923160a1P.LIZJ, Long.valueOf(abstractC922680a0d.LIZ), "", bundle);
            return;
        }
        if (C928740aAP.LIZIZ(abstractC922680a0d.LIZ)) {
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LJ(c923160a1P.LIZJ);
            String strValueOf2 = String.valueOf(c923160a1P.LIZIZ.LIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enterFromMerge=");
            String str4 = c923160a1P.LIZIZ.LJ;
            if (str4 == null) {
                str4 = "";
            }
            sb3.append(str4);
            LiveFeedMainMonitor.LIZ("feed", "enterDetailActivity", strValueOf2, "", StringBuilderCache.release(sb3));
            return;
        }
        for (int i = 0; i < ActivityStack.getActivityStack().length; i++) {
        }
        View view = c923160a1P.LIZLLL;
        if (view != null) {
            Context context2 = c923160a1P.LIZJ;
            long j = abstractC922680a0d.LIZ;
            int i2 = LivePlayActivity.R;
            if (C1409160mfH.LIZ()) {
                C937580aOf.LIZ(context2, j, bundle, view);
                return;
            }
            if (!C937480aOV.LIZ(context2, j, bundle)) {
                C1EWD.LIZJ(4, "LiveEnterRoom", "preEnterRoomCheck 拦截");
                return;
            }
            LivePlayActivity.w4(bundle);
            if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
                z = true;
            } else {
                z = false;
            }
            ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
            if (iLiveHostOuterServiceLJ != null && iLiveHostOuterServiceLJ.isTeenModeON()) {
                Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                String string = bundle2.getString("enter_from_merge", "");
                String string2 = bundle2.getString("enter_method", "");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("enter_from_merge", string);
                    jSONObject.put("enter_method", string2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv24", "st", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LivePlayActivity.Q = jCurrentTimeMillis;
            bundle.putLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", jCurrentTimeMillis);
            bundle.putInt("personalized_feed_backend_index", 0);
            String string3 = bundle.getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
            if (!LiveHostOuterService.LJ().isEnableShowTeenageTip()) {
                Intent intent = new Intent(context2, (Class<?>) LivePlayActivity.class);
                if (IndependentTaskManager.LIZ.isMultiTaskOpen()) {
                    intent = new Intent(context2, (Class<?>) LivePlayShadowActivity.class);
                }
                intent.putExtra("room_id", j);
                intent.putExtra("live_play_params", bundle);
                intent.putExtra("backurl", bundle.getString("backUrl"));
                if (!TextUtils.isEmpty(string3)) {
                    intent.putExtra("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", string3);
                }
                int i3 = bundle.getInt("live.intent.extra.BACK_TAB_INDEX", -1);
                if (i3 >= 0) {
                    intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", C1271850j5o.LIZ(Integer.valueOf(i3)));
                    intent.putExtra("route_cid", "LivePlayActivity_start_4_back_tab_index");
                }
                if (bundle.containsKey("live.intent.extra.BACK_TAB_ID")) {
                    intent.putExtra("live.intent.extra.BACK_TAB_ID", bundle.getString("live.intent.extra.BACK_TAB_ID", null));
                }
                if (bundle.containsKey("template_id")) {
                    intent.putExtra("template_id", bundle.getString("template_id", null));
                }
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                Live.getService().preCreateSurface(context2, j, bundle);
                Live.getService().prePullStream(j, bundle);
                if (z && !bundle.getBoolean("live.intent.extra.EXTRA_VS_PRELOAD_IGNORED", false) && !bundle.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false)) {
                    Live.getService().getReplayPlayService().LIZ(j, bundle);
                }
                intent.putExtra("live_start_from_normal_model_flag", true);
                try {
                    ContextCompat.startActivity(context2, intent, ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv24", "st", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                }
                LivePlayActivity.r4(j, bundle);
                return;
            }
            if (!TextUtils.equals(bundle.getString("enter_method", ""), "push")) {
                return;
            }
            C930890aDs.LJIILJJIL(j, bundle.getString("anchor_id", ""), "user_is_teen_mode");
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (abstractC923170a1Q = c923160a1P.LIZ) != null && (abstractC923170a1Q instanceof C923190a1S)) {
            liveService.processPicoRoom(((C923190a1S) abstractC923170a1Q).LIZ, c923160a1P.LIZJ);
        }
        LivePlayActivity.L4(abstractC922680a0d.LIZ, bundle, c923160a1P.LIZJ);
    }

    public final void LJI(C937490aOW c937490aOW, Bundle bundle) {
        if (c937490aOW.LIZJ.intValue() == 16) {
            C858630XfW.LIZIZ("该节目暂时无法播放");
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("live.intent.extra.ITEM_ID", c937490aOW.LIZIZ);
        Integer num = c937490aOW.LIZJ;
        if (num != null) {
            bundle2.putInt("live.intent.extra.ITEM_TYPE", num.intValue());
        }
        String str = c937490aOW.LIZLLL;
        if (str != null) {
            bundle2.putString("live.intent.extra.VIDEO_MODEL", str);
        }
        Boolean bool = c937490aOW.LJ;
        if (bool != null) {
            bundle2.putBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", bool.booleanValue());
        }
        Long l = c937490aOW.LJFF;
        if (l != null) {
            bundle2.putLong("live.intent.extra.VS_SHOW_WATCH_RECORD", l.longValue());
        }
        int i = c937490aOW.LJII;
        if (i >= 0) {
            bundle2.putInt("live.intent.extra.POSITION", i);
        }
        Bundle bundle3 = c937490aOW.LJI;
        if (bundle3 != null) {
            bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        LIZ(bundle2);
        LivePlayActivity.L4(c937490aOW.LIZIZ, bundle2, c937490aOW.LIZ);
    }

    public final void LJIIIIZZ(C937500aOX c937500aOX, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putLong("live.intent.extra.ITEM_ID", c937500aOX.LIZIZ);
        bundle2.putInt("live.intent.extra.ITEM_TYPE", 25);
        bundle2.putLong("multitab_select_tabid", 0L);
        String str = c937500aOX.LIZJ;
        if (str != null) {
            bundle2.putString("live.intent.extra.VIDEO_MODEL", str);
        }
        Boolean bool = c937500aOX.LIZLLL;
        if (bool != null) {
            bundle2.putBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", bool.booleanValue());
        }
        Long l = c937500aOX.LJ;
        if (l != null) {
            bundle2.putLong("live.intent.extra.VS_SHOW_WATCH_RECORD", l.longValue());
        }
        int i = c937500aOX.LJI;
        if (i >= 0) {
            bundle2.putInt("live.intent.extra.POSITION", i);
        }
        Bundle bundle3 = c937500aOX.LJFF;
        if (bundle3 != null) {
            bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        }
        bundle2.putAll(bundle);
        LIZ(bundle2);
        LivePlayActivity.L4(c937500aOX.LIZIZ, bundle2, c937500aOX.LIZ);
    }

    public final AbstractC922670a0c LIZIZ(AbstractC923170a1Q enterDataSource, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterDataSource, "enterDataSource");
        if (enterDataSource instanceof C923180a1R) {
            C923180a1R c923180a1R = (C923180a1R) enterDataSource;
            AwemeEnterParam awemeEnterParam = new AwemeEnterParam(c923180a1R.LIZ);
            C923100a1J.LIZ(awemeEnterParam, c923180a1R.LIZ, str, str2);
            return awemeEnterParam;
        }
        if (enterDataSource instanceof C923200a1T) {
            C923200a1T c923200a1T = (C923200a1T) enterDataSource;
            C921610Zyu c921610Zyu = new C921610Zyu(c923200a1T.LIZ);
            C923100a1J.LIZ(c921610Zyu, c923200a1T.LIZ, str, str2);
            return c921610Zyu;
        }
        if (enterDataSource instanceof C923210a1U) {
            C923210a1U c923210a1U = (C923210a1U) enterDataSource;
            final long j = c923210a1U.LIZ;
            AbstractC922670a0c abstractC922670a0c = new AbstractC922670a0c(j) { // from class: X.0Zz6
                @Override // X.AbstractC922680a0d
                public final String LIZIZ() {
                    return null;
                }

                {
                    this.LIZ = j;
                }
            };
            C923100a1J.LIZ(abstractC922670a0c, Long.valueOf(c923210a1U.LIZ), str, str2);
            return abstractC922670a0c;
        }
        if (enterDataSource instanceof C923190a1S) {
            C923190a1S c923190a1S = (C923190a1S) enterDataSource;
            LiveRoomEnterParam liveRoomEnterParam = new LiveRoomEnterParam(c923190a1S.LIZ);
            C923100a1J.LIZ(liveRoomEnterParam, c923190a1S.LIZ, str, str2);
            return liveRoomEnterParam;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LJFF(Context context, long j, Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        LIZ(bundle);
        LivePlayActivity.L4(j, bundle, context);
    }

    public final void LJIIIZ(FragmentActivity fragmentActivity, User user, String str, HashMap map) {
        if (user != null) {
            if (C928740aAP.LIZIZ(user.roomId)) {
                LiveHostOuterService.LJ().LJJJJJL(fragmentActivity);
                return;
            }
            C930890aDs.LJIIIIZZ(1, user.roomId, fragmentActivity, user.getRequestId(), user.getUid(), true);
            Bundle bundle = new Bundle();
            String requestId = user.getRequestId();
            String str2 = "others_homepage";
            String str3 = "video_head";
            if (!map.isEmpty()) {
                if (!TextUtils.isEmpty((CharSequence) map.get("enter_from_merge"))) {
                    str2 = (String) map.get("enter_from_merge");
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("enter_method"))) {
                    str3 = (String) map.get("enter_method");
                }
                bundle.putBoolean("enter_from_effect_ad", true);
                bundle.putString("live_ad_type", (String) map.get("live_ad_type"));
                bundle.putString("live.intent.extra.ENTER_LIVE_EXTRA", (String) map.get("live.intent.extra.ENTER_LIVE_EXTRA"));
                HashMap map2 = new HashMap();
                map2.put("value", map.get("creative_id"));
                map2.put("log_extra", map.get("log_extra"));
                map2.put("ad_id", map.get("ad_id"));
                bundle.putSerializable("live_effect_ad_log_extra_map", map2);
                bundle.putString("live_ad_coupon_token", (String) map.get("live_ad_coupon_token"));
                bundle.putString("extra_room_business_extra", (String) map.get("extra_room_business_extra"));
                bundle.putString("search_params", (String) map.get("search_params"));
                if (TextUtils.isEmpty(requestId)) {
                    requestId = (String) map.get("live.intent.extra.REQUEST_ID");
                }
            }
            C923160a1P c923160a1P = new C923160a1P(fragmentActivity, user);
            c923160a1P.LIZ(EntranceTag.TAG_PROFILE_HEADER);
            c923160a1P.LIZLLL("previous_page", str);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = str2;
            abstractC922680a0d.LJI = requestId;
            TextUtils.equals(str, "homepage_hot");
            c923160a1P.LIZIZ.getClass();
            AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
            abstractC922680a0d2.LJFF = str3;
            abstractC922680a0d2.LJII = bundle;
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0209 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:97:0x0203, B:99:0x0209, B:100:0x020d), top: B:112:0x0203 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.app.Activity r31, android.net.Uri r32, java.lang.Boolean r33, java.lang.String r34) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937470aOU.LIZLLL(android.app.Activity, android.net.Uri, java.lang.Boolean, java.lang.String):void");
    }

    public final void LJII(FragmentActivity fragmentActivity, User user, String str, HashMap map, Bundle bundle) {
        Room roomLIZ;
        if (user != null) {
            for (int i = 0; i < ActivityStack.getActivityStack().length; i++) {
            }
            if (C928740aAP.LIZIZ(user.roomId)) {
                LiveHostOuterService.LJ().LJJJJJL(fragmentActivity);
                return;
            }
            String str2 = user.roomData;
            if (str2 != null && (roomLIZ = C290730BKy.LIZ(str2)) != null) {
                if (LiveOuterService.LLLLLLIL().LLLI().LIZ(roomLIZ.paidLiveData)) {
                    bundle.putBoolean("paid_live_temp_watch_end", true);
                }
                if (roomLIZ.isMergeVSRoom()) {
                    LiveVSLog.p.getClass();
                    bundle.putParcelable("live.intent.extra.VS_LOG_EXTRA", C930870aDq.LIZIZ(roomLIZ));
                }
                RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo;
                if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                    bundle.putString("joint_anchor_id", user.getUid());
                }
            }
            C930890aDs.LJIIIIZZ(1, user.roomId, fragmentActivity, user.getRequestId(), user.getUid(), true);
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bundle);
            C923160a1P c923160a1P = new C923160a1P(fragmentActivity, user);
            c923160a1P.LIZ(EntranceTag.TAG_PROFILE_HEADER);
            if (map != null && !map.isEmpty()) {
                bundle2.putSerializable("live_douplus_log_extra", map);
                bundle2.putBoolean("enter_from_dou_plus", true);
            }
            c923160a1P.LIZLLL("previous_page", str);
            TextUtils.equals(str, "homepage_hot");
            c923160a1P.LIZIZ.getClass();
            String requestId = user.getRequestId();
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJI = requestId;
            abstractC922680a0d.LJII = bundle2;
            String string = bundle.getString("enter_method");
            if (string != null && string.equals("related_room")) {
                AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
                abstractC922680a0d2.LJFF = "related_room";
                abstractC922680a0d2.LJ = "related_room";
            } else {
                AbstractC922680a0d abstractC922680a0d3 = c923160a1P.LIZIZ;
                abstractC922680a0d3.LJFF = "others_photo";
                abstractC922680a0d3.LJ = "others_homepage";
            }
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }
}
