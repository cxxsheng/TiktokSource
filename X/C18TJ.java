package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TJ {
    public static String LIZ = "";
    public static int LIZIZ = -1;
    public static int LIZJ = -2;
    public static boolean LIZLLL = true;
    public static boolean LJ = true;
    public static int LJFF = -1;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;

    public static void LJI(String str) {
        if (SplashDisableLogReport.LIZ()) {
            return;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "show_filter", null, null, null, null, "top_view", 60));
        c1570200qr1LIZ.LJIILIIL.LIZJ(str, "filter_reason");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZLLL ? 1 : 0), "is_cold_start");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJ ? 1 : 0), "is_app_cold_start");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJI ? 1 : 0), "is_for_real_time");
        c1570200qr1LIZ.LIZIZ();
    }

    @JvmStatic
    public static final void LJ(int i) {
        if (SplashDisableLogReport.LIZ() || LIZ.length() == 0 || LJII) {
            return;
        }
        LJII = true;
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "show_failed", null, null, null, null, "top_view", 60));
        c1570200qr1LIZ.LJIILIIL.LIZJ(LIZ, "splash_id");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZIZ), "splash_ad_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZJ), "splash_show_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "topview_show_fail_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJFF), "ad_load_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZLLL ? 1 : 0), "is_cold_start");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJ ? 1 : 0), "is_app_cold_start");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJI ? 1 : 0), "is_for_real_time");
        c1570200qr1LIZ.LIZIZ();
    }

    @JvmStatic
    public static final void LJII(Pair<? extends AwemeSplashInfo, ? extends Aweme> pair) {
        C1572920qvP c1572920qvPLIZ;
        String string;
        String str;
        Long l;
        Intrinsics.checkNotNullParameter(pair, "pair");
        if (SplashDisableLogReport.LIZ() || LIZ.length() == 0) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = null;
        string = null;
        String string2 = null;
        if (pair.getFirst() != null) {
            AwemeSplashInfo first = pair.getFirst();
            if (first == null || (l = first.creativeId) == null || (string = l.toString()) == null) {
                string = "0";
            }
            if (first != null) {
                str = first.logExtra;
                Long l2 = first.groupId;
                if (l2 != null) {
                    string2 = l2.toString();
                }
            } else {
                str = null;
            }
            c1572920qvPLIZ = new C1572920qvP("draw_ad", "adtrace_try_show", string, str, string2, null, "top_view", 32);
        } else {
            Aweme second = pair.getSecond();
            if (second != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(second);
            }
            c1572920qvPLIZ = LIZ(awemeRawAdLIZIZ, "adtrace_try_show");
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvPLIZ);
        c1570200qr1LIZ.LJIILIIL.LIZJ(LIZ, "splash_id");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZIZ), "splash_ad_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZLLL ? 1 : 0), "is_cold_start");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(LJI ? 1 : 0), "is_for_real_time");
        c1570200qr1LIZ.LIZIZ();
    }

    @JvmStatic
    public static final void LJFF(final String filterReason, boolean z) {
        Intrinsics.checkNotNullParameter(filterReason, "filterReason");
        if (SplashDisableLogReport.LIZ()) {
            return;
        }
        if (z) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.18TK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18TJ.LJI(filterReason);
                }
            });
        } else {
            LJI(filterReason);
        }
    }

    public static C1572920qvP LIZ(AwemeRawAd awemeRawAd, String str) {
        String string;
        String logExtra;
        Long creativeId;
        if (awemeRawAd == null || (creativeId = awemeRawAd.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            string = "0";
        }
        String string2 = null;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
            Long groupId = awemeRawAd.getGroupId();
            if (groupId != null) {
                string2 = groupId.toString();
            }
        } else {
            logExtra = null;
        }
        return new C1572920qvP("draw_ad", str, string, logExtra, string2, null, "top_view", 32);
    }

    @JvmStatic
    public static final void LIZLLL(String point, String str) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (SplashDisableLogReport.LIZ()) {
            return;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "splash_ad_state", null, null, null, null, "top_view", 60));
        c1570200qr1LIZ.LJIILIIL.LIZJ(point, "point_name");
        c1570200qr1LIZ.LJIILIIL.LIZJ(1, "is_cold_start");
        if (str == null) {
            str = "NONE";
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(str, "launch_mode");
        c1570200qr1LIZ.LIZIZ();
    }

    @JvmStatic
    public static final void LIZIZ(Aweme aweme, Integer num, String label) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(label, "label");
        if (!SplashDisableLogReport.LIZ() && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(LIZ(awemeRawAdLIZIZ, label));
            c1570200qr1LIZ.LJIILIIL.LIZLLL(awemeRawAdLIZIZ.getAdId(), "awesome_splash_ad_id");
            c1570200qr1LIZ.LJIILIIL.LIZLLL("00", "splash_download_delay");
            c1570200qr1LIZ.LJIILIIL.LIZJ(num, "download_status");
            c1570200qr1LIZ.LIZIZ();
        }
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme, Integer num, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!SplashDisableLogReport.LIZ() && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(LIZ(awemeRawAdLIZIZ, "download_video_no_download"));
            c1570200qr1LIZ.LJIIIIZZ = num;
            c1570200qr1LIZ.LJIIIZ = str;
            c1570200qr1LIZ.LJIILIIL.LIZLLL(awemeRawAdLIZIZ.getAdId(), "awesome_splash_ad_id");
            c1570200qr1LIZ.LIZIZ();
        }
    }
}
