package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21293318Em {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21293318Em) {
            return CheckNpe.checkEqual(((C21293318Em) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LockChangeData:%s,%s,%s", LIZ());
    }

    public C21293318Em(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
        this.LIZIZ = true;
        this.LIZJ = z;
    }
}
