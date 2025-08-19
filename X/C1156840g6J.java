package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g6J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156840g6J {
    public final int LIZ = -3;
    public final String LIZIZ = "lynx_init_error";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1156840g6J) {
            return CheckNpe.checkEqual(((C1156840g6J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Error:%s,%s", LIZ());
    }
}
