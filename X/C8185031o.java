package X;

import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8185031o {
    public final MutableRequest LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8185031o) && Intrinsics.areEqual(this.LIZ, ((C8185031o) obj).LIZ);
    }

    public final int hashCode() {
        MutableRequest mutableRequest = this.LIZ;
        if (mutableRequest == null) {
            return 0;
        }
        return mutableRequest.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterContext(requestData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8185031o() {
        this(null);
    }

    public C8185031o(MutableRequest mutableRequest) {
        this.LIZ = mutableRequest;
    }
}
