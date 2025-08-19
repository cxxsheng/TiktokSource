package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ref, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600980ref {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1600980ref) {
            return CheckNpe.checkEqual(((C1600980ref) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CarnivalDanmakuConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1600980ref(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = z;
        this.LJI = i2 / (i3 + i4);
    }
}
