package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420070GSk {
    public final Function1<String, Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function1<Long, Unit> LIZJ;
    public final Function1<Map<String, Double>, Unit> LIZLLL;
    public final Function3<String, String, C0R93, Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420070GSk) {
            return CheckNpe.checkEqual(((C420070GSk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplitRequestResultOutput:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C420070GSk(Function1<? super String, Unit> onLogId, Function1<? super String, Unit> onTaskId, Function1<? super Long, Unit> onReceiveResponseCost, Function1<? super Map<String, Double>, Unit> onServerCost, Function3<? super String, ? super String, ? super C0R93, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onLogId, "onLogId");
        Intrinsics.checkNotNullParameter(onTaskId, "onTaskId");
        Intrinsics.checkNotNullParameter(onReceiveResponseCost, "onReceiveResponseCost");
        Intrinsics.checkNotNullParameter(onServerCost, "onServerCost");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onLogId;
        this.LIZIZ = onTaskId;
        this.LIZJ = onReceiveResponseCost;
        this.LIZLLL = onServerCost;
        this.LJ = onResult;
    }
}
