package X;

import java.io.File;

/* renamed from: X.0MBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568530MBk {
    public final C568540MBl LIZ;
    public final boolean[] LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ C1294310jg2 LIZLLL;

    public final void LIZ() {
        this.LIZLLL.LIZ(this, false);
    }

    public final File LIZIZ() {
        File file;
        synchronized (this.LIZLLL) {
            C568540MBl c568540MBl = this.LIZ;
            if (c568540MBl.LJFF == this) {
                if (!c568540MBl.LJ) {
                    this.LIZIZ[0] = true;
                }
                file = c568540MBl.LIZLLL[0];
                if (!this.LIZLLL.a.exists()) {
                    this.LIZLLL.a.mkdirs();
                }
            } else {
                throw new IllegalStateException();
            }
        }
        return file;
    }

    public C568530MBk(C1294310jg2 c1294310jg2, C568540MBl c568540MBl) {
        boolean[] zArr;
        this.LIZLLL = c1294310jg2;
        this.LIZ = c568540MBl;
        if (c568540MBl.LJ) {
            zArr = null;
        } else {
            zArr = new boolean[c1294310jg2.g];
        }
        this.LIZIZ = zArr;
    }
}
