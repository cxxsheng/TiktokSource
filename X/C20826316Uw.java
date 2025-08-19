package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.16Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20826316Uw {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20826316Uw) {
            return CheckNpe.checkEqual(((C20826316Uw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoaderConfig:%s", LIZ());
    }

    public C20826316Uw() {
        this(false);
    }

    public C20826316Uw(boolean z) {
        this.LIZ = z;
    }
}
