package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972280bId {
    public final List<String> LIZ;
    public final Function1<C973600bKl, Unit> LIZIZ;
    public final Function3<C973600bKl, List<C972310bIg>, Long, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972280bId) {
            return CheckNpe.checkEqual(((C972280bId) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("INearbyC2RefreshHandler$MonitorConfig:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C972280bId(List<String> tags, Function1<? super C973600bKl, Unit> onStart, Function3<? super C973600bKl, ? super List<C972310bIg>, ? super Long, Unit> onMonitor) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onMonitor, "onMonitor");
        this.LIZ = tags;
        this.LIZIZ = onStart;
        this.LIZJ = onMonitor;
    }
}
