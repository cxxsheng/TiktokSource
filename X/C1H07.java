package X;

import javax.microedition.khronos.opengles.GL10;

/* renamed from: X.1H07, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H07 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C1H06 LJ;

    public final synchronized boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final synchronized boolean LIZJ() {
        if (!this.LIZ) {
            this.LIZ = true;
        }
        return !this.LIZJ;
    }

    public final synchronized void LIZLLL(C1H06 c1h06) {
        c1h06.v = true;
        if (this.LJ == c1h06) {
            this.LJ = null;
        }
        notifyAll();
    }

    public final synchronized void LIZ(GL10 gl10) {
        boolean z;
        if (!this.LIZIZ) {
            if (!this.LIZ) {
                this.LIZ = true;
            }
            if (!gl10.glGetString(7937).startsWith("Q3Dimension MSM7500 ")) {
                z = true;
            } else {
                z = false;
            }
            this.LIZJ = z;
            notifyAll();
            this.LIZLLL = !this.LIZJ;
            this.LIZIZ = true;
        }
    }
}
