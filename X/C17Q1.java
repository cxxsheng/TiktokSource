package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Q1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Q1 {
    public final long LIZ;
    public final C11II LIZIZ;
    public final C21075617St LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17Q1) {
            return CheckNpe.checkEqual(((C17Q1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BalanceInfo:%s,%s,%s", LIZ());
    }

    public C17Q1(long j, C11II updateRequest, C21075617St updateTime) {
        Intrinsics.checkNotNullParameter(updateRequest, "updateRequest");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        this.LIZ = j;
        this.LIZIZ = updateRequest;
        this.LIZJ = updateTime;
    }
}
