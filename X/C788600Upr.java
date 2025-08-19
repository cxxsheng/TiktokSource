package X;

import com.bytedance.android.anniex.scene.next.base.PredictElementType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788600Upr {
    public final PredictElementType LIZ;
    public final List<C788450Upc<?>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C788600Upr) {
            return CheckNpe.checkEqual(((C788600Upr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrategyPredictionSet:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C788600Upr(PredictElementType elementType, List<? extends C788450Upc<?>> predictions) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(predictions, "predictions");
        this.LIZ = elementType;
        this.LIZIZ = predictions;
    }
}
