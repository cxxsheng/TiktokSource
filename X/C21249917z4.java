package X;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.17z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21249917z4<V> {
    public static final C21250217z7<?> LIZLLL = new C21250217z7<>(0, 0.8f);
    public C21250217z7<V> LIZ = (C21250217z7<V>) LIZLLL;
    public boolean LIZIZ = true;
    public final ReentrantLock LIZJ = new ReentrantLock();

    public final List<Integer> LIZJ() {
        C21250217z7<V> c21250217z7 = this.LIZ;
        int[] iArr = c21250217z7.LJ;
        boolean z = c21250217z7.LJIIIIZZ;
        ArrayList arrayList = new ArrayList(iArr.length);
        int i = -1;
        while (true) {
            int i2 = 0;
            while (true) {
                int length = iArr.length;
                while (true) {
                    i++;
                    if (i >= length) {
                        break;
                    }
                    if (iArr[i] != 0) {
                        z = true;
                        break;
                    }
                }
                if (i >= iArr.length) {
                    z = false;
                }
                arrayList.add(Integer.valueOf(i2));
                if (!z) {
                    return arrayList;
                }
                if (i != -1) {
                    i2 = iArr[i];
                }
            }
        }
    }

    public final V LIZIZ(int i) {
        C21250217z7<V> c21250217z7 = this.LIZ;
        if (c21250217z7 == LIZLLL) {
            return null;
        }
        if (i == 0) {
            if (!c21250217z7.LJIIIIZZ) {
                return null;
            }
            return c21250217z7.LJII;
        }
        int i2 = c21250217z7.LIZLLL;
        int[] iArr = c21250217z7.LJ;
        V[] vArr = c21250217z7.LJFF;
        int i3 = (int) ((i * (-7046029254386353131L)) >>> c21250217z7.LIZJ);
        while (true) {
            int i4 = iArr[i3];
            if (i4 == 0) {
                return null;
            }
            if (i4 == i) {
                return vArr[i3];
            }
            i3 = (i3 + 1) & i2;
        }
    }

    public static C21250217z7 LIZ(C21250217z7 c21250217z7, int i) {
        int[] iArr = c21250217z7.LJ;
        int length = iArr.length;
        V[] vArr = c21250217z7.LJFF;
        C21250217z7 c21250217z72 = new C21250217z7(i, c21250217z7.LIZ);
        if (c21250217z7.LJI > 0) {
            if (c21250217z7.LJIIIIZZ) {
                c21250217z72.LJIIIIZZ = true;
                c21250217z72.LJII = c21250217z7.LJII;
            }
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                if (i3 != 0) {
                    V v = vArr[i2];
                    int[] iArr2 = c21250217z72.LJ;
                    V[] vArr2 = c21250217z72.LJFF;
                    int i4 = (int) ((i3 * (-7046029254386353131L)) >>> c21250217z72.LIZJ);
                    while (iArr2[i4] != 0) {
                        i4 = (i4 + 1) & c21250217z72.LIZLLL;
                    }
                    iArr2[i4] = i3;
                    vArr2[i4] = v;
                }
            }
            c21250217z72.LJI = c21250217z7.LJI;
        }
        return c21250217z72;
    }

    public void LIZLLL(int i, V v) {
        boolean z = this.LIZIZ;
        if (z) {
            this.LIZJ.lock();
        }
        try {
            if (this.LIZ == LIZLLL) {
                this.LIZ = new C21250217z7<>(4, 0.8f);
            }
            C21250217z7<V> c21250217z7 = this.LIZ;
            if (i == 0) {
                c21250217z7.LJII = v;
                if (!c21250217z7.LJIIIIZZ) {
                    c21250217z7.LJIIIIZZ = true;
                    c21250217z7.LJI++;
                }
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            int[] iArr = c21250217z7.LJ;
            int i2 = (int) ((i * (-7046029254386353131L)) >>> c21250217z7.LIZJ);
            while (true) {
                int i3 = iArr[i2];
                if (i3 != 0) {
                    if (i3 == i) {
                        break;
                    } else {
                        i2 = (i2 + 1) & c21250217z7.LIZLLL;
                    }
                } else {
                    i2 = -(i2 + 1);
                    break;
                }
            }
            if (i2 >= 0) {
                c21250217z7.LJFF[i2] = v;
                if (z) {
                    this.LIZJ.unlock();
                    return;
                }
                return;
            }
            int i4 = -(i2 + 1);
            int[] iArr2 = c21250217z7.LJ;
            iArr2[i4] = i;
            c21250217z7.LJFF[i4] = v;
            int i5 = c21250217z7.LJI + 1;
            c21250217z7.LJI = i5;
            if (i5 >= c21250217z7.LIZIZ) {
                this.LIZ = LIZ(c21250217z7, iArr2.length << 1);
            }
            if (z) {
                this.LIZJ.unlock();
            }
        } finally {
            if (z) {
                this.LIZJ.unlock();
            }
        }
    }
}
