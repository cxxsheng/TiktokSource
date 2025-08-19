package X;

import X.InterfaceC263170ACy;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ror, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607300ror<V extends InterfaceC263170ACy> implements InterfaceC263170ACy {
    public final C0A2X LIZ;
    public final V LIZIZ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MapType(");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(">)");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1607300ror)) {
            return false;
        }
        C1607300ror c1607300ror = (C1607300ror) obj;
        if (Intrinsics.areEqual(this.LIZ, c1607300ror.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1607300ror.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1607300ror(C0A2X keyType, V valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        this.LIZ = keyType;
        this.LIZIZ = valueType;
    }
}
