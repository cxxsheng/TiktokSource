package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030L, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030L {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030L) {
            return CheckNpe.checkEqual(((C030L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PriorityFrameSetKey:%s,%s", LIZ());
    }

    public C030L(String path, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = i;
    }
}
