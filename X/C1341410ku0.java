package X;

import X.InterfaceC1340790kt0;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ku0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341410ku0<T extends InterfaceC1340790kt0> {
    public final List<T> LIZ;
    public final ICollectEventManager.CollectEventReason LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1341410ku0) {
            return CheckNpe.checkEqual(((C1341410ku0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectEventManager$BatchEvent:%s,%s,%s", LIZ());
    }

    public C1341410ku0(List collectDataList, ICollectEventManager.CollectEventReason reason) {
        Intrinsics.checkNotNullParameter(collectDataList, "collectDataList");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = collectDataList;
        this.LIZIZ = reason;
        this.LIZJ = "batch_management";
    }
}
