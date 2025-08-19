package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314590kCk {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1314590kCk) {
            return CheckNpe.checkEqual(((C1314590kCk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserMaskPlayerConfig:%s,%s", LIZ());
    }

    public C1314590kCk(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
