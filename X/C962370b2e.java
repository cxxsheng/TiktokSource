package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962370b2e {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962370b2e) {
            return CheckNpe.checkEqual(((C962370b2e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResultStats:%s,%s", LIZ());
    }

    public C962370b2e(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
