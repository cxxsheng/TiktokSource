package X;

import com.common.utils.UExKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712590uYg {
    public final int LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1712590uYg) {
            return CheckNpe.checkEqual(((C1712590uYg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupMemberTagView$ViewParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1712590uYg() {
        this(10.0f, UExKt.LIZIZ(15), (int) UExKt.LIZ(0.5f), UExKt.LIZIZ(4), UExKt.LIZIZ(3), UExKt.LIZIZ(11));
    }

    public C1712590uYg(float f, int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
    }
}
