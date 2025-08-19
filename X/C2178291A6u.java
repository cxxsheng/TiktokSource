package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.NoSuchElementException;

/* renamed from: X.1A6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178291A6u {
    public byte[] LIZ;
    public int LIZIZ;
    public int LIZJ;
    public char LIZLLL;
    public boolean LJ;

    public final void LIZLLL() {
        if (this.LIZ != null) {
        } else {
            throw new IllegalStateException("Must call reset first");
        }
    }

    public final boolean LIZJ() {
        int i = this.LIZIZ;
        if (2 != LIZ()) {
            return false;
        }
        int i2 = 0;
        while ("lo".charAt(i2) == this.LIZ[i]) {
            i++;
            i2++;
            if (i2 >= 2) {
                return true;
            }
        }
        return false;
    }

    public final int LIZ() {
        LIZLLL();
        if (this.LJ) {
            int i = this.LIZJ;
            int i2 = this.LIZIZ;
            if (i > i2) {
                byte[] bArr = this.LIZ;
                byte b = this.LIZLLL;
                while (true) {
                    if (i2 >= i) {
                        break;
                    }
                    if (bArr[i2] == b) {
                        if (i2 != -1) {
                            int i3 = i2 - this.LIZIZ;
                            this.LIZIZ = i2 + 1;
                            return i3;
                        }
                    } else {
                        i2++;
                    }
                }
                int i4 = this.LIZJ;
                int i5 = i4 - this.LIZIZ;
                this.LIZIZ = i4;
                return i5;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Reading past end of input stream at ");
            sb.append(this.LIZIZ);
            sb.append(".");
            throw new NoSuchElementException(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("Must call useDelimiter first");
    }

    public final int LIZIZ() {
        LIZLLL();
        if (this.LJ) {
            int i = this.LIZIZ;
            int iLIZ = LIZ();
            byte[] bArr = this.LIZ;
            int i2 = iLIZ + i;
            int i3 = 0;
            while (i < i2) {
                int i4 = i + 1;
                int i5 = bArr[i] - 48;
                if (i5 >= 0 && i5 <= 9) {
                    i3 = (i3 * 10) + i5;
                    i = i4;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid int in buffer at ");
                    sb.append(i4 - 1);
                    sb.append(".");
                    throw new NumberFormatException(StringBuilderCache.release(sb));
                }
            }
            return i3;
        }
        throw new IllegalStateException("Must call useDelimiter first");
    }
}
