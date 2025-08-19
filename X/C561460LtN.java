package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561460LtN {
    public final boolean LIZ;
    public final InterfaceC561500LtR LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561460LtN)) {
            return false;
        }
        C561460LtN c561460LtN = (C561460LtN) obj;
        return this.LIZ == c561460LtN.LIZ && Intrinsics.areEqual(this.LIZIZ, c561460LtN.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        InterfaceC561500LtR interfaceC561500LtR = this.LIZIZ;
        return i + (interfaceC561500LtR == null ? 0 : interfaceC561500LtR.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigCheckResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C561460LtN() {
        this(true, null);
    }

    public C561460LtN(boolean z, InterfaceC561500LtR interfaceC561500LtR) {
        this.LIZ = z;
        this.LIZIZ = interfaceC561500LtR;
    }
}
