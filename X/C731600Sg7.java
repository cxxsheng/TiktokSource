package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731600Sg7 {
    public boolean LIZ;
    public final VEVideoTransformFilterParam LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C731600Sg7) {
            return CheckNpe.checkEqual(((C731600Sg7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransformFilterWrapper:%s,%s", LIZ());
    }

    public C731600Sg7(boolean z, VEVideoTransformFilterParam filterParam) {
        Intrinsics.checkNotNullParameter(filterParam, "filterParam");
        this.LIZ = z;
        this.LIZIZ = filterParam;
    }
}
