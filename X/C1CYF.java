package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYF, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYF implements C1CYG {
    public final MaterialSelectedState LIZ;
    public final MaterialSelectedState LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYF) {
            return CheckNpe.checkEqual(((C1CYF) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseSelectorViewHolder$State$Default:%s,%s,%s", LIZJ());
    }

    @Override // X.C1CYG
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C1CYG
    public final MaterialSelectedState LIZIZ() {
        return this.LIZ;
    }

    public C1CYF(MaterialSelectedState selectionViewState, MaterialSelectedState dataSelectedState, boolean z) {
        Intrinsics.checkNotNullParameter(selectionViewState, "selectionViewState");
        Intrinsics.checkNotNullParameter(dataSelectedState, "dataSelectedState");
        this.LIZ = selectionViewState;
        this.LIZIZ = dataSelectedState;
        this.LIZJ = z;
    }
}
