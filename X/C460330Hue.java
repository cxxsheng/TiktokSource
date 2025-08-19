package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: X.0Hue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460330Hue implements HostnameVerifier {
    public static final C460330Hue LIZ = new C460330Hue();
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static List<String> LIZ(X509Certificate x509Certificate) throws CertificateParsingException {
        List<String> listLIZIZ = LIZIZ(x509Certificate, 7);
        List<String> listLIZIZ2 = LIZIZ(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listLIZIZ.size() + listLIZIZ2.size());
        arrayList.addAll(listLIZIZ);
        arrayList.addAll(listLIZIZ2);
        return arrayList;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return LIZJ(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    public static List<String> LIZIZ(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Integer num;
        Object obj;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (obj = list.get(1)) != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public static boolean LIZLLL(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('.');
                str = StringBuilderCache.release(sb);
            }
            if (!str2.endsWith(".")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append('.');
                str2 = StringBuilderCache.release(sb2);
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            if (length > 0 && str.lastIndexOf(46, length - 1) != -1) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x012c, code lost:
    
        r1 = r4.LIZLLL;
        r3 = new java.lang.String(r12, r1, r4.LJ - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c2, code lost:
    
        r4.LJ = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r13, java.security.cert.X509Certificate r14) throws java.security.cert.CertificateParsingException {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460330Hue.LIZJ(java.lang.String, java.security.cert.X509Certificate):boolean");
    }
}
