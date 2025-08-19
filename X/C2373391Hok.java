package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.1Hok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373391Hok implements InterfaceC2373301Hob {
    public final boolean LIZ;
    public byte[] LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public ArrayList<C2373451Hoq> LJ;
    public int LJFF;
    public int LJI;

    public static void LJI() {
        throw new IndexOutOfBoundsException("attempt to write past the end");
    }

    public final boolean LIZLLL() {
        if (this.LJ != null) {
            return true;
        }
        return false;
    }

    public C2373391Hok() {
        this(new byte[1000], true);
    }

    public final byte[] LJII() {
        int i = this.LIZJ;
        byte[] bArr = new byte[i];
        System.arraycopy(this.LIZIZ, 0, bArr, 0, i);
        return bArr;
    }

    public final void LJ() {
        int size;
        ArrayList<C2373451Hoq> arrayList = this.LJ;
        if (arrayList != null && (size = arrayList.size()) != 0) {
            C2373451Hoq c2373451Hoq = this.LJ.get(size - 1);
            int i = this.LIZJ;
            if (c2373451Hoq.LIZ == Integer.MAX_VALUE) {
                c2373451Hoq.LIZ = i;
            }
        }
    }

    public final void LIZJ(String str) {
        if (this.LJ == null) {
            return;
        }
        LJ();
        this.LJ.add(new C2373451Hoq(this.LIZJ, UserPublishActiveness.INVALID_VALUE, str));
    }

    public final void LJFF(int i) {
        byte[] bArr = this.LIZIZ;
        if (bArr.length < i) {
            byte[] bArr2 = new byte[(i * 2) + 1000];
            System.arraycopy(bArr, 0, bArr2, 0, this.LIZJ);
            this.LIZIZ = bArr2;
        }
    }

    public final void LJIIIZ(int i) {
        int i2 = this.LIZJ;
        int i3 = i2 + 1;
        if (this.LIZ) {
            LJFF(i3);
        } else if (i3 > this.LIZIZ.length) {
            LJI();
            throw null;
        }
        this.LIZIZ[i2] = (byte) i;
        this.LIZJ = i3;
    }

    public final void LIZ(int i) {
        int i2 = i - 1;
        if (i >= 0 && (i & i2) == 0) {
            int i3 = (this.LIZJ + i2) & (~i2);
            if (this.LIZ) {
                LJFF(i3);
            } else if (i3 > this.LIZIZ.length) {
                LJI();
                throw null;
            }
            Arrays.fill(this.LIZIZ, this.LIZJ, i3, (byte) 0);
            this.LIZJ = i3;
            return;
        }
        throw new IllegalArgumentException("bogus alignment");
    }

    public final void LJIIJ(int i) {
        int i2 = this.LIZJ;
        int i3 = i2 + 4;
        if (this.LIZ) {
            LJFF(i3);
        } else if (i3 > this.LIZIZ.length) {
            LJI();
            throw null;
        }
        byte[] bArr = this.LIZIZ;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.LIZJ = i3;
    }

    public final void LJIIJJI(int i) {
        int i2 = this.LIZJ;
        int i3 = i2 + 2;
        if (this.LIZ) {
            LJFF(i3);
        } else if (i3 > this.LIZIZ.length) {
            LJI();
            throw null;
        }
        byte[] bArr = this.LIZIZ;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        this.LIZJ = i3;
    }

    public final void LJIIL(int i) {
        int i2;
        int i3;
        if (this.LIZ) {
            LJFF(this.LIZJ + 5);
        }
        int i4 = i >> 7;
        if ((Integer.MIN_VALUE & i) == 0) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        boolean z = true;
        while (true) {
            int i5 = i;
            i = i4;
            if (z) {
                if (i4 == i2 && (i4 & 1) == ((i5 >> 6) & 1)) {
                    z = false;
                } else {
                    z = true;
                }
                int i6 = i5 & NitaOptAB.OPEN_ALL;
                if (z) {
                    i3 = 128;
                } else {
                    i3 = 0;
                }
                LJIIIZ((byte) (i6 | i3));
                i4 >>= 7;
            } else {
                return;
            }
        }
    }

    public final int LJIILIIL(int i) {
        if (this.LIZ) {
            LJFF(this.LIZJ + 5);
        }
        int i2 = this.LIZJ;
        while (true) {
            int i3 = i >>> 7;
            if (i3 != 0) {
                LJIIIZ((byte) ((i & NitaOptAB.OPEN_ALL) | 128));
                i = i3;
            } else {
                LJIIIZ((byte) (i & NitaOptAB.OPEN_ALL));
                return this.LIZJ - i2;
            }
        }
    }

    public final void LJIILJJIL(int i) {
        if (i >= 0) {
            int i2 = this.LIZJ + i;
            if (this.LIZ) {
                LJFF(i2);
            } else if (i2 > this.LIZIZ.length) {
                LJI();
                throw null;
            }
            Arrays.fill(this.LIZIZ, this.LIZJ, i2, (byte) 0);
            this.LIZJ = i2;
            return;
        }
        throw new IllegalArgumentException("count < 0");
    }

    public final void LJIIIIZZ(byte[] bArr) {
        int length = bArr.length;
        int i = this.LIZJ;
        int i2 = i + length;
        if ((length | i2) >= 0 && length <= bArr.length) {
            if (this.LIZ) {
                LJFF(i2);
            } else if (i2 > this.LIZIZ.length) {
                LJI();
                throw null;
            }
            System.arraycopy(bArr, 0, this.LIZIZ, i, length);
            this.LIZJ = i2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bytes.length ");
        sb.append(bArr.length);
        sb.append("; ");
        sb.append(0);
        sb.append("..!");
        sb.append(i2);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public C2373391Hok(byte[] bArr, boolean z) {
        this.LIZ = z;
        this.LIZIZ = bArr;
        this.LIZJ = 0;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = 0;
        this.LJI = 0;
    }

    public final void LIZIZ(int i, String str) {
        int i2;
        if (this.LJ == null) {
            return;
        }
        LJ();
        int size = this.LJ.size();
        if (size == 0) {
            i2 = 0;
        } else {
            i2 = this.LJ.get(size - 1).LIZ;
        }
        int i3 = this.LIZJ;
        if (i2 <= i3) {
            i2 = i3;
        }
        this.LJ.add(new C2373451Hoq(i2, i + i2, str));
    }
}
