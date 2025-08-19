package X;

import O.O;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.1G6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331061G6j {
    public File LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public boolean LJFF = true;
    public boolean LJI;
    public JSONObject LJII;

    public final C2331051G6i LIZIZ() {
        C2331051G6i c2331051G6i = new C2331051G6i();
        c2331051G6i.LJIIIIZZ = this.LIZIZ;
        c2331051G6i.LJIIIZ = this.LIZJ;
        c2331051G6i.LJIIJ = this.LIZLLL;
        c2331051G6i.LJIIJJI = this.LJ;
        c2331051G6i.LJIIL = this.LJFF;
        c2331051G6i.LJIILIIL = this.LJI;
        c2331051G6i.LJIILJJIL = this.LJII;
        return c2331051G6i;
    }

    public final String toString() {
        return O.C("{patchId = ", this.LIZLLL, ", md5 = ", this.LIZIZ, ", hostAppVersion = ", this.LJ, ", isAsyncLoad = ", Boolean.valueOf(this.LJFF), ", isSupportSubProcess = ", Boolean.valueOf(this.LJI), "}");
    }

    public final boolean LIZ(C2331051G6i c2331051G6i) {
        if (TextUtils.equals(this.LIZIZ, c2331051G6i.LJIIIIZZ) && TextUtils.equals(this.LJ, c2331051G6i.LJIIJJI) && TextUtils.equals(this.LIZLLL, c2331051G6i.LJIIJ) && TextUtils.equals(this.LIZJ, c2331051G6i.LJIIIZ) && this.LJFF == c2331051G6i.LJIIL && this.LJI == c2331051G6i.LJIILIIL) {
            return true;
        }
        return false;
    }
}
