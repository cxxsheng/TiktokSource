package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.CipherSuite;
import com.squareup.okhttp.TlsVersion;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;

/* renamed from: X.1Iif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2395101Iif {
    public static final C2395101Iif LJ;
    public static final C2395101Iif LJFF;
    public static final C2395101Iif LJI;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String[] LIZJ;
    public final String[] LIZLLL;

    public final int hashCode() {
        if (this.LIZ) {
            return ((((527 + Arrays.hashCode(this.LIZJ)) * 31) + Arrays.hashCode(this.LIZLLL)) * 31) + (!this.LIZIZ ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        String string;
        if (!this.LIZ) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.LIZJ;
        int i = 0;
        String string2 = "[all enabled]";
        if (strArr == null) {
            string = "[all enabled]";
        } else {
            CipherSuite[] cipherSuiteArr = new CipherSuite[strArr.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.LIZJ;
                if (i2 >= strArr2.length) {
                    break;
                }
                cipherSuiteArr[i2] = CipherSuite.forJavaName(strArr2[i2]);
                i2++;
            }
            string = C1292090jcS.LJII(cipherSuiteArr).toString();
        }
        String[] strArr3 = this.LIZLLL;
        if (strArr3 != null) {
            TlsVersion[] tlsVersionArr = new TlsVersion[strArr3.length];
            while (true) {
                String[] strArr4 = this.LIZLLL;
                if (i >= strArr4.length) {
                    break;
                }
                tlsVersionArr[i] = TlsVersion.forJavaName(strArr4[i]);
                i++;
            }
            string2 = C1292090jcS.LJII(tlsVersionArr).toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectionSpec(cipherSuites=");
        sb.append(string);
        sb.append(", tlsVersions=");
        sb.append(string2);
        sb.append(", supportsTlsExtensions=");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    static {
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        C2395091Iie c2395091Iie = new C2395091Iie(true);
        String[] strArr = new String[13];
        int i = 0;
        do {
            strArr[i] = cipherSuiteArr[i].javaName;
            i++;
        } while (i < 13);
        c2395091Iie.LIZ(strArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_0;
        c2395091Iie.LIZIZ(TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, tlsVersion);
        if (c2395091Iie.LIZ) {
            c2395091Iie.LIZLLL = true;
            C2395101Iif c2395101Iif = new C2395101Iif(c2395091Iie);
            LJ = c2395101Iif;
            C2395091Iie c2395091Iie2 = new C2395091Iie(c2395101Iif);
            c2395091Iie2.LIZIZ(tlsVersion);
            if (c2395091Iie2.LIZ) {
                c2395091Iie2.LIZLLL = true;
                LJFF = new C2395101Iif(c2395091Iie2);
                LJI = new C2395101Iif(new C2395091Iie(false));
                return;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public C2395101Iif(C2395091Iie c2395091Iie) {
        this.LIZ = c2395091Iie.LIZ;
        this.LIZJ = c2395091Iie.LIZIZ;
        this.LIZLLL = c2395091Iie.LIZJ;
        this.LIZIZ = c2395091Iie.LIZLLL;
    }

    public final boolean LIZ(SSLSocket sSLSocket) {
        if (!this.LIZ) {
            return false;
        }
        String[] strArr = this.LIZLLL;
        if (strArr != null && !LIZIZ(strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.LIZJ;
        if (strArr2 != null && !LIZIZ(strArr2, sSLSocket.getEnabledCipherSuites())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2395101Iif)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C2395101Iif c2395101Iif = (C2395101Iif) obj;
        boolean z = this.LIZ;
        if (z != c2395101Iif.LIZ) {
            return false;
        }
        if (z && (!Arrays.equals(this.LIZJ, c2395101Iif.LIZJ) || !Arrays.equals(this.LIZLLL, c2395101Iif.LIZLLL) || this.LIZIZ != c2395101Iif.LIZIZ)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (Arrays.asList(strArr2).contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
