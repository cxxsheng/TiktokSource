package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1256604p7 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function2<Long, Boolean, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1256604p7) {
            return CheckNpe.checkEqual(((C1256604p7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFrameTrackerActions:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1256604p7(Function0<Unit> onConfirmClick, Function0<Unit> onCancelClick, Function2<? super Long, ? super Boolean, Unit> onScroll) {
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        this.LIZ = onConfirmClick;
        this.LIZIZ = onCancelClick;
        this.LIZJ = onScroll;
    }
}
