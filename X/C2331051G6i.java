package X;

import O.O;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.1G6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331051G6i {
    public transient File LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public transient File LIZLLL;
    public String LJ;
    public boolean LJFF;
    public transient File LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL = true;
    public boolean LJIILIIL;
    public JSONObject LJIILJJIL;

    public final File LIZ() {
        if (this.LIZ == null) {
            this.LIZ = new File(this.LIZIZ);
        }
        return this.LIZ;
    }

    public final int hashCode() {
        return 527 + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        return O.C("{patchId = ", this.LJIIJ, ", md5 = ", this.LJIIIIZZ, ", hostAppVersion = ", this.LJIIJJI, ", isAsyncLoad = ", Boolean.valueOf(this.LJIIL), ", isSupportSubProcess = ", Boolean.valueOf(this.LJIILIIL), ", installPath = ", C2330971G6a.LIZ(this.LIZIZ), ", hasJavaPatch = ", Boolean.valueOf(this.LIZJ), ", hasSoLibraries = ", Boolean.valueOf(this.LJFF), "}");
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2331051G6i)) {
            return false;
        }
        C2331051G6i c2331051G6i = (C2331051G6i) obj;
        if (!TextUtils.equals(this.LIZIZ, c2331051G6i.LIZIZ) || this.LIZJ != c2331051G6i.LIZJ || !TextUtils.equals(this.LJ, c2331051G6i.LJ) || this.LJFF != c2331051G6i.LJFF || !TextUtils.equals(this.LJII, c2331051G6i.LJII) || !TextUtils.equals(this.LJIIIIZZ, c2331051G6i.LJIIIIZZ) || !TextUtils.equals(this.LJIIJ, c2331051G6i.LJIIJ) || !TextUtils.equals(this.LJIIIZ, c2331051G6i.LJIIIZ) || !TextUtils.equals(this.LJIIJJI, c2331051G6i.LJIIJJI) || this.LJIIL != c2331051G6i.LJIIL || this.LJIILIIL != c2331051G6i.LJIILIIL) {
            return false;
        }
        return true;
    }
}
