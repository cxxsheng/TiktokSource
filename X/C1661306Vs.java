package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1661306Vs {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1661306Vs) {
            return CheckNpe.checkEqual(((C1661306Vs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PriorityItemInfo:%s,%s", LIZ());
    }

    public C1661306Vs(int i, String identify) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        this.LIZ = i;
        this.LIZIZ = identify;
    }
}
