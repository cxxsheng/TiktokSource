package com.bytedance.android.livesdk.app.dataholder;

import X.C926330a6W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes16.dex */
public class LongSparseLongArray implements Cloneable {
    public long[] a;
    public long[] b;
    public int c;

    public void clear() {
        this.c = 0;
    }

    public LongSparseLongArray() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.a = new long[i4];
        this.b = new long[i4];
        this.c = 0;
    }

    public final Object clone() {
        LongSparseLongArray longSparseLongArray;
        try {
            longSparseLongArray = (LongSparseLongArray) super.clone();
            try {
                longSparseLongArray.a = (long[]) this.a.clone();
                longSparseLongArray.b = (long[]) this.b.clone();
                return longSparseLongArray;
            } catch (CloneNotSupportedException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.li.ap.dat48.lon27", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                return longSparseLongArray;
            }
        } catch (CloneNotSupportedException e2) {
            e = e2;
            longSparseLongArray = null;
        }
    }

    public final String toString() {
        int i = this.c;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.c; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(this.a[i2]);
            sb.append('=');
            sb.append(this.b[i2]);
        }
        sb.append('}');
        return sb.toString();
    }

    public long get(long j) {
        int iLIZ = C926330a6W.LIZ(this.a, this.c, j);
        if (iLIZ < 0) {
            return 0L;
        }
        return this.b[iLIZ];
    }

    public void delete(long j) {
        int iLIZ = C926330a6W.LIZ(this.a, this.c, j);
        if (iLIZ >= 0) {
            long[] jArr = this.a;
            int i = iLIZ + 1;
            System.arraycopy(jArr, i, jArr, iLIZ, this.c - i);
            long[] jArr2 = this.b;
            System.arraycopy(jArr2, i, jArr2, iLIZ, this.c - i);
            this.c--;
        }
    }

    public void put(long j, long j2) {
        int iLIZ = C926330a6W.LIZ(this.a, this.c, j);
        if (iLIZ >= 0) {
            this.b[iLIZ] = j2;
            return;
        }
        int i = ~iLIZ;
        int i2 = this.c;
        if (i2 >= this.a.length) {
            int i3 = (i2 + 1) * 8;
            int i4 = 4;
            while (true) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                } else {
                    i4++;
                    if (i4 >= 32) {
                        break;
                    }
                }
            }
            int i6 = i3 / 8;
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = this.a;
            System.arraycopy(jArr3, 0, jArr, 0, jArr3.length);
            long[] jArr4 = this.b;
            System.arraycopy(jArr4, 0, jArr2, 0, jArr4.length);
            this.a = jArr;
            this.b = jArr2;
        }
        int i7 = this.c - i;
        if (i7 != 0) {
            long[] jArr5 = this.a;
            int i8 = i + 1;
            System.arraycopy(jArr5, i, jArr5, i8, i7);
            long[] jArr6 = this.b;
            System.arraycopy(jArr6, i, jArr6, i8, this.c - i);
        }
        this.a[i] = j;
        this.b[i] = j2;
        this.c++;
    }
}
