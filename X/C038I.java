package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038I, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038I {

    @SerializedName("delay_to_top_time")
    public final Long LIZ;

    @SerializedName("delay_draw_header")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C038I)) {
            return false;
        }
        C038I c038i = (C038I) obj;
        return Intrinsics.areEqual(this.LIZ, c038i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c038i.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GylPinToTopParams(delayTime=");
        sb.append(this.LIZ);
        sb.append(", delayHeader=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C038I() {
        this(500L, null);
    }

    public C038I(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
