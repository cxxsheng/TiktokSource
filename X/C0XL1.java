package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XL1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XL1 {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XL1) {
            return CheckNpe.checkEqual(((C0XL1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupStatusModel:%s,%s,%s", LIZ());
    }

    public C0XL1() {
        this(0, 0L, "");
    }

    public C0XL1(int i, long j, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = groupName;
    }
}
