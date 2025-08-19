package X;

import java.lang.Number;
import java.lang.reflect.Array;

/* renamed from: X.13ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20161913ny<T extends Number> {
    public final T[] LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final synchronized int LIZIZ() {
        return this.LJ;
    }

    public final synchronized T LIZ(T t2) {
        T t3;
        int i = this.LJ;
        int i2 = this.LIZIZ;
        if (i == i2) {
            t3 = this.LIZ[this.LIZLLL];
        } else {
            t3 = null;
        }
        T[] tArr = this.LIZ;
        int i3 = this.LIZLLL;
        tArr[i3] = t2;
        this.LIZLLL = this.LIZJ & (i3 + 1);
        if (i < i2) {
            this.LJ = i + 1;
        }
        return t3;
    }

    public C20161913ny(int i, Class<T> cls) {
        int i2 = 1;
        if (i >= 1) {
            while (i2 < i) {
                i2 <<= 1;
            }
        }
        this.LIZIZ = i2;
        this.LIZ = (T[]) ((Number[]) Array.newInstance((Class<?>) cls, i2));
        this.LIZJ = i2 - 1;
    }
}
