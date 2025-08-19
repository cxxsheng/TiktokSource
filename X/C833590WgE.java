package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.cert.check.api.IClipboardSuiteCertChecker;
import com.bytedance.timon.clipboard.cert.check.bpea.v4.impl.ClipboardSuiteCertChecker;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833590WgE {
    public static C1244760iO7 LIZ(int i, String str, Cert cert) {
        Object obj;
        IClipboardSuiteCertChecker iClipboardSuiteCertCheckerLIZIZ;
        Map<String, Object> mapCustomInfo = cert.customInfo();
        if (mapCustomInfo != null) {
            obj = mapCustomInfo.get("clipboard_suite_monitor_compat_kit");
        } else {
            obj = null;
        }
        String str2 = "";
        if (Intrinsics.areEqual(obj, (Object) 1)) {
            String strCertToken = cert.certToken();
            if (strCertToken != null) {
                str2 = strCertToken;
            }
            return new C1244760iO7(false, "from bpea don't need check cert", str2, 0);
        }
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IClipboardSuiteCertChecker.class, false);
            if (serviceFromMap != null) {
                iClipboardSuiteCertCheckerLIZIZ = (IClipboardSuiteCertChecker) serviceFromMap;
            } else {
                iClipboardSuiteCertCheckerLIZIZ = ClipboardSuiteCertChecker.LIZIZ();
            }
            CheckResult checkResultLIZ = iClipboardSuiteCertCheckerLIZIZ.LIZ(i, str, cert);
            if (checkResultLIZ != null && checkResultLIZ.getCode() != 0) {
                String strCertToken2 = cert.certToken();
                if (strCertToken2 == null) {
                    strCertToken2 = "";
                }
                return new C1244760iO7(true, checkResultLIZ.getMsg(), strCertToken2, 0);
            }
            String strCertToken3 = cert.certToken();
            if (strCertToken3 == null) {
                strCertToken3 = "";
            }
            return new C1244760iO7(false, "cert check success", strCertToken3, 0);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.che.CertChecker", "ch", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            String str3 = "bpea 证书校验失败";
            C1243720iMR.LIZLLL("ClipboardSuite", "bpea 证书校验失败", e);
            String message = e.getMessage();
            if (message != null) {
                str3 = message;
            }
            String strCertToken4 = cert.certToken();
            if (strCertToken4 != null) {
                str2 = strCertToken4;
            }
            return new C1244760iO7(true, str3, str2, -6008);
        }
    }
}
