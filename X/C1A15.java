package X;

import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* renamed from: X.1A15, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A15 {
    public final String LIZ;
    public final List<Certificate> LIZIZ;
    public final List<Certificate> LIZJ;

    public final int hashCode() {
        return ((((527 + this.LIZ.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public static C1A15 LIZ(SSLSession sSLSession) throws SSLPeerUnverifiedException {
        List listEmptyList;
        List listEmptyList2;
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            try {
                peerCertificates = sSLSession.getPeerCertificates();
            } catch (SSLPeerUnverifiedException unused) {
            }
            if (peerCertificates == null) {
                listEmptyList = Collections.emptyList();
            } else {
                listEmptyList = C1292090jcS.LJII(peerCertificates);
            }
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                listEmptyList2 = C1292090jcS.LJII(localCertificates);
            } else {
                listEmptyList2 = Collections.emptyList();
            }
            return new C1A15(cipherSuite, listEmptyList, listEmptyList2);
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1A15)) {
            return false;
        }
        C1A15 c1a15 = (C1A15) obj;
        if (!this.LIZ.equals(c1a15.LIZ) || !this.LIZIZ.equals(c1a15.LIZIZ) || !this.LIZJ.equals(c1a15.LIZJ)) {
            return false;
        }
        return true;
    }

    public C1A15(String str, List<Certificate> list, List<Certificate> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
