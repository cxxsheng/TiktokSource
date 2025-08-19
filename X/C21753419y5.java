package X;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: X.19y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21753419y5 extends C21753219y3 {
    public final Class<?> LIZIZ;

    public C21753419y5(Class<?> cls) {
        this.LIZIZ = cls;
    }

    @Override // X.C21753219y3
    public final X509TrustManager LJFF(SSLSocketFactory sSLSocketFactory) {
        Object objLJ = C21753219y3.LJ(sSLSocketFactory, this.LIZIZ, "context");
        if (objLJ == null) {
            return null;
        }
        return (X509TrustManager) C21753219y3.LJ(objLJ, X509TrustManager.class, "trustManager");
    }
}
