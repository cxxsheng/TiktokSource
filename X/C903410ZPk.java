package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0ZPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903410ZPk {
    public final double LIZ;
    public final IntRange LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903410ZPk) {
            return CheckNpe.checkEqual(((C903410ZPk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicRemindConfig:%s,%s", LIZ());
    }

    public C903410ZPk(double d, IntRange thresholdRange) {
        Intrinsics.checkNotNullParameter(thresholdRange, "thresholdRange");
        this.LIZ = d;
        this.LIZIZ = thresholdRange;
    }
}
