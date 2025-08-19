package X;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0Ht3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459340Ht3 {
    public InputStream LIZ;
    public boolean LIZIZ = false;

    public final void LIZJ() throws EOFException {
        long j = 4;
        if (this.LIZ.skip(j) == j) {
        } else {
            throw new EOFException();
        }
    }

    public final int LIZ() throws IOException {
        int i = 0;
        if (this.LIZIZ) {
            int i2 = 24;
            do {
                int i3 = this.LIZ.read();
                if (i3 != -1) {
                    i |= i3 << i2;
                    i2 -= 8;
                } else {
                    throw new EOFException();
                }
            } while (i2 >= 0);
            return i;
        }
        int i4 = 0;
        do {
            int i5 = this.LIZ.read();
            if (i5 != -1) {
                i4 |= i5 << i;
                i += 8;
            } else {
                throw new EOFException();
            }
        } while (i != 32);
        return i4;
    }

    public C459340Ht3(InputStream inputStream) {
        this.LIZ = inputStream;
    }

    public final int[] LIZIZ(int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i > 0) {
            iArr[i2] = LIZ();
            i--;
            i2++;
        }
        return iArr;
    }
}
