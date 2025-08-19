package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963450b4O {

    @SerializedName("node_info")
    public final C963460b4P LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963450b4O) && Intrinsics.areEqual(this.LIZ, ((C963450b4O) obj).LIZ);
    }

    public final int hashCode() {
        C963460b4P c963460b4P = this.LIZ;
        if (c963460b4P == null) {
            return 0;
        }
        return c963460b4P.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatTopGrouponTabGuideNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963460b4P LIZ() {
        return this.LIZ;
    }

    public C963450b4O() {
        this(null);
    }

    public C963450b4O(C963460b4P c963460b4P) {
        this.LIZ = c963460b4P;
    }
}
