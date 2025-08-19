package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0iNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244240iNH {
    public static final Map<C1243820iMb, CertChecker[]> LIZ = new LinkedHashMap();

    public static CertChecker[] LIZ(CertContext certContext) {
        String strCertType;
        Map<C1243820iMb, CertChecker[]> map = LIZ;
        String domain = certContext.getDomain();
        Cert cert = certContext.getCert();
        if (cert != null) {
            strCertType = cert.certType();
        } else {
            strCertType = null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        CertChecker[] certCheckerArr = (CertChecker[]) linkedHashMap.get(new C1243820iMb(domain, strCertType));
        if (certCheckerArr == null) {
            return (CertChecker[]) linkedHashMap.get(new C1243820iMb(certContext.getDomain(), null));
        }
        return certCheckerArr;
    }
}
