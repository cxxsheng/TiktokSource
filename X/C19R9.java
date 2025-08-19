package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.experiment.VideoReportSchemaReplace;
import com.ss.android.ugc.aweme.compliance.business.report.ab.HardAdVideoReportExp;
import com.ss.android.ugc.aweme.compliance.business.report.ab.NewAppsAdConfigExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19R9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19R9 {
    public static void LIZ(Uri.Builder builder) {
        boolean z;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.isDisciplineMember()) {
            z = true;
        } else {
            z = false;
        }
        if (SharePrefCache.inst().getIsFirstReportVideo().getCache().booleanValue() && !z) {
            builder.appendQueryParameter("isFirst", ProfileManager.VERSION);
        }
    }

    public static boolean LIZIZ(Uri.Builder builder) {
        Uri uriBuild;
        NewAppsAdConfigExp.NewAppsAdConfig newAppsAdConfig = NewAppsAdConfigExp.LIZ;
        if (!((NewAppsAdConfigExp.NewAppsAdConfig) NewAppsAdConfigExp.LIZIZ.getValue()).getHardAdUseNewReportUrl()) {
            if (((Boolean) HardAdVideoReportExp.LIZ.getValue()).booleanValue()) {
                String queryParameter = null;
                if (builder != null && (uriBuild = builder.build()) != null) {
                    queryParameter = uriBuild.getQueryParameter("enter_from");
                }
                if (!Intrinsics.areEqual(queryParameter, "homepage_hot") && !Intrinsics.areEqual(queryParameter, "close_friends_moment") && !Intrinsics.areEqual(queryParameter, "landscape_mode")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static String LJIIJJI(Aweme aweme) {
        if (aweme.getAwemeType() == 13) {
            return "forward";
        }
        if (aweme.getAwemeType() == 2) {
            return "image";
        }
        if (aweme.getAwemeType() == 0 || aweme.getAwemeType() == 51 || aweme.getAwemeType() == 52 || aweme.getAwemeType() == 54 || aweme.getAwemeType() == 53 || aweme.getAwemeType() == 55 || aweme.getAwemeType() == 56 || aweme.getAwemeType() == 34) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (aweme.getAwemeType() == 68) {
            return "images";
        }
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null && AwemeRawAdExtensions.LIZIZ(aweme).getSystemOrigin() == 1) {
            return "douplus";
        }
        if (aweme.isAd()) {
            return "ad";
        }
        if (aweme.isLiveReplay() || !aweme.isAwemeFromXiGua()) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "xigua";
    }

    public static boolean LIZJ(Uri.Builder builder, AwemeRawAd awemeRawAd) {
        Uri uriBuild;
        if (awemeRawAd != null) {
            if (awemeRawAd.getAdFeedbackCategoryTags() == null || awemeRawAd.getAdFeedbackCategoryTags().isEmpty()) {
                String queryParameter = null;
                if (builder != null && (uriBuild = builder.build()) != null) {
                    queryParameter = uriBuild.getQueryParameter("enter_from");
                }
                if (C193I.LJIIJJI(queryParameter)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static Boolean LJFF(Aweme aweme, String str) {
        boolean z;
        String strLJIIJJI = LJIIJJI(aweme);
        if (VideoReportSchemaReplace.LIZ() && ((TextUtils.equals(str, "long_press") || TextUtils.equals(str, "click_share_button")) && ((TextUtils.equals(strLJIIJJI, "images") || TextUtils.equals(strLJIIJJI, UGCMonitor.TYPE_VIDEO)) && !aweme.isShouldOpenAdReport()))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static void LJI(Activity activity, Uri.Builder builder) {
        if (activity == null) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(activity, builder.build().getQueryParameter("report_from"), "report");
        } else {
            LJIIJ(activity, builder, false);
        }
    }

    public static Map<String, String> LIZLLL(Activity activity, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("enter_from", str);
            if (TextUtils.equals(str, "homepage_fresh")) {
                String strLJIILJJIL = C1006140cBF.LJIILJJIL();
                if (TextUtils.isEmpty(strLJIILJJIL)) {
                    strLJIILJJIL = C1006140cBF.LJFF();
                }
                map.put("city_info", strLJIILJJIL);
            }
        }
        String strLIZ = C14BS.LIZIZ.getMobService().LIZ(activity);
        if (!TextUtils.isEmpty(strLIZ)) {
            map.put("watch_type", strLIZ);
        }
        return map;
    }

    public static void LJ(Uri.Builder builder, boolean z) {
        boolean z2;
        Uri uri;
        User curUser = AccountProxyService.userService().getCurUser();
        boolean z3 = true;
        if (curUser != null && curUser.isDisciplineMember()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Uri uriBuild = builder.build();
        String queryParameter = uriBuild.getQueryParameter("report_type");
        String queryParameter2 = uriBuild.getQueryParameter("report_from");
        String queryParameter3 = uriBuild.getQueryParameter("pipeline_id");
        if (!TextUtils.equals(queryParameter3, "69") && !TextUtils.equals(queryParameter3, "108") && !TextUtils.equals(queryParameter3, "289")) {
            z3 = false;
        }
        if (TextUtils.equals(queryParameter, "user") && !TextUtils.equals(queryParameter2, "live")) {
            uri = Uri.parse("https://aweme.snssdk.com/falcon/douyin/user_report/");
            builder.appendQueryParameter("enter_from", "user_report_choose_page");
        } else if (z3) {
            uri = Uri.parse("https://aweme.snssdk.com/falcon/fe_report/report_v2/report/index.html");
        } else {
            uri = Uri.parse("https://aweme.snssdk.com/falcon/douyin_falcon/report/");
        }
        builder.scheme(uri.getScheme());
        builder.authority(uri.getAuthority());
        if (z) {
            builder.appendQueryParameter("is_shared_ad_video", ProfileManager.VERSION);
            builder.appendQueryParameter("report_type", "ad");
            builder.path("/falcon/fe_douyin_ad_react/pages/report/");
        } else {
            builder.path(uri.getPath());
        }
        if (SharePrefCache.inst().getIsFirstReportVideo().getCache().booleanValue() && !z2) {
            builder.appendQueryParameter("isFirst", ProfileManager.VERSION);
        }
    }

    public static void LJIIJ(Activity activity, Uri.Builder builder, boolean z) {
        LJ(builder, z);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//webview");
        smartRouteBuildRoute.withParam(builder.build());
        smartRouteBuildRoute.withParam("show_load_dialog", false);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.withParam("status_bar_color", activity.getResources().getString(R.color.reverse_bgContainer).replace("#", ""));
        smartRouteBuildRoute.open();
    }

    public static void LJIIIZ(Activity activity, Uri.Builder builder, Aweme aweme) {
        long jLongValue;
        String logExtra;
        if (AwemeAdRankUtilsKt.LIZ(aweme) && (LIZIZ(builder) || LIZJ(builder, AwemeRawAdExtensions.LIZIZ(aweme)))) {
            SmartRouter.buildRoute(activity, C939480aRj.LIZ(builder, aweme)).open();
            return;
        }
        LJ(builder, aweme.isShouldOpenAdReport());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//webview");
        smartRouteBuildRoute.withParam(builder.build());
        smartRouteBuildRoute.withParam("show_load_dialog", false);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        String string = activity.getResources().getString(R.color.reverse_bgContainer);
        String strValueOf = "";
        smartRouteBuildRoute.withParam("status_bar_color", string.replace("#", ""));
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            jLongValue = AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId().longValue();
        } else {
            jLongValue = 0;
        }
        smartRouteBuildRoute.withParam("ad_id", jLongValue);
        if (AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            logExtra = "";
        } else {
            logExtra = AwemeRawAdExtensions.LIZIZ(aweme).getLogExtra();
        }
        smartRouteBuildRoute.withParam("bundle_download_app_log_extra", logExtra);
        if (aweme.getMusic() != null) {
            strValueOf = String.valueOf(aweme.getMusic().getId());
        }
        smartRouteBuildRoute.withParam("music_id", strValueOf);
        smartRouteBuildRoute.open();
    }

    public static void LJII(Activity activity, Aweme aweme, String str, String str2) {
        String str3;
        String strValueOf;
        VideoHighLightIds videoHighLightIdsLIZ;
        String parentAid = str;
        if (aweme != null) {
            C20083213bH.LIZJ = new WeakReference<>(aweme);
        }
        if (aweme.isSeriesAweme() && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme)) != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        String strLJIIJJI = LJIIJJI(aweme);
        if (!C21629519e6.LJIJI(aweme)) {
            str3 = "";
        } else {
            str3 = "69";
        }
        if (aweme.getMusic() == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(aweme.getMusic().getId());
        }
        LJIIIIZZ(activity, strLJIIJJI, str3, parentAid, str2, LIZLLL(activity, ""), strValueOf, aweme.isShouldOpenAdReport(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(android.app.Activity r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.util.Map r15, java.lang.String r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19R9.LJIIIIZZ(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String, boolean, boolean):void");
    }

    public static void LJIIL(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, Map map) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("author_id", str5);
        eventMapBuilder.appendParam("object_id", str4);
        eventMapBuilder.appendParam("object_type", str2);
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", str7);
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParam("from_group_id", str8);
        if (i != 0) {
            eventMapBuilder.appendParam("is_landscape_status", i);
        }
        if (!TextUtils.isEmpty(str6)) {
            eventMapBuilder.appendParam("room_id", str6);
        }
        if (map != null) {
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_report", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.business.report.ReportHelper", "com.ss.android.ugc.aweme.compliance.business.report.ReportHelper", "sendReportEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", ProfileManager.VERSION);
    }
}
