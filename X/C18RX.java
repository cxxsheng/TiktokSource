package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RX extends C18RY {
    public final Function0<Long> LIZ;
    public final Function1<? super Long, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18RX) {
            return CheckNpe.checkEqual(((C18RX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeSchedulerTaskInfo:%s,%s", LIZ());
    }

    public C18RX(Function0<Long> showTime, Function1<? super Long, Unit> task) {
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = showTime;
        this.LIZIZ = task;
    }
}
