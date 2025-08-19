package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0S8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720780S8z {
    public static String LIZ = "";

    public static boolean LIZ() {
        boolean z;
        if (LIZIZ().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens", "hdr model path empty");
        } else {
            if (!StringsKt__StringsJVMKt.startsWith$default(LIZIZ(), "asset://", false, 2, null)) {
                return true;
            }
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens", "hdr model not found");
        }
        return false;
    }

    public static String LIZIZ() {
        if (!C1020003s3.LIZIZ(LIZ)) {
            return LIZ;
        }
        try {
            String strRealFindResourceUri = C0SDT.LIZ().LJ().realFindResourceUri(0, null, "lens_hdr");
            if (strRealFindResourceUri == null) {
                strRealFindResourceUri = "";
            }
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens", "hdr model raw path: ".concat(strRealFindResourceUri));
            return strRealFindResourceUri;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aut6.hdr", "glen1hdrmodpat", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }
}
