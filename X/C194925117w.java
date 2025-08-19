package X;

import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194925117w {
    public final C378970Emi LIZ;
    public final MateApplyViewModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194925117w) {
            return CheckNpe.checkEqual(((C194925117w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnCellShowParam:%s,%s", LIZ());
    }

    public C194925117w(C378970Emi item, MateApplyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = item;
        this.LIZIZ = viewModel;
    }
}
