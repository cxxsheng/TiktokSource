package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292100jcT {
    public byte[] LIZ;
    public int LIZIZ;
    public String LIZJ;

    public C1292100jcT(int i) {
        this.LIZ = new byte[i];
    }

    public C1292100jcT(InputStream inputStream) throws IOException {
        this.LIZ = new byte[16384];
        while (true) {
            int i = inputStream.read(this.LIZ, this.LIZIZ, 16384);
            if (i <= 0) {
                return;
            }
            int i2 = this.LIZIZ + i;
            this.LIZIZ = i2;
            if (i != 16384) {
                return;
            } else {
                LIZ(i2 + 16384);
            }
        }
    }

    public C1292100jcT(byte[] bArr) {
        this.LIZ = bArr;
        this.LIZIZ = bArr.length;
    }

    public final void LIZ(int i) {
        byte[] bArr = this.LIZ;
        if (i > bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            this.LIZ = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public final String LIZIZ() {
        String str;
        if (this.LIZJ == null) {
            int i = this.LIZIZ;
            if (i < 2) {
                this.LIZJ = "UTF-8";
            } else {
                byte[] bArr = this.LIZ;
                byte b = bArr[0];
                if (b == 0) {
                    if (i < 4 || bArr[1] != 0) {
                        str = "UTF-16BE";
                    } else {
                        if ((bArr[2] & 255) == 254 && (bArr[3] & 255) == 255) {
                            str = "UTF-32BE";
                        }
                        this.LIZJ = "UTF-32";
                    }
                    this.LIZJ = str;
                } else {
                    if ((b & 255) < 128) {
                        if (bArr[1] == 0) {
                            str = (i < 4 || bArr[2] != 0) ? "UTF-16LE" : "UTF-32LE";
                            this.LIZJ = str;
                        }
                    } else if ((b & 255) != 239) {
                        if ((b & 255) == 254 || i < 4 || bArr[2] != 0) {
                            this.LIZJ = "UTF-16";
                        } else {
                            this.LIZJ = "UTF-32";
                        }
                    }
                    this.LIZJ = "UTF-8";
                }
            }
        }
        return this.LIZJ;
    }
}
