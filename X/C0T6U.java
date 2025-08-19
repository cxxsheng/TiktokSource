package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6U, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6U {
    public final C0T5O LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T6U) {
            return CheckNpe.checkEqual(((C0T6U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorObserver$StartInfo:%s,%s", LIZ());
    }

    public C0T6U(C0T5O startTime, Object obj) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        this.LIZ = startTime;
        this.LIZIZ = obj;
    }
}
