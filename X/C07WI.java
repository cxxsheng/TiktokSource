package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07WI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WI {
    public final String LIZ;
    public InterfaceC1927007Zx LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07WI)) {
            return false;
        }
        C07WI c07wi = (C07WI) obj;
        return Intrinsics.areEqual(this.LIZ, c07wi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07wi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1927007Zx interfaceC1927007Zx = this.LIZIZ;
        return iHashCode + (interfaceC1927007Zx == null ? 0 : interfaceC1927007Zx.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenerItem(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07WI() {
        this("", null);
    }

    public C07WI(String key, InterfaceC1927007Zx interfaceC1927007Zx) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = interfaceC1927007Zx;
    }
}
