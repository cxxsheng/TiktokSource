package X;

import java.io.FileOutputStream;

/* renamed from: X.0jg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294380jg9 {
    public final C1294370jg8 LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ C1294360jg7 LIZJ;

    public final void LIZ() {
        this.LIZJ.LIZJ(this, false);
    }

    public final C1294390jgA LIZIZ() {
        C1294390jgA c1294390jgA;
        synchronized (this.LIZJ) {
            if (this.LIZ.LIZLLL == this) {
                c1294390jgA = new C1294390jgA(this, new FileOutputStream(this.LIZ.LIZIZ(0)));
            } else {
                throw new IllegalStateException();
            }
        }
        return c1294390jgA;
    }

    public C1294380jg9(C1294360jg7 c1294360jg7, C1294370jg8 c1294370jg8) {
        this.LIZJ = c1294360jg7;
        this.LIZ = c1294370jg8;
    }
}
