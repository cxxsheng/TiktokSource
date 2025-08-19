package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8Q, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8Q {

    @SerializedName("agg_card_id")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0A8Q) && Intrinsics.areEqual(this.LIZ, ((C0A8Q) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggCardOperateInfo(aggCardId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A8Q() {
        this(null);
    }

    public C0A8Q(Long l) {
        this.LIZ = l;
    }
}
