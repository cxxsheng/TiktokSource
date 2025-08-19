package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19384610lt {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(boolean z) {
        return z ? "/aweme/v1/user/profile/self/" : "/aweme/v1/user/profile/other/";
    }

    public static boolean LIZ() {
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        Keva repo = Keva.getRepo("keva_repo_profile_component");
        if (!C19512111Fk.LIZIZ.needShowCompleteProfileGuideBar() || repo.getBoolean(C08RA.LIZ("profile_page_complete_profile_guide_bar_has_click_close"), false) || repo.getInt(C08RA.LIZ("profile_page_complete_profile_guide_bar_show_times"), 0) >= 3 || System.currentTimeMillis() - repo.getLong(C08RA.LIZ("profile_page_complete_profile_guide_bar_last_show_time"), 0L) <= 2592000000L) {
            return false;
        }
        return true;
    }

    public static Map LIZJ(String str, String str2, int i, int i2, String str3, int i3, C19346110fg c19346110fg, int i4) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z;
        String str10;
        boolean zAreEqual;
        boolean zAreEqual2;
        String str11;
        String str12;
        boolean z2;
        boolean z3;
        Object obj;
        boolean z4;
        boolean z5;
        String str13;
        String str14;
        Map<String, String> map;
        Set<String> setKeySet;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        C19346110fg c19346110fg2 = c19346110fg;
        String str21 = str3;
        Object obj2 = null;
        if ((i4 & 32) != 0) {
            str21 = null;
        }
        if ((i4 & 64) != 0) {
            i3 = 0;
        }
        if ((i4 & 256) != 0) {
            c19346110fg2 = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(CommonConstants.LIZIZ).buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        if (c19346110fg2 == null || (str4 = c19346110fg2.LJII) == null) {
            str4 = "";
        }
        builderBuildUpon.appendQueryParameter("enter_from", str4);
        if (c19346110fg2 != null) {
            str5 = c19346110fg2.LJIIIIZZ;
        } else {
            str5 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str5)) {
            if (c19346110fg2 == null || (str20 = c19346110fg2.LJIIIIZZ) == null) {
                str20 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_method", str20);
        }
        if (c19346110fg2 != null) {
            str6 = c19346110fg2.LJIIIZ;
        } else {
            str6 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str6)) {
            if (c19346110fg2 == null || (str19 = c19346110fg2.LJIIIZ) == null) {
                str19 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_aweme_id", str19);
        }
        if (c19346110fg2 != null) {
            str7 = c19346110fg2.LJIIJ;
        } else {
            str7 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str7)) {
            if (c19346110fg2 == null || (str18 = c19346110fg2.LJIIJ) == null) {
                str18 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_aweme_type", str18);
        }
        if (c19346110fg2 != null) {
            str8 = c19346110fg2.LJIIJJI;
        } else {
            str8 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str8)) {
            if (c19346110fg2 == null || (str17 = c19346110fg2.LJIIJ) == null) {
                str17 = "";
            }
            builderBuildUpon.appendQueryParameter("previous_page", str17);
        }
        if (c19346110fg2 != null) {
            str9 = c19346110fg2.LJIIL;
        } else {
            str9 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str9)) {
            if (c19346110fg2 == null || (str16 = c19346110fg2.LJIIL) == null) {
                str16 = "";
            }
            builderBuildUpon.appendQueryParameter("landing_tab", str16);
        }
        if (c19346110fg2 != null && (map = c19346110fg2.LJIILL) != null && (setKeySet = ((HashMap) map).keySet()) != null) {
            z = false;
            for (String str22 : setKeySet) {
                Intrinsics.checkNotNull(str22);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = str22.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "tpsa_version")) {
                    z = true;
                }
                Map<String, String> map2 = c19346110fg2.LJIILL;
                if (map2 == null || (str15 = (String) MapsKt__MapsKt.getValue(map2, str22)) == null) {
                    str15 = "";
                }
                builderBuildUpon.appendQueryParameter(str22, str15);
            }
        } else {
            z = false;
        }
        if (!z) {
            builderBuildUpon.appendQueryParameter("tpsa_version", ProfileManager.VERSION);
        }
        if (c19346110fg2 != null) {
            str10 = c19346110fg2.LJI;
        } else {
            str10 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str10)) {
            if (c19346110fg2 != null) {
                str14 = c19346110fg2.LJI;
            } else {
                str14 = null;
            }
            builderBuildUpon.appendQueryParameter("enter_from_context", str14);
        }
        if (c19346110fg2 != null) {
            zAreEqual = Intrinsics.areEqual(c19346110fg2.LJIILIIL, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            builderBuildUpon.appendQueryParameter("is_familiar", ProfileManager.VERSION);
        }
        if (c19346110fg2 != null) {
            zAreEqual2 = Intrinsics.areEqual(c19346110fg2.LJIILJJIL, Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        if (zAreEqual2) {
            builderBuildUpon.appendQueryParameter("from_social_scene", "true");
        }
        if (c19346110fg2 != null) {
            str11 = c19346110fg2.LJIILLIIL;
        } else {
            str11 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str11)) {
            if (c19346110fg2 != null) {
                str13 = c19346110fg2.LJIILLIIL;
            } else {
                str13 = null;
            }
            builderBuildUpon.appendQueryParameter("enterprise_extra", str13);
        }
        builderBuildUpon.appendQueryParameter("social_negative_user", String.valueOf(AccountProxyService.userService().getCurUser().socialNegativeUser));
        String str23 = "0";
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            str12 = "0";
        } else {
            str12 = ProfileManager.VERSION;
        }
        builderBuildUpon.appendQueryParameter("is_hit_mate", str12);
        String curUserId = AccountProxyService.userService().getCurUserId();
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        String uniqueId = AccountProxyService.userService().getCurUser().getUniqueId();
        if ((!TextUtils.isEmpty(str2) && TextUtils.equals(curUserId, str2)) || ((!TextUtils.isEmpty(str) && TextUtils.equals(curSecUserId, str)) || (!TextUtils.isEmpty(null) && TextUtils.equals(uniqueId, null)))) {
            builderBuildUpon.path(LIZIZ(true));
            if (LIZ()) {
                builderBuildUpon.appendQueryParameter("need_pv", "true");
            }
        } else if (!TextUtils.isEmpty(str)) {
            builderBuildUpon.path(LIZIZ(false)).appendQueryParameter("sec_user_id", str);
        } else if (!TextUtils.isEmpty(str2)) {
            builderBuildUpon.path(LIZIZ(false)).appendQueryParameter("user_id", str2);
        } else if (!TextUtils.isEmpty(null)) {
            builderBuildUpon.path(LIZIZ(false)).appendQueryParameter("unique_id", null);
        } else if (AccountProxyService.userService().isLogin()) {
            builderBuildUpon.path(LIZIZ(true));
            if (LIZ()) {
                builderBuildUpon.appendQueryParameter("need_pv", "true");
            }
        } else {
            builderBuildUpon.path(LIZIZ(false));
        }
        builderBuildUpon.appendQueryParameter("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        builderBuildUpon.appendQueryParameter("from", String.valueOf(i));
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        builderBuildUpon.appendQueryParameter("webcast_plugin_ready", String.valueOf(z2));
        if (!TextUtils.isEmpty(str21)) {
            builderBuildUpon.appendQueryParameter("source", str21);
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                builderBuildUpon.appendQueryParameter("source", currentActivity.getClass().getSimpleName());
            }
        }
        builderBuildUpon.appendQueryParameter("card_partition", "0");
        builderBuildUpon.appendQueryParameter("card_style", "0");
        builderBuildUpon.appendQueryParameter("hit_ab_test", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("btn_in_value", "0");
        builderBuildUpon.appendQueryParameter("use_profile_show_identify_auth_info", "true");
        builderBuildUpon.appendQueryParameter("btn_in_value", "0");
        if (C797102xC.LIZ != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (!Keva.getRepo("REPO_FREQUENTLY_VISITED_GUIDE_BUBBLE_HAS_SHOWN").getBoolean(str2, false)) {
                str23 = ProfileManager.VERSION;
            }
            builderBuildUpon.appendQueryParameter("show_freq_visit_card_bubble", str23);
        }
        builderBuildUpon.appendQueryParameter("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        if (i2 != -1) {
            builderBuildUpon.appendQueryParameter("prefer_profile_tab_type", String.valueOf(i2));
        }
        builderBuildUpon.appendQueryParameter("is_moment_tab_migrated", ProfileManager.VERSION);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "/aweme/v1/user/profile/other/", false, 2, (Object) null)) {
            int[] iArrLIZ = C10K4.LIZ(102);
            StringBuilder sb = StringBuilderCache.get();
            Intrinsics.checkNotNull(iArrLIZ);
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            String strRelease = StringBuilderCache.release(sb);
            int[] iArrLIZ2 = C10K4.LIZ(700);
            StringBuilder sb2 = StringBuilderCache.get();
            Intrinsics.checkNotNull(iArrLIZ2);
            sb2.append(iArrLIZ2[0]);
            sb2.append('_');
            sb2.append(iArrLIZ2[1]);
            String strRelease2 = StringBuilderCache.release(sb2);
            builderBuildUpon.appendQueryParameter("user_avatar_shrink", strRelease);
            builderBuildUpon.appendQueryParameter("user_cover_shrink", strRelease2);
            builderBuildUpon.appendQueryParameter("land_to", String.valueOf(i3));
            builderBuildUpon.appendQueryParameter("profile_other_record_enable", ProfileManager.VERSION);
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        try {
            HashMap map3 = new HashMap();
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str24 : queryParameterNames) {
                if (str24 != null && !StringsKt__StringsKt.isBlank(str24)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    String queryParameter = uriBuild.getQueryParameter(str24);
                    if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!(!z5)) {
                        queryParameter = null;
                    }
                    if (queryParameter != null) {
                        map3.put(str24, queryParameter);
                    }
                }
            }
            Result.m1866constructorimpl(map3);
            obj = map3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.api.pan39", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        HashMap map4 = (HashMap) obj2;
        if (map4 == null) {
            return new HashMap();
        }
        return map4;
    }
}
