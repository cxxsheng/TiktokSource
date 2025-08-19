package X;

import X.InterfaceC1340790kt0;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341400ktz<T extends InterfaceC1340790kt0> {
    public final T LIZ;
    public final ICollectEventManager.CollectEventReason LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1341400ktz) {
            return CheckNpe.checkEqual(((C1341400ktz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectEventManager$Event:%s,%s,%s", LIZ());
    }

    public C1341400ktz(T collectData, ICollectEventManager.CollectEventReason reason, String from) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = collectData;
        this.LIZIZ = reason;
        this.LIZJ = from;
    }
}
