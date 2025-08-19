package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247617yh implements InterfaceC263170ACy {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageType(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21247617yh(String protoName) {
        Intrinsics.checkNotNullParameter(protoName, "protoName");
        this.LIZ = protoName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C21247617yh) && Intrinsics.areEqual(this.LIZ, ((C21247617yh) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
