package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20938216pt {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final long LJII;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20938216pt) {
            return CheckNpe.checkEqual(((C20938216pt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudiencePlayInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20938216pt(boolean z, boolean z2, int i, boolean z3, int i2, int i3, String interactId, long j) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = interactId;
        this.LJII = j;
    }
}
