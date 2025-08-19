package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FS {
    public final Object[] LIZ() {
        return new Object[]{null, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FS) {
            return CheckNpe.checkEqual(((C01FS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TNCHost:%s,%s,%s", LIZ());
    }
}
