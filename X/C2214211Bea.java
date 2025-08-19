package X;

import androidx.core.util.Pools;

/* renamed from: X.1Bea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214211Bea {
    public final C409510Fus<InterfaceC568320MAp, String> LIZ = new C409510Fus<>(1000);
    public final C2214191BeY LIZIZ = new C2214191BeY(new Pools.SynchronizedPool(10), new InterfaceC2211271BZq<C2214201BeZ>() { // from class: X.1Beb
    });

    public final String LIZIZ(C568310MAo c568310MAo) {
        String strLIZIZ;
        synchronized (this.LIZ) {
            strLIZIZ = this.LIZ.LIZIZ(c568310MAo);
        }
        if (strLIZIZ == null) {
            strLIZIZ = LIZ(c568310MAo);
        }
        synchronized (this.LIZ) {
            this.LIZ.LIZJ(c568310MAo, strLIZIZ);
        }
        return strLIZIZ;
    }

    public final String LIZ(C568310MAo c568310MAo) {
        String str;
        C2214201BeZ c2214201BeZ = (C2214201BeZ) this.LIZIZ.acquire();
        try {
            c568310MAo.LIZ(c2214201BeZ.LIZ);
            byte[] bArrDigest = c2214201BeZ.LIZ.digest();
            char[] cArr = C1294350jg6.LIZIZ;
            synchronized (cArr) {
                for (int i = 0; i < bArrDigest.length; i++) {
                    int i2 = bArrDigest[i] & 255;
                    int i3 = i * 2;
                    char[] cArr2 = C1294350jg6.LIZJ;
                    cArr[i3] = cArr2[i2 >>> 4];
                    cArr[i3 + 1] = cArr2[i2 & 15];
                }
                str = new String(cArr);
            }
            return str;
        } finally {
            this.LIZIZ.release(c2214201BeZ);
        }
    }
}
