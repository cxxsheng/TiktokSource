package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.video.FileHelper;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0S8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720770S8y {
    public static String LIZ = "";

    public static String LIZJ() {
        if (!C1020003s3.LIZIZ(LIZ)) {
            return LIZ;
        }
        try {
            String strRealFindResourceUri = C0SDT.LIZ().LJ().realFindResourceUri(0, null, "lens_hdrnight_v1");
            if (strRealFindResourceUri == null) {
                strRealFindResourceUri = "";
            }
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens_night", "hdr night model raw path: ".concat(strRealFindResourceUri));
            return strRealFindResourceUri;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aut6.hdr2", "glen1hdrnigmodpat", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static boolean LIZ() {
        boolean z;
        if (LIZJ().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens_night", "hdr night model path empty");
        } else if (StringsKt__StringsJVMKt.startsWith$default(LIZJ(), "asset://", false, 2, null)) {
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "hdr_lens_night", "hdr night model not found");
        } else if (SettingsManager.getInstance().getBooleanValue("hdrv2_use_denoise", false) || C718840S1n.LIZ()) {
            return true;
        }
        return false;
    }

    public static C713000RrD LIZIZ(int i) {
        String strLIZIZ;
        if (i == 20004) {
            strLIZIZ = LIZJ();
        } else {
            strLIZIZ = C720780S8z.LIZIZ();
        }
        String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII(DraftResourceType.AUTO_ENHANCE.getNameSpace());
        if (!FileHelper.LIZ(strLJII)) {
            FileHelper.LIZJ(strLJII, false);
        }
        return new C713000RrD(strLIZIZ, LIZ(), strLJII, SettingsManager.getInstance().getBooleanValue("hdrv2_use_denoise", false), C718840S1n.LIZ(), 0, 0);
    }
}
