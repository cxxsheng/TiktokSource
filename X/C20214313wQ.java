package X;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.13wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20214313wQ {
    public ThreadPoolExecutor LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ = true;

    public final void LIZ(int i, int i2) {
        if (i2 > 0 && i > 0) {
            if (i <= i2) {
                this.LIZIZ = i2;
                this.LIZLLL = i;
                return;
            }
            throw new IllegalArgumentException("Core thread size must set less equal than Max thread size.");
        }
        throw new IllegalArgumentException("Api thread size must set > 0.");
    }

    public final void LIZIZ(int i, int i2) {
        if (i2 > 0 && i > 0) {
            if (i <= i2) {
                this.LIZJ = i2;
                this.LJ = i;
                return;
            }
            throw new IllegalArgumentException("Core thread size must set less equal than Max thread size.");
        }
        throw new IllegalArgumentException("Download thread size must set > 0.");
    }
}
