package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963900b57 {

    @SerializedName("node_info")
    public final C973390bKQ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963900b57) && Intrinsics.areEqual(this.LIZ, ((C963900b57) obj).LIZ);
    }

    public final int hashCode() {
        C973390bKQ c973390bKQ = this.LIZ;
        if (c973390bKQ == null) {
            return 0;
        }
        return c973390bKQ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeHeaderCardNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C973390bKQ LIZ() {
        return this.LIZ;
    }

    public C963900b57() {
        this(null);
    }

    public C963900b57(C973390bKQ c973390bKQ) {
        this.LIZ = c973390bKQ;
    }
}
