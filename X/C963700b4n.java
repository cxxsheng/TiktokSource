package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963700b4n {

    @SerializedName("node_info")
    public final C963710b4o LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963700b4n) && Intrinsics.areEqual(this.LIZ, ((C963700b4n) obj).LIZ);
    }

    public final int hashCode() {
        C963710b4o c963710b4o = this.LIZ;
        if (c963710b4o == null) {
            return 0;
        }
        return c963710b4o.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponBackgroundNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963710b4o LIZ() {
        return this.LIZ;
    }

    public C963700b4n() {
        this(null);
    }

    public C963700b4n(C963710b4o c963710b4o) {
        this.LIZ = c963710b4o;
    }
}
