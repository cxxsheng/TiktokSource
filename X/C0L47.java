package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L47, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L47 {
    public final Pair<Float, Float> LIZ;
    public final Pair<Float, Float> LIZIZ;
    public final Pair<Integer, Integer> LIZJ;

    public C0L47() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0L47) {
            return CheckNpe.checkEqual(((C0L47) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FinalDisplayCanvasArea:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0L47(int i) {
        this(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f)), TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.0f)), TuplesKt.to(0, 0));
    }

    public C0L47(Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint, Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
        Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = leftTopPoint;
        this.LIZIZ = rightBottomPoint;
        this.LIZJ = size;
    }
}
