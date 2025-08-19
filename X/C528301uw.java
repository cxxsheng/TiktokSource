package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C528301uw {
    public final Map<String, Object> LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C528301uw) {
            return CheckNpe.checkEqual(((C528301uw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadData:%s,%s", LIZ());
    }

    public C528301uw(Map<String, ? extends Object> res, long j) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.LIZ = res;
        this.LIZIZ = j;
    }
}
