package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6O {
    public final InterfaceC643860P7d LIZ;
    public final InterfaceC20993016yj LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P6O)) {
            return false;
        }
        C0P6O c0p6o = (C0P6O) obj;
        return Intrinsics.areEqual(this.LIZ, c0p6o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0p6o.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC643860P7d interfaceC643860P7d = this.LIZ;
        int iHashCode = (interfaceC643860P7d == null ? 0 : interfaceC643860P7d.hashCode()) * 31;
        InterfaceC20993016yj interfaceC20993016yj = this.LIZIZ;
        return iHashCode + (interfaceC20993016yj != null ? interfaceC20993016yj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IRTCPositionInfoParams(position=");
        sb.append(this.LIZ);
        sb.append(", orientation=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P6O(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        this.LIZ = interfaceC643860P7d;
        this.LIZIZ = interfaceC20993016yj;
    }
}
