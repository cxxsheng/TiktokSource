package X;

import O.O;
import android.text.TextUtils;
import java.io.File;

/* renamed from: X.1G7B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7B {
    public File LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public boolean LJI = true;
    public boolean LJII;

    public final C1G7C LIZIZ() {
        C1G7C c1g7c = new C1G7C();
        c1g7c.LJI = this.LIZIZ;
        c1g7c.LJIIIIZZ = this.LIZJ;
        c1g7c.LJIIIZ = this.LIZLLL;
        c1g7c.LJII = this.LJ;
        c1g7c.LJIIJ = this.LJFF;
        c1g7c.LJIIJJI = this.LJI;
        c1g7c.LJIIL = this.LJII;
        return c1g7c;
    }

    public final String toString() {
        return O.C("{patchId = ", this.LIZLLL, ", issueId = ", this.LJ, ", md5 = ", this.LIZIZ, ", hostAppVersion = ", this.LJFF, ", isAsyncLoad = ", Boolean.valueOf(this.LJI), ", isSupportSubProcess = ", Boolean.valueOf(this.LJII), "}");
    }

    public final boolean LIZ(C1G7C c1g7c) {
        if (TextUtils.equals(this.LIZIZ, c1g7c.LJI) && TextUtils.equals(this.LJFF, c1g7c.LJIIJ) && TextUtils.equals(this.LIZLLL, c1g7c.LJIIIZ) && TextUtils.equals(this.LJ, c1g7c.LJII) && TextUtils.equals(this.LIZJ, c1g7c.LJIIIIZZ) && this.LJI == c1g7c.LJIIJJI && this.LJII == c1g7c.LJIIL) {
            return true;
        }
        return false;
    }
}
