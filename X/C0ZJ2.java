package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJ2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ2 {
    public final C901420ZHt LIZ;
    public final INetworkModule.LoadState LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZJ2) {
            return CheckNpe.checkEqual(((C0ZJ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("INetworkModule$NetworkState:%s,%s", LIZ());
    }

    public C0ZJ2(C901420ZHt requestAction, INetworkModule.LoadState loadState) {
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        this.LIZ = requestAction;
        this.LIZIZ = loadState;
    }
}
