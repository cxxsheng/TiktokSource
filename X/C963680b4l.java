package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963680b4l {

    @SerializedName("node_info")
    public final C963690b4m LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963680b4l) && Intrinsics.areEqual(this.LIZ, ((C963680b4l) obj).LIZ);
    }

    public final int hashCode() {
        C963690b4m c963690b4m = this.LIZ;
        if (c963690b4m == null) {
            return 0;
        }
        return c963690b4m.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabInfoNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963690b4m LIZ() {
        return this.LIZ;
    }

    public C963680b4l() {
        this(null);
    }

    public C963680b4l(C963690b4m c963690b4m) {
        this.LIZ = c963690b4m;
    }
}
