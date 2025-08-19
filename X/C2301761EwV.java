package X;

import com.ss.android.ugc.aweme.monitor.FrequencyType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301761EwV {
    public final long LIZ;
    public final FrequencyType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301761EwV) {
            return CheckNpe.checkEqual(((C2301761EwV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Rule:%s,%s", LIZ());
    }

    public C2301761EwV(long j, FrequencyType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = j;
        this.LIZIZ = type;
    }
}
