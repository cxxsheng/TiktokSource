package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963910b58 {

    @SerializedName("node_info")
    public final C963920b59 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963910b58) && Intrinsics.areEqual(this.LIZ, ((C963910b58) obj).LIZ);
    }

    public final int hashCode() {
        C963920b59 c963920b59 = this.LIZ;
        if (c963920b59 == null) {
            return 0;
        }
        return c963920b59.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeHeaderToolEntranceNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963920b59 LIZ() {
        return this.LIZ;
    }

    public C963910b58() {
        this(null);
    }

    public C963910b58(C963920b59 c963920b59) {
        this.LIZ = c963920b59;
    }
}
