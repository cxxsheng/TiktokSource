package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* renamed from: X.1A8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178681A8h {
    public final BufferedSource LIZIZ;
    public final List<C2178371A7c> LIZ = new ArrayList();
    public C2178371A7c[] LJ = new C2178371A7c[8];
    public int LJFF = 7;
    public int LJI = 0;
    public int LJII = 0;
    public int LIZJ = 4096;
    public int LIZLLL = 4096;

    public final ByteString LIZLLL() {
        boolean z;
        int i = this.LIZIZ.readByte() & 255;
        if ((i & 128) == 128) {
            z = true;
        } else {
            z = false;
        }
        int iLJ = LJ(i, NitaOptAB.OPEN_ALL);
        if (z) {
            C1ITJ c1itj = C1ITJ.LIZLLL;
            byte[] byteArray = this.LIZIZ.readByteArray(iLJ);
            c1itj.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1ITK c1itk = c1itj.LIZ;
            int i2 = 0;
            int i3 = 0;
            for (byte b : byteArray) {
                i3 = (i3 << 8) | (b & 255);
                i2 += 8;
                while (i2 >= 8) {
                    int i4 = i2 - 8;
                    c1itk = c1itk.LIZ[(i3 >>> i4) & 255];
                    if (c1itk.LIZ == null) {
                        byteArrayOutputStream.write(c1itk.LIZIZ);
                        i2 -= c1itk.LIZJ;
                        c1itk = c1itj.LIZ;
                    } else {
                        i2 = i4;
                    }
                }
            }
            while (i2 > 0) {
                C1ITK c1itk2 = c1itk.LIZ[(i3 << (8 - i2)) & 255];
                if (c1itk2.LIZ != null || c1itk2.LIZJ > i2) {
                    break;
                }
                byteArrayOutputStream.write(c1itk2.LIZIZ);
                i2 -= c1itk2.LIZJ;
                c1itk = c1itj.LIZ;
            }
            return ByteString.of(byteArrayOutputStream.toByteArray());
        }
        return this.LIZIZ.readByteString(iLJ);
    }

    public final ByteString LIZIZ(int i) {
        if (i >= 0 && i <= C1ILI.LIZ.length - 1) {
            return C1ILI.LIZ[i].LIZ;
        }
        return this.LJ[this.LJFF + 1 + (i - C1ILI.LIZ.length)].LIZ;
    }

    public C2178681A8h(C2178691A8i c2178691A8i) {
        this.LIZIZ = Okio.buffer(c2178691A8i);
    }

    public final int LIZ(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.LJ.length - 1;
            while (true) {
                i2 = this.LJFF;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.LJ[length].LIZJ;
                i -= i4;
                this.LJII -= i4;
                this.LJI--;
                i3++;
                length--;
            }
            C2178371A7c[] c2178371A7cArr = this.LJ;
            System.arraycopy(c2178371A7cArr, i2 + 1, c2178371A7cArr, i2 + 1 + i3, this.LJI);
            this.LJFF += i3;
        }
        return i3;
    }

    public final void LIZJ(C2178371A7c c2178371A7c) {
        ((ArrayList) this.LIZ).add(c2178371A7c);
        int i = c2178371A7c.LIZJ;
        int i2 = this.LIZLLL;
        if (i > i2) {
            ((ArrayList) this.LIZ).clear();
            Arrays.fill(this.LJ, (Object) null);
            this.LJFF = this.LJ.length - 1;
            this.LJI = 0;
            this.LJII = 0;
            return;
        }
        LIZ((this.LJII + i) - i2);
        int i3 = this.LJI + 1;
        C2178371A7c[] c2178371A7cArr = this.LJ;
        if (i3 > c2178371A7cArr.length) {
            C2178371A7c[] c2178371A7cArr2 = new C2178371A7c[c2178371A7cArr.length * 2];
            System.arraycopy(c2178371A7cArr, 0, c2178371A7cArr2, c2178371A7cArr.length, c2178371A7cArr.length);
            this.LJFF = this.LJ.length - 1;
            this.LJ = c2178371A7cArr2;
        }
        int i4 = this.LJFF;
        this.LJFF = i4 - 1;
        this.LJ[i4] = c2178371A7c;
        this.LJI++;
        this.LJII += i;
    }

    public final int LJ(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            int i5 = this.LIZIZ.readByte() & 255;
            if ((i5 & 128) != 0) {
                i2 += (i5 & NitaOptAB.OPEN_ALL) << i4;
                i4 += 7;
            } else {
                return i2 + (i5 << i4);
            }
        }
    }
}
