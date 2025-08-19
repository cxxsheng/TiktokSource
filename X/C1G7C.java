package X;

import O.O;
import android.text.TextUtils;
import java.io.File;

/* renamed from: X.1G7C, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7C {
    public transient File LIZ;
    public boolean LIZIZ;
    public transient File LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public transient File LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI = true;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final int hashCode() {
        return 527 + this.LJI.hashCode();
    }

    public final C1G7C LIZ() {
        C1G7C c1g7c = new C1G7C();
        c1g7c.LIZ = this.LIZ;
        c1g7c.LIZIZ = this.LIZIZ;
        c1g7c.LIZJ = this.LIZJ;
        c1g7c.LIZLLL = this.LIZLLL;
        c1g7c.LJ = this.LJ;
        c1g7c.LJFF = this.LJFF;
        c1g7c.LJI = this.LJI;
        c1g7c.LJIIIZ = this.LJIIIZ;
        c1g7c.LJII = this.LJII;
        c1g7c.LJIIIIZZ = this.LJIIIIZZ;
        c1g7c.LJIIJ = this.LJIIJ;
        c1g7c.LJIIJJI = this.LJIIJJI;
        c1g7c.LJIIL = this.LJIIL;
        c1g7c.LJIILIIL = this.LJIILIIL;
        return c1g7c;
    }

    public final String toString() {
        return O.C("{issueId = ", this.LJII, ", patchId = ", this.LJIIIZ, ", md5 = ", this.LJI, ", hostAppVersion = ", this.LJIIJ, ", isAsyncLoad = ", Boolean.valueOf(this.LJIIJJI), ", isSupportSubProcess = ", Boolean.valueOf(this.LJIIL), ", installPath = ", C1G88.LIZ(this.LIZ), ", hasJavaPatch = ", Boolean.valueOf(this.LIZIZ), ", hasSoLibraries = ", Boolean.valueOf(this.LIZLLL), "}");
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1G7C)) {
            return false;
        }
        C1G7C c1g7c = (C1G7C) obj;
        if (!C0HT2.LJFF(this.LIZ, c1g7c.LIZ) || this.LIZIZ != c1g7c.LIZIZ || !C0HT2.LJFF(this.LIZJ, c1g7c.LIZJ) || this.LIZLLL != c1g7c.LIZLLL || !C0HT2.LJFF(this.LJFF, c1g7c.LJFF) || !TextUtils.equals(this.LJI, c1g7c.LJI) || !TextUtils.equals(this.LJIIIZ, c1g7c.LJIIIZ) || !TextUtils.equals(this.LJII, c1g7c.LJII) || !TextUtils.equals(this.LJIIIIZZ, c1g7c.LJIIIIZZ) || !TextUtils.equals(this.LJIIJ, c1g7c.LJIIJ) || this.LJIIJJI != c1g7c.LJIIJJI || this.LJIIL != c1g7c.LJIIL) {
            return false;
        }
        return true;
    }
}
