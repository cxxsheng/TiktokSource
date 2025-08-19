package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330818Sx {
    public static boolean LIZ = true;
    public static int LIZIZ = -1;
    public static String LIZJ = "";
    public static int LIZLLL = -2;

    @JvmStatic
    public static final void LIZ(int i) {
        if (SplashDisableLogReport.LIZ()) {
            return;
        }
        C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", "topview_insert", null, "top_view");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Boolean.valueOf(LIZ), "is_cold_start");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Boolean.TRUE, "expValue");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "stage");
        c1570200qr1LIZIZ.LIZIZ();
    }

    @JvmStatic
    public static final void LIZIZ(String str, int i, int i2, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (SplashDisableLogReport.LIZ()) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", "bid_filter_reason", awemeRawAdLIZIZ, "top_view");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Boolean.valueOf(LIZ), "is_cold_start");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(i), MiPushCommandMessage.KEY_REASON);
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(i2), "subReason");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(str, "exceptionType");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZLLL), "showType");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZIZ), "splash_ad_type");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(LIZLLL), "splash_show_type");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(0, "is_for_real_time");
        c1570200qr1LIZIZ.LIZIZ();
    }
}
