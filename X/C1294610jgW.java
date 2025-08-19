package X;

import java.io.FileOutputStream;

/* renamed from: X.0jgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294610jgW {
    public final C1294600jgV LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ C1294590jgU LIZJ;

    public final C1294620jgX LIZ() {
        C1294620jgX c1294620jgX;
        synchronized (this.LIZJ) {
            if (this.LIZ.LIZLLL == this) {
                c1294620jgX = new C1294620jgX(this, new FileOutputStream(this.LIZ.LIZIZ(0)));
            } else {
                throw new IllegalStateException();
            }
        }
        return c1294620jgX;
    }

    public C1294610jgW(C1294590jgU c1294590jgU, C1294600jgV c1294600jgV) {
        this.LIZJ = c1294590jgU;
        this.LIZ = c1294600jgV;
    }
}
