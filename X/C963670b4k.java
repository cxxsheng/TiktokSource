package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963670b4k {

    @SerializedName("node_info")
    public final C963660b4j LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963670b4k) && Intrinsics.areEqual(this.LIZ, ((C963670b4k) obj).LIZ);
    }

    public final int hashCode() {
        C963660b4j c963660b4j = this.LIZ;
        if (c963660b4j == null) {
            return 0;
        }
        return c963660b4j.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatPendantNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963660b4j LIZ() {
        return this.LIZ;
    }

    public C963670b4k() {
        this(null);
    }

    public C963670b4k(C963660b4j c963660b4j) {
        this.LIZ = c963660b4j;
    }
}
