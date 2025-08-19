package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963720b4p {

    @SerializedName("node_info")
    public final C963730b4q LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963720b4p) && Intrinsics.areEqual(this.LIZ, ((C963720b4p) obj).LIZ);
    }

    public final int hashCode() {
        C963730b4q c963730b4q = this.LIZ;
        if (c963730b4q == null) {
            return 0;
        }
        return c963730b4q.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatPopupNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963730b4q LIZ() {
        return this.LIZ;
    }

    public C963720b4p() {
        this(null);
    }

    public C963720b4p(C963730b4q c963730b4q) {
        this.LIZ = c963730b4q;
    }
}
