package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADG extends C1ADX {
    public final RequestType LIZ;

    @Override // X.C1ADX
    public final RequestType LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.C1ADX
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyStatus(requestType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1ADG(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1ADG) && this.LIZ == ((C1ADG) obj).LIZ) {
            return true;
        }
        return false;
    }
}
