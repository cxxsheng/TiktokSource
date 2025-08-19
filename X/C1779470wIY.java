package X;

import java.util.Formatter;

/* renamed from: X.0wIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1779470wIY {
    public final C1779480wIZ LIZ;
    public final C1779490wIa[] LIZIZ;

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (C1779490wIa c1779490wIa : this.LIZIZ) {
                if (c1779490wIa == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(c1779490wIa.LJ), Integer.valueOf(c1779490wIa.LIZLLL));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                    throw th2;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }

    public C1779470wIY(C1779480wIZ c1779480wIZ) {
        this.LIZ = new C1779480wIZ(c1779480wIZ);
        this.LIZIZ = new C1779490wIa[(c1779480wIZ.LJIIIIZZ - c1779480wIZ.LJII) + 1];
    }

    public final C1779490wIa LIZ(int i) {
        C1779490wIa c1779490wIa;
        C1779490wIa c1779490wIa2;
        C1779490wIa c1779490wIa3 = this.LIZIZ[i - this.LIZ.LJII];
        if (c1779490wIa3 != null) {
            return c1779490wIa3;
        }
        int i2 = 1;
        do {
            int i3 = i - this.LIZ.LJII;
            int i4 = i3 - i2;
            if (i4 >= 0 && (c1779490wIa2 = this.LIZIZ[i4]) != null) {
                return c1779490wIa2;
            }
            int i5 = i3 + i2;
            C1779490wIa[] c1779490wIaArr = this.LIZIZ;
            if (i5 < c1779490wIaArr.length && (c1779490wIa = c1779490wIaArr[i5]) != null) {
                return c1779490wIa;
            }
            i2++;
        } while (i2 < 5);
        return null;
    }
}
