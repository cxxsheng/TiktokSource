package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14P5, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P5 {
    public final long LIZ;
    public final boolean LIZIZ;

    public C14P5() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P5) {
            return CheckNpe.checkEqual(((C14P5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionCheckResultKeeper$CheckResult:%s,%s", LIZ());
    }

    public /* synthetic */ C14P5(int i) {
        this(0L, false);
    }

    public C14P5(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
