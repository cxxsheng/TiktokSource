package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "awepay_promotion_rp_ab")
/* renamed from: X.0b3M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962810b3M {
    public static final C959040axH LIZ;
    public static GradientDrawable LIZIZ;

    public static boolean LIZIZ() {
        return Intrinsics.areEqual(LIZ.LIZJ(), ProfileManager.VERSION);
    }

    static {
        C959040axH c959040axH = new C959040axH("#ff5f68", "");
        C959040axH c959040axH2 = (C959040axH) ABManager.getInstance().getValueSafely(true, "awepay_promotion_rp_ab", 31744, C959040axH.class, c959040axH);
        if (c959040axH2 != null) {
            c959040axH = c959040axH2;
        }
        LIZ = c959040axH;
    }

    public static GradientDrawable LIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (LIZIZ == null) {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 12.0f));
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(LIZ.LIZIZ()));
                LIZIZ = gradientDrawable;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ex.ABShareRedPacketExp", "gbgdra1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return LIZIZ;
    }
}
