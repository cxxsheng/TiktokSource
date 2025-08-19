package X;

import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912700ZkX {
    public final InterfaceC912680ZkV LIZ;
    public volatile ServiceState LIZIZ;
    public volatile AtomicInteger LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C912700ZkX) {
            return CheckNpe.checkEqual(((C912700ZkX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScheduleServiceManager$ServiceWrapper:%s,%s,%s,%s", LIZ());
    }

    public C912700ZkX(InterfaceC912680ZkV service) {
        ServiceState state = ServiceState.UNINITIALIZED;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = service;
        this.LIZIZ = state;
        this.LIZJ = atomicInteger;
        this.LIZLLL = jCurrentTimeMillis;
    }
}
