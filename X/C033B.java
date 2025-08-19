package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;

/* renamed from: X.033B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033B {
    public final List<C2354761Gzn> LIZ;
    public final Pair<Float, Float> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033B) {
            return CheckNpe.checkEqual(((C033B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VertexUtils$FlexResult:%s,%s", LIZ());
    }

    public C033B(List<C2354761Gzn> list, Pair<Float, Float> pair) {
        this.LIZ = list;
        this.LIZIZ = pair;
    }
}
