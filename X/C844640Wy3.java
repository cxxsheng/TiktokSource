package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844640Wy3 {
    public final AbstractC844450Wxk LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C844640Wy3) {
            return CheckNpe.checkEqual(((C844640Wy3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestResultEvent:%s,%s", LIZ());
    }

    public C844640Wy3(AbstractC844450Wxk type) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = jCurrentTimeMillis;
    }
}
