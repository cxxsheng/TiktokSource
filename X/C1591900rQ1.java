package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591900rQ1 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1591900rQ1) {
            return CheckNpe.checkEqual(((C1591900rQ1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConstantNode:%s,%s", LIZ());
    }

    public C1591900rQ1(String nodeName, String nodeValue) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(nodeValue, "nodeValue");
        this.LIZ = nodeName;
        this.LIZIZ = nodeValue;
    }
}
