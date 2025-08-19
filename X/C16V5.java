package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16V5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16V5 {
    public final C16V9 LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16V5) {
            return CheckNpe.checkEqual(((C16V5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultViewVisibilityDirector$ViewAndTimeStamp:%s,%s", LIZ());
    }

    public C16V5(C16V9 targetView, long j) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = targetView;
        this.LIZIZ = j;
    }
}
