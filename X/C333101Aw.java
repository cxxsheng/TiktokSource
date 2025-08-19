package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C333101Aw {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public static int LIZ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            String str2 = "rgstr2targ2int3";
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                try {
                    str2 = Integer.parseInt(str);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = str2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.api.ut.col33", str2, "java/lang/Throwable", ProfileManager.VERSION);
                    return -1;
                }
            } else {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.o.api.ut.col33", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                    return -1;
                }
            }
            if (str.length() == 7 && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            }
            return (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor << 24) | (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor >>> 8);
        }
        return -1;
    }
}
