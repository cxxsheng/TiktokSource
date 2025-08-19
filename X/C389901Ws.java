package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389901Ws {
    public final boolean LIZ;
    public final String LIZIZ;

    public C389901Ws() {
        this(3);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C389901Ws) {
            return CheckNpe.checkEqual(((C389901Ws) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateChangedParams:%s,%s", LIZ());
    }

    public C389901Ws(int i) {
        String error;
        if ((i & 2) != 0) {
            error = "";
        } else {
            error = null;
        }
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = false;
        this.LIZIZ = error;
    }
}
