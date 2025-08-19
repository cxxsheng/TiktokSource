package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0iMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243980iMr implements CertChecker {
    @Override // com.bytedance.bpea.basics.CertChecker
    public final String name() {
        return "LegalChecker";
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public final CheckResult check(CertContext certContext) {
        String strCertToken;
        Cert cert = certContext.getCert();
        if (cert != null && (strCertToken = cert.certToken()) != null && strCertToken.length() != 0) {
            try {
                cert.validate(certContext);
                return new CheckResult(0, "");
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.che.legal.LegalChecker", "ch", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cert content illegal:");
                sb.append(e.getErrorMsg());
                CheckResult checkResult = new CheckResult(-1001, StringBuilderCache.release(sb));
                checkResult.setNeedAbnormalHandler(true);
                return checkResult;
            }
        }
        CheckResult checkResult2 = new CheckResult(-1000, "empty cert!");
        checkResult2.setNeedAbnormalHandler(true);
        checkResult2.setIntercept(true);
        return checkResult2;
    }
}
