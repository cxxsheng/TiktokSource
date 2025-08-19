package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2035407rR {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2035407rR) {
            return CheckNpe.checkEqual(((C2035407rR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VolumeEvent:%s", LIZ());
    }

    public C2035407rR(int i) {
        this.LIZ = i;
    }
}
