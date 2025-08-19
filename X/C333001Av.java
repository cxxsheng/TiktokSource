package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C333001Av {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = Integer.parseInt(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.cut1.uti.ColorUtils", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                    return i;
                }
            } else {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.cut1.uti.ColorUtils", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                    return i;
                }
            }
            if (str.length() == 7 && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            }
            return (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor >>> 8) | (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor << 24);
        }
        return i;
    }
}
