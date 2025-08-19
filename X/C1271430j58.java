package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.experiment.DeeplinkFeedRequestOptimExperiment;
import com.ss.android.ugc.aweme.backflow.service.DefaultVideoShareForceInsertService;
import com.ss.android.ugc.aweme.backflow.service.IVideoShareForceInsertService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271430j58 extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "AwemeDetailCommand";
    }

    public static Intent LIZIZ(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity);
        mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
        mainActivityIntent.putExtra("tab", -1);
        return mainActivityIntent;
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(host);
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "aweme/push_detail");
    }

    public static Intent LIZ(Context activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentBuildIntent = SmartRouter.buildRoute(activity, "//detail").buildIntent();
        intentBuildIntent.putExtra("from_adsapp_activity", true);
        intentBuildIntent.putExtra("from_uid", uri.getQueryParameter("from_uid"));
        return intentBuildIntent;
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Context context1, Uri uri, String host, String path, String fromTokenType, boolean z) throws JSONException {
        Intent intentLIZ;
        IVideoShareForceInsertService iVideoShareForceInsertServiceLIZ;
        String queryParameter;
        Intrinsics.checkNotNullParameter(context1, "context1");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        JSONObject jSONObject = new JSONObject();
        if (Intrinsics.areEqual(uri.getQueryParameter("is_l_push"), ProfileManager.VERSION)) {
            if (C1BKR.LIZIZ.LJIIJJI()) {
                intentLIZ = LIZ(context1, uri);
            } else {
                intentLIZ = LIZIZ(context1);
            }
        } else if (AppMonitor.INSTANCE.isAppHot()) {
            if (TextUtils.equals(uri.getQueryParameter("hot"), "feed")) {
                intentLIZ = LIZIZ(context1);
            } else {
                intentLIZ = LIZ(context1, uri);
            }
        } else if (TextUtils.equals(uri.getQueryParameter("cold"), "feed")) {
            intentLIZ = LIZIZ(context1);
        } else {
            intentLIZ = LIZ(context1, uri);
        }
        String queryParameter2 = uri.getQueryParameter("gids");
        String queryParameter3 = uri.getQueryParameter("card_type");
        if (!TextUtils.isEmpty(queryParameter3)) {
            intentLIZ.putExtra("card_type", queryParameter3);
        }
        if (TextUtils.equals(queryParameter3, "hotsearch")) {
            queryParameter2 = uri.getQueryParameter("gids_card");
        }
        int i = 0;
        if (!TextUtils.isEmpty(queryParameter2)) {
            intentLIZ.putExtra("ids", queryParameter2);
            intentLIZ.putExtra("gids", queryParameter2);
            if (ABManager.getInstance().getBooleanValue(true, "ug_push_detail_opt", 31744, false)) {
                intentLIZ.putExtra("duplicate", 1);
                intentLIZ.putExtra("insertTop", 1);
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("parentTabId", "homepage_hot_container");
                    bundle.putString("enterType", "push_detail");
                    topTabAbility.switchToTab("homepage_hot", bundle);
                }
            }
        }
        String queryParameter4 = uri.getQueryParameter("from");
        if (!TextUtils.isEmpty(queryParameter4)) {
            intentLIZ.putExtra("from_micro_app", queryParameter4);
        }
        String queryParameter5 = uri.getQueryParameter("label");
        if (TextUtils.isEmpty(queryParameter5)) {
            queryParameter5 = "web";
        }
        if (!TextUtils.isEmpty(fromTokenType)) {
            queryParameter5 = fromTokenType;
        }
        if (!TextUtils.isEmpty(queryParameter4)) {
            queryParameter5 = "mp_page";
        }
        intentLIZ.putExtra("refer", queryParameter5);
        String queryParameter6 = uri.getQueryParameter("gd_label");
        intentLIZ.putExtra("gd_label", queryParameter6);
        C025L.LIZ.getClass();
        if (C025L.LIZ(queryParameter6)) {
            Lazy lazy = DeeplinkFeedRequestOptimExperiment.LIZ;
            Keva.getRepo("deeplink_feed_request_optim_vid").storeString("vid", (String) DeeplinkFeedRequestOptimExperiment.LIZ.getValue());
            intentLIZ.putExtra("id", queryParameter2);
        }
        String queryParameter7 = uri.getQueryParameter("push_params");
        if (!TextUtils.isEmpty(queryParameter7)) {
            intentLIZ.putExtra("push_params", queryParameter7);
        }
        if (TextUtils.equals(uri.getQueryParameter("cold"), "nearby_detail") && !AppMonitor.INSTANCE.isAppHot()) {
            intentLIZ.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NEARBY");
        }
        String queryParameter8 = uri.getQueryParameter("is_l_push");
        if (StringUtilsKt.isNonNullOrEmpty(queryParameter8)) {
            intentLIZ.putExtra("is_l_push", queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter("back_to");
        if (StringUtilsKt.isNonNullOrEmpty(queryParameter9) && (!Intrinsics.areEqual(queryParameter8, ProfileManager.VERSION) || C1BKR.LIZIZ.LJIIJJI())) {
            intentLIZ.putExtra("back_to", queryParameter9);
        }
        String queryParameter10 = uri.getQueryParameter("duplicate");
        if (StringExtKt.isNotNullOrEmpty(queryParameter10)) {
            try {
                Intrinsics.checkNotNull(intentLIZ.putExtra("duplicate", Integer.parseInt(queryParameter10)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads7", "ap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoShareForceInsertService.class, false);
        if (serviceFromMap != null) {
            iVideoShareForceInsertServiceLIZ = (IVideoShareForceInsertService) serviceFromMap;
        } else {
            iVideoShareForceInsertServiceLIZ = DefaultVideoShareForceInsertService.LIZ();
        }
        if (iVideoShareForceInsertServiceLIZ != null && iVideoShareForceInsertServiceLIZ.needForceInsertAfterPlay(queryParameter6)) {
            intentLIZ.putExtra("extra_request_source", "500");
            intentLIZ.putExtra("back_ml_channel_force_insert_enable", true);
        }
        try {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (!appMonitor.isAppHot()) {
                i = 1;
            }
            jSONObject.put("is_cold_launch", i);
            if (appMonitor.isAppHot()) {
                queryParameter = uri.getQueryParameter("hot");
            } else {
                queryParameter = uri.getQueryParameter("cold");
            }
            jSONObject.put("landing_page", queryParameter);
            String queryParameter11 = uri.getQueryParameter("push_id");
            String str = "";
            if (queryParameter11 == null) {
                queryParameter11 = "";
            }
            jSONObject.put("rule_id", queryParameter11);
            String queryParameter12 = uri.getQueryParameter("gids");
            if (queryParameter12 == null) {
                queryParameter12 = "";
            }
            jSONObject.put("group_id", queryParameter12);
            Activity[] activityStack = ActivityStack.getActivityStack();
            if (activityStack != null && activityStack.length > 1) {
                jSONObject.put("last_page_path", activityStack[activityStack.length - 1].getClass().getSimpleName());
            } else {
                jSONObject.put("last_page_path", "");
            }
            String queryParameter13 = uri.getQueryParameter("gd_label");
            if (queryParameter13 != null) {
                str = queryParameter13;
            }
            jSONObject.put("push_label", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_video_push", jSONObject, "com.ss.android.ugc.aweme.app.deprecated.AdsCommands", "com.ss.android.ugc.aweme.app.deprecated.AdsCommands$AwemeDetailCommand", "buildIntent", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Landroid/content/Intent;", "0");
            return intentLIZ;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.dep2.ads7", "buint2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return intentLIZ;
        }
    }
}
