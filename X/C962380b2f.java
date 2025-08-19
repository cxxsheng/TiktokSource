package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962380b2f {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962380b2f) {
            return CheckNpe.checkEqual(((C962380b2f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResultStats:%s,%s", LIZ());
    }

    public C962380b2f(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
