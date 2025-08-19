package X;

import com.squareup.okhttp.TlsVersion;

/* renamed from: X.1Iie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2395091Iie {
    public final boolean LIZ;
    public String[] LIZIZ;
    public String[] LIZJ;
    public boolean LIZLLL;

    public C2395091Iie(boolean z) {
        this.LIZ = z;
    }

    public C2395091Iie(C2395101Iif c2395101Iif) {
        this.LIZ = c2395101Iif.LIZ;
        this.LIZIZ = c2395101Iif.LIZJ;
        this.LIZJ = c2395101Iif.LIZLLL;
        this.LIZLLL = c2395101Iif.LIZIZ;
    }

    public final void LIZ(String... strArr) {
        if (this.LIZ) {
            if (strArr.length != 0) {
                this.LIZIZ = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public final void LIZIZ(TlsVersion... tlsVersionArr) {
        if (this.LIZ) {
            String[] strArr = new String[tlsVersionArr.length];
            for (int i = 0; i < tlsVersionArr.length; i++) {
                strArr[i] = tlsVersionArr[i].javaName;
            }
            LIZJ(strArr);
            return;
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    public final void LIZJ(String... strArr) {
        if (this.LIZ) {
            if (strArr.length != 0) {
                this.LIZJ = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }
}
