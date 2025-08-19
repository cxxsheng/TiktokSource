package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963440b4N {

    @SerializedName("node_info")
    public final C963430b4M LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963440b4N) && Intrinsics.areEqual(this.LIZ, ((C963440b4N) obj).LIZ);
    }

    public final int hashCode() {
        C963430b4M c963430b4M = this.LIZ;
        if (c963430b4M == null) {
            return 0;
        }
        return c963430b4M.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatBottomBarNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963430b4M LIZ() {
        return this.LIZ;
    }

    public C963440b4N() {
        this(null);
    }

    public C963440b4N(C963430b4M c963430b4M) {
        this.LIZ = c963430b4M;
    }
}
