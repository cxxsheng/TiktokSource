package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.01Q6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q6 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (str == null) {
            return 0;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.ut.ColorUtils", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    public static int LIZIZ(String colorStr) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(colorStr, "colorStr");
        if (TextUtils.isEmpty(colorStr)) {
            return -65536;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(colorStr, "#", false, 2, null)) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = Integer.parseInt(colorStr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ent.p.sea.sea1.ut.ColorUtils", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                return -65536;
            }
        } else {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorStr);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ent.p.sea.sea1.ut.ColorUtils", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                return -65536;
            }
        }
        if (colorStr.length() == 7 && StringsKt__StringsJVMKt.startsWith$default(colorStr, "#", false, 2, null)) {
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
        return (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor >>> 8) | (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor << 24);
    }
}
