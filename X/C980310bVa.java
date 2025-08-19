package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.Objects;

/* renamed from: X.0bVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980310bVa {
    public final boolean LIZ;
    public final NetworkState LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C980310bVa) {
            return CheckNpe.checkEqual(((C980310bVa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetectResult:%s,%s", LIZ());
    }

    public C980310bVa(boolean z, NetworkState networkState) {
        this.LIZ = z;
        this.LIZIZ = networkState;
    }
}
