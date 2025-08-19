package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19372310ju implements InterfaceC19374810kJ<InterfaceC19372210jt> {
    public final InterfaceC19372210jt LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19372310ju) && Intrinsics.areEqual(this.LIZ, ((C19372310ju) obj).LIZ);
    }

    public final int hashCode() {
        InterfaceC19372210jt interfaceC19372210jt = this.LIZ;
        if (interfaceC19372210jt == null) {
            return 0;
        }
        return interfaceC19372210jt.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserRemarkEditState(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19374810kJ
    public final InterfaceC1406270mac getData() {
        return this.LIZ;
    }

    public C19372310ju() {
        this(null);
    }

    public C19372310ju(InterfaceC19372210jt interfaceC19372210jt) {
        this.LIZ = interfaceC19372210jt;
    }
}
