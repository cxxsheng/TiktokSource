package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01d1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C417201d1 {
    public final long LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C417201d1) {
            return CheckNpe.checkEqual(((C417201d1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreHandleResult:%s,%s", LIZ());
    }

    public C417201d1(long j, Map<String, ? extends Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = j;
        this.LIZIZ = result;
    }
}
