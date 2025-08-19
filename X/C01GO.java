package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.IconPosition;
import java.util.Objects;

/* renamed from: X.01GO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GO {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final C01GQ LJFF;
    public final C01GP LJI;
    public final C01GM LJII;
    public final C01GR LJIIIIZZ;
    public final C01GN LJIIIZ;

    public C01GO() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GO) {
            return CheckNpe.checkEqual(((C01GO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerEditViewConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C01GO(int i) {
        C01GQ c01gq = new C01GQ(0);
        C01GP c01gp = new C01GP(R.drawable.__res_0x7f081bcd, IconPosition.RIGHT_TOP, 4);
        C01GM c01gm = new C01GM(0);
        C01GR c01gr = new C01GR(0);
        C01GN c01gn = new C01GN(0);
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = c01gq;
        this.LJI = c01gp;
        this.LJII = c01gm;
        this.LJIIIIZZ = c01gr;
        this.LJIIIZ = c01gn;
    }
}
