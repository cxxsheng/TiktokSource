package X;

import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCQ {
    public final Function1<DialogFragment, Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LCQ) {
            return CheckNpe.checkEqual(((C0LCQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnualMemoryGuideFragment$Companion$CallbackWrapper:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LCQ(Function1<? super DialogFragment, Unit> onAggregated, Function0<Unit> onCanceled) {
        Intrinsics.checkNotNullParameter(onAggregated, "onAggregated");
        Intrinsics.checkNotNullParameter(onCanceled, "onCanceled");
        this.LIZ = onAggregated;
        this.LIZIZ = onCanceled;
    }
}
