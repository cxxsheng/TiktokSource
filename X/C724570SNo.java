package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.AlignInParent;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724570SNo {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final AlignInParent LJIIJJI;

    public C724570SNo() {
        this(0, 0, 0, 0, 4095);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C724570SNo) {
            return CheckNpe.checkEqual(((C724570SNo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FuncBarViewConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C724570SNo(int i, int i2, int i3, int i4, int i5) {
        int i6;
        AlignInParent childrenAlignInParent;
        if ((i5 & 16) != 0) {
            i6 = 60;
        } else {
            i6 = 0;
        }
        i = (i5 & 32) != 0 ? 0 : i;
        i2 = (i5 & 64) != 0 ? 0 : i2;
        i3 = (i5 & 128) != 0 ? 0 : i3;
        i4 = (i5 & 256) != 0 ? -1 : i4;
        if ((i5 & 2048) != 0) {
            childrenAlignInParent = AlignInParent.RIGHT;
        } else {
            childrenAlignInParent = null;
        }
        Intrinsics.checkNotNullParameter(childrenAlignInParent, "childrenAlignInParent");
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = i6;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = childrenAlignInParent;
    }
}
