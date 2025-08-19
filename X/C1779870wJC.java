package X;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.DataMask;
import com.google.zxing.qrcode.decoder.Version;

/* renamed from: X.0wJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779870wJC {
    public final BitMatrix LIZ;
    public Version LIZIZ;
    public C1779750wJ0 LIZJ;
    public boolean LIZLLL;

    public final void LJ() {
        if (this.LIZJ == null) {
            return;
        }
        DataMask.values()[this.LIZJ.LIZIZ].unmaskBitMatrix(this.LIZ, this.LIZ.getHeight());
    }

    public final void LIZIZ() {
        int i = 0;
        while (i < this.LIZ.getWidth()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.LIZ.getHeight(); i3++) {
                if (this.LIZ.get(i, i3) != this.LIZ.get(i3, i)) {
                    this.LIZ.LIZ(i3, i);
                    this.LIZ.LIZ(i, i3);
                }
            }
            i = i2;
        }
    }

    public final C1779750wJ0 LIZJ() throws FormatException {
        C1779750wJ0 c1779750wJ0 = this.LIZJ;
        if (c1779750wJ0 != null) {
            return c1779750wJ0;
        }
        int iLIZ = 0;
        int iLIZ2 = 0;
        for (int i = 0; i < 6; i++) {
            iLIZ2 = LIZ(i, 8, iLIZ2);
        }
        int iLIZ3 = LIZ(8, 7, LIZ(8, 8, LIZ(7, 8, iLIZ2)));
        int i2 = 5;
        do {
            iLIZ3 = LIZ(8, i2, iLIZ3);
            i2--;
        } while (i2 >= 0);
        int height = this.LIZ.getHeight();
        int i3 = height - 7;
        for (int i4 = height - 1; i4 >= i3; i4--) {
            iLIZ = LIZ(8, i4, iLIZ);
        }
        for (int i5 = height - 8; i5 < height; i5++) {
            iLIZ = LIZ(i5, 8, iLIZ);
        }
        C1779750wJ0 c1779750wJ0LIZ = C1779750wJ0.LIZ(iLIZ3, iLIZ);
        if (c1779750wJ0LIZ == null) {
            c1779750wJ0LIZ = C1779750wJ0.LIZ(iLIZ3 ^ 21522, iLIZ ^ 21522);
        }
        this.LIZJ = c1779750wJ0LIZ;
        if (c1779750wJ0LIZ != null) {
            return c1779750wJ0LIZ;
        }
        throw FormatException.getFormatInstance();
    }

    public final Version LIZLLL() throws FormatException {
        Version version = this.LIZIZ;
        if (version != null) {
            return version;
        }
        int height = this.LIZ.getHeight();
        int i = (height - 17) / 4;
        if (i <= 6) {
            return Version.LIZLLL(i);
        }
        int i2 = height - 11;
        int i3 = 5;
        int iLIZ = 0;
        int i4 = 5;
        int iLIZ2 = 0;
        do {
            for (int i5 = height - 9; i5 >= i2; i5--) {
                iLIZ2 = LIZ(i5, i4, iLIZ2);
            }
            i4--;
        } while (i4 >= 0);
        Version versionLIZJ = Version.LIZJ(iLIZ2);
        if (versionLIZJ != null && (versionLIZJ.LIZ * 4) + 17 == height) {
            this.LIZIZ = versionLIZJ;
            return versionLIZJ;
        }
        do {
            for (int i6 = height - 9; i6 >= i2; i6--) {
                iLIZ = LIZ(i3, i6, iLIZ);
            }
            i3--;
        } while (i3 >= 0);
        Version versionLIZJ2 = Version.LIZJ(iLIZ);
        if (versionLIZJ2 != null && (versionLIZJ2.LIZ * 4) + 17 == height) {
            this.LIZIZ = versionLIZJ2;
            return versionLIZJ2;
        }
        throw FormatException.getFormatInstance();
    }

    public C1779870wJC(BitMatrix bitMatrix) throws FormatException {
        int height = bitMatrix.getHeight();
        if (height >= 21 && (height & 3) == 1) {
            this.LIZ = bitMatrix;
            return;
        }
        throw FormatException.getFormatInstance();
    }

    public final int LIZ(int i, int i2, int i3) {
        boolean z;
        if (this.LIZLLL) {
            z = this.LIZ.get(i2, i);
        } else {
            z = this.LIZ.get(i, i2);
        }
        if (z) {
            return (i3 << 1) | 1;
        }
        return i3 << 1;
    }
}
