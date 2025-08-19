package X;

import android.graphics.PointF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223370hpc {
    public final PointF LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1223370hpc) {
            return CheckNpe.checkEqual(((C1223370hpc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TagSafeAreaHelper$OptimizeData:%s,%s", LIZ());
    }

    public C1223370hpc(PointF optimizePointF, int i) {
        Intrinsics.checkNotNullParameter(optimizePointF, "optimizePointF");
        this.LIZ = optimizePointF;
        this.LIZIZ = i;
    }
}
