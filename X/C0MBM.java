package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MBM extends C0MBJ {
    public final InterfaceC568000M9j LIZ;
    public final int LIZIZ;
    public final MaterialSelectedState LIZJ;
    public final InterfaceC546960LQl LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MBM) {
            return CheckNpe.checkEqual(((C0MBM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMaterialSelectView$ViewEvent$ListItemClick:%s,%s,%s,%s", LIZ());
    }

    public C0MBM(InterfaceC568000M9j data, int i, MaterialSelectedState state, InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = state;
        this.LIZLLL = categoryType;
    }
}
