package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0iwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266250iwm extends AbstractC1266210iwi {
    public static final char[] LIZLLL = {'-', '2', '1', '4', '7', '4', '8', '3', '6', '4', '8'};
    public static final char[] LJ = {'-', '9', '2', '2', '3', '3', '7', '2', '0', '3', '6', '8', '5', '4', '7', '7', '5', '8', '0', '8'};
    public static final int[] LJFF = {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, UserPublishActiveness.INVALID_VALUE};
    public static final C1266350iww LJI = new AbstractC1266260iwn<char[]>() { // from class: X.0iww
        @Override // X.AbstractC1266260iwn
        public final int LIZJ(char[] cArr) {
            return cArr.length;
        }

        @Override // X.AbstractC1266260iwn
        public final void LIZIZ(char[] cArr, int i, int i2, int i3, Object obj) {
            System.arraycopy(obj, i, cArr, i2, i3);
        }
    };
    public static final C1266360iwx LJII = new AbstractC1266260iwn<String>() { // from class: X.0iwx
        @Override // X.AbstractC1266260iwn
        public final int LIZJ(String str) {
            return str.length();
        }

        @Override // X.AbstractC1266260iwn
        public final void LIZIZ(char[] cArr, int i, int i2, int i3, Object obj) {
            ((String) obj).getChars(i, i3 + i, cArr, i2);
        }
    };
    public final char[] LIZIZ;
    public int LIZJ;

    @Override // X.AbstractC1266210iwi
    public final void LJFF() {
        int i = this.LIZJ;
        if (i > 0) {
            this.LIZ.LIZJ(this.LIZIZ, i);
            this.LIZJ = 0;
        }
        this.LIZ.flush();
        this.LIZ.release();
    }

    @Override // X.AbstractC1266210iwi
    public final void LIZ(char c) {
        LJI(c);
    }

    @Override // X.AbstractC1266210iwi
    public final void LIZLLL(String str) {
        LJII.LIZ(this, str);
    }

    @Override // X.AbstractC1266210iwi
    public final void LJ(char[] cArr) {
        LJI.LIZ(this, cArr);
    }

    public final void LJI(char c) {
        char[] cArr = this.LIZIZ;
        int i = this.LIZJ;
        cArr[i] = c;
        int i2 = i + 1;
        this.LIZJ = i2;
        if (i2 == cArr.length) {
            this.LIZ.LIZJ(cArr, cArr.length);
            this.LIZJ = 0;
        }
    }

    public C1266250iwm(String str) {
        char[] cArr;
        InterfaceC1266420ix3 c1266240iwl;
        int i = 1024;
        try {
            cArr = new char[1024];
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.t.CachedStringDumper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            i = 128;
            cArr = new char[128];
        }
        this.LIZIZ = cArr;
        this.LIZJ = 0;
        long jLJJJLZIJ = NativeBridge.LJJJLZIJ(i, str);
        if (jLJJJLZIJ != 0) {
            c1266240iwl = new C1266220iwj(jLJJJLZIJ);
        } else {
            c1266240iwl = new C1266240iwl(str);
        }
        this.LIZ = c1266240iwl;
    }

    @Override // X.AbstractC1266210iwi
    public final void LIZIZ(int i) {
        if (i == Integer.MIN_VALUE) {
            LJ(LIZLLL);
            return;
        }
        if (i < 0) {
            i = -i;
            LJI('-');
        }
        if (i < 100) {
            if (i < 10) {
                LJI((char) (i + 48));
                return;
            }
            int i2 = i / 10;
            LJI((char) (i2 + 48));
            LJI((char) ((i - (i2 * 10)) + 48));
            return;
        }
        int i3 = 0;
        while (true) {
            int i4 = LJFF[i3];
            i3++;
            if (i <= i4) {
                break;
            } else if (i3 >= 10) {
                i3 = 11;
                break;
            }
        }
        int i5 = this.LIZJ;
        int i6 = i5 + i3;
        char[] cArr = this.LIZIZ;
        if (i6 >= cArr.length) {
            this.LIZ.LIZJ(cArr, i5);
            this.LIZJ = 0;
        }
        int i7 = this.LIZJ + i3;
        this.LIZJ = i7;
        LJII(i, i7, this.LIZIZ);
    }

    @Override // X.AbstractC1266210iwi
    public final void LIZJ(long j) {
        if (j == Long.MIN_VALUE) {
            LJ(LJ);
            return;
        }
        if (j < 0) {
            j = -j;
            LJI('-');
        }
        if (j < 100) {
            if (j < 10) {
                LJI((char) (j + 48));
                return;
            }
            long j2 = j / 10;
            LJI((char) (j2 + 48));
            LJI((char) ((j - (10 * j2)) + 48));
            return;
        }
        int i = 1;
        long j3 = 10;
        while (true) {
            if (j < j3) {
                break;
            }
            j3 *= 10;
            i++;
            if (i >= 19) {
                i = 19;
                break;
            }
        }
        int i2 = this.LIZJ;
        int i3 = i2 + i;
        char[] cArr = this.LIZIZ;
        if (i3 >= cArr.length) {
            this.LIZ.LIZJ(cArr, i2);
            this.LIZJ = 0;
        }
        int i4 = this.LIZJ + i;
        this.LIZJ = i4;
        char[] cArr2 = this.LIZIZ;
        while (j > 2147483647L) {
            long j4 = j / 100;
            int i5 = (int) (j - (((j4 << 6) + (j4 << 5)) + (j4 << 2)));
            int i6 = i5 / 10;
            int i7 = i4 - 1;
            cArr2[i7] = (char) ((i5 - (i6 * 10)) + 48);
            i4 = i7 - 1;
            cArr2[i4] = (char) (i6 + 48);
            j = j4;
        }
        LJII((int) j, i4, cArr2);
    }

    public static void LJII(int i, int i2, char[] cArr) {
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            int i5 = i4 / 10;
            int i6 = i2 - 1;
            cArr[i6] = (char) ((i4 - (i5 * 10)) + 48);
            i2 = i6 - 1;
            cArr[i2] = (char) (i5 + 48);
            i = i3;
        }
        while (i != 0) {
            int i7 = (52429 * i) >>> 19;
            i2--;
            cArr[i2] = (char) ((i - ((i7 << 3) + (i7 << 1))) + 48);
            i = i7;
        }
    }
}
