package X;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1110404Fv {
    @JvmStatic
    public static final String LIZ(String str) {
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                int iRed = Color.red(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                int iBlue = Color.blue(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                int iGreen = Color.green(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                int iAlpha = Color.alpha(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                int iRed2 = Color.red(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                int iBlue2 = Color.blue(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                String str2 = String.format("#%06X", Integer.valueOf(Color.argb(iAlpha + ((Color.alpha(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2) - iAlpha) / 2), iRed + ((iRed2 - iRed) / 2), iGreen + ((Color.green(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2) - iGreen) / 2), iBlue + ((iBlue2 - iBlue) / 2)) & ViewCompat.MEASURED_SIZE_MASK));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.col68", "culMiddleColor", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.col68", "culMiddleColor", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
