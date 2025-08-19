package X;

import X.InterfaceC263170ACy;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607280rop<E extends InterfaceC263170ACy> implements InterfaceC263170ACy {
    public final E LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepeatedType(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1607280rop(E elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.LIZ = elementType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1607280rop) && Intrinsics.areEqual(this.LIZ, ((C1607280rop) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
