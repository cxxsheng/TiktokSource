package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADF extends C1ADX {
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
        sb.append("LoadingStatus(requestType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1ADF(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1ADF) && this.LIZ == ((C1ADF) obj).LIZ) {
            return true;
        }
        return false;
    }
}
