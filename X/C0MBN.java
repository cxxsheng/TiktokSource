package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MBN extends C0MBJ {
    public final InterfaceC568000M9j LIZ;
    public final int LIZIZ;
    public final MaterialSelectedState LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MBN) {
            return CheckNpe.checkEqual(((C0MBN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMaterialSelectView$ViewEvent$SelectionItemClick:%s,%s,%s", LIZ());
    }

    public C0MBN(InterfaceC568000M9j data, int i, MaterialSelectedState state) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = state;
    }
}
