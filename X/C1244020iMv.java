package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.core.abnormal.AbnormalHandleAction;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0iMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244020iMv {
    public static final Map<String, InterfaceC1244060iMz> LIZ = new LinkedHashMap();

    public static String LIZ(C1243820iMb c1243820iMb, String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1243820iMb.hashCode());
        sb.append('_');
        sb.append(str);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static AbnormalHandleAction LIZIZ(CertContext certContext, String str, int i) {
        String strCertType;
        Map<String, InterfaceC1244060iMz> map = LIZ;
        String domain = certContext.getDomain();
        Cert cert = certContext.getCert();
        if (cert != null) {
            strCertType = cert.certType();
        } else {
            strCertType = null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        InterfaceC1244060iMz interfaceC1244060iMz = (InterfaceC1244060iMz) linkedHashMap.get(LIZ(new C1243820iMb(domain, strCertType), str, i));
        if (interfaceC1244060iMz != null) {
            return interfaceC1244060iMz.LIZ(certContext);
        }
        InterfaceC1244060iMz interfaceC1244060iMz2 = (InterfaceC1244060iMz) linkedHashMap.get(LIZ(new C1243820iMb(certContext.getDomain(), null), str, i));
        if (interfaceC1244060iMz2 == null) {
            return null;
        }
        return interfaceC1244060iMz2.LIZ(certContext);
    }
}
