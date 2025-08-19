package X;

import java.nio.charset.Charset;

/* renamed from: X.1Hqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374741Hqv {
    public final int LIZ;
    public final byte[] LIZIZ;
    public final String LIZJ;
    public byte[] LIZLLL;

    public C2374741Hqv(int i, String str, boolean z) {
        this.LIZ = i;
        this.LIZJ = str;
        byte[] bArr = C2374761Hqx.LIZ;
        this.LIZIZ = str.getBytes(Charset.forName("ISO-8859-1"));
        int i2 = 0;
        do {
            byte b = this.LIZIZ[i2];
            if (b >= 65 && b <= 122 && (b <= 90 || b >= 97)) {
                i2++;
            } else {
                throw new RuntimeException();
            }
        } while (i2 < 4);
        if (z) {
            byte[] bArr2 = this.LIZLLL;
            if (bArr2 == null || bArr2.length < this.LIZ) {
                this.LIZLLL = new byte[this.LIZ];
            }
        }
    }
}
