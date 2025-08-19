package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561630Lte {
    public final Class<? extends InterfaceC807002yn> LIZ;
    public final InterfaceC561440LtL LIZIZ;

    public /* synthetic */ C561630Lte() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561630Lte)) {
            return false;
        }
        C561630Lte c561630Lte = (C561630Lte) obj;
        return Intrinsics.areEqual(this.LIZ, c561630Lte.LIZ) && Intrinsics.areEqual(this.LIZIZ, c561630Lte.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC561440LtL interfaceC561440LtL = this.LIZIZ;
        return iHashCode + (interfaceC561440LtL == null ? 0 : interfaceC561440LtL.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigInfo(clazz=");
        sb.append(this.LIZ);
        sb.append(", configChecker=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C561630Lte(Class<? extends InterfaceC807002yn> clazz, InterfaceC561440LtL interfaceC561440LtL) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
        this.LIZIZ = interfaceC561440LtL;
    }
}
