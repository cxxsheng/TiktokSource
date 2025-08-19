package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYP implements C1FVM {
    public final MaterialSelectedState LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYP) {
            return CheckNpe.checkEqual(((C1CYP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseMediaViewHolder$State$Default:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.C1FVM
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C1FVM
    public final MaterialSelectedState LIZLLL() {
        return this.LIZ;
    }

    @Override // X.C1FVM
    public final boolean LJ() {
        return this.LIZLLL;
    }

    @Override // X.C1FVM
    public final boolean LJFF() {
        return this.LJFF;
    }

    @Override // X.C1FVM
    public final int LJI() {
        return this.LIZIZ;
    }

    @Override // X.C1FVM
    public final boolean LJII() {
        return this.LJ;
    }

    public C1CYP(MaterialSelectedState selectedState, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(selectedState, "selectedState");
        this.LIZ = selectedState;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
