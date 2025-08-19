package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Py0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666250Py0 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C666250Py0) {
            return CheckNpe.checkEqual(((C666250Py0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowConfig:%s", LIZ());
    }

    public C666250Py0(int i) {
        this.LIZ = i;
    }
}
