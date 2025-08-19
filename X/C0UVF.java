package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVF {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVF) {
            return CheckNpe.checkEqual(((C0UVF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLinkStatus:%s,%s", LIZ());
    }

    public C0UVF(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = i;
        this.LIZIZ = source;
    }
}
