package X;

import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.ies.im.core.api.net.NetworkType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865490yXI {
    public final NetworkState LIZ;
    public final NetworkType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865490yXI) {
            return CheckNpe.checkEqual(((C1865490yXI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkStateInfo:%s,%s", LIZ());
    }

    public C1865490yXI(NetworkState state, NetworkType type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = state;
        this.LIZIZ = type;
    }
}
