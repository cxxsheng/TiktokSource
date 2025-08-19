package X;

import java.io.FileOutputStream;

/* renamed from: X.0jfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294280jfz {
    public final C1294290jg0 LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ C1294300jg1 LIZJ;

    public final void LIZ() {
        this.LIZJ.LIZJ(this, false);
    }

    public final void LIZIZ() {
        if (this.LIZIZ) {
            this.LIZJ.LIZJ(this, false);
            this.LIZJ.LJIJI(this.LIZ.LIZ);
        } else {
            this.LIZJ.LIZJ(this, true);
        }
    }

    public final C1294240jfv LIZJ() {
        C1294240jfv c1294240jfv;
        synchronized (this.LIZJ) {
            if (this.LIZ.LIZLLL == this) {
                c1294240jfv = new C1294240jfv(this, new FileOutputStream(this.LIZ.LIZIZ(0)));
            } else {
                throw new IllegalStateException();
            }
        }
        return c1294240jfv;
    }

    public C1294280jfz(C1294300jg1 c1294300jg1, C1294290jg0 c1294290jg0) {
        this.LIZJ = c1294300jg1;
        this.LIZ = c1294290jg0;
    }
}
