package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963470b4Q {

    @SerializedName("play_infos")
    public final List<C1752000vaF> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963470b4Q) && Intrinsics.areEqual(this.LIZ, ((C963470b4Q) obj).LIZ);
    }

    public final int hashCode() {
        List<C1752000vaF> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchVideoInfo(playInfos=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1752000vaF> LIZ() {
        return this.LIZ;
    }

    public C963470b4Q() {
        this(null);
    }

    public C963470b4Q(List<C1752000vaF> list) {
        this.LIZ = list;
    }
}
