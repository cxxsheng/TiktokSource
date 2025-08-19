package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374850Eg4 {
    public final Pair<C374840Eg3, C374840Eg3> LIZ;
    public final Pair<C374840Eg3, C374840Eg3> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374850Eg4) {
            return CheckNpe.checkEqual(((C374850Eg4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutWidget44Action$Content:%s,%s", LIZ());
    }

    public C374850Eg4(Pair<C374840Eg3, C374840Eg3> large, Pair<C374840Eg3, C374840Eg3> small) {
        Intrinsics.checkNotNullParameter(large, "large");
        Intrinsics.checkNotNullParameter(small, "small");
        this.LIZ = large;
        this.LIZIZ = small;
    }
}
