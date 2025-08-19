package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYS {
    public final int LIZ;
    public final List<C0KUX> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FYS) {
            return CheckNpe.checkEqual(((C0FYS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerFeedbackSuccessEvent:%s,%s", LIZ());
    }

    public C0FYS(int i, List<C0KUX> screenShots) {
        Intrinsics.checkNotNullParameter(screenShots, "screenShots");
        this.LIZ = i;
        this.LIZIZ = screenShots;
    }
}
