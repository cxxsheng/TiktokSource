package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037J {

    @SerializedName("scroll_dragging_min_gap")
    public final Long LIZ;

    @SerializedName("scroll_settling_min_gap")
    public final Long LIZIZ;

    @SerializedName("delay_selected_event")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037J)) {
            return false;
        }
        C037J c037j = (C037J) obj;
        return Intrinsics.areEqual(this.LIZ, c037j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c037j.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenerOptConfig(scrollDraggingMinGap=");
        sb.append(this.LIZ);
        sb.append(", scrollSettlingMinGap=");
        sb.append(this.LIZIZ);
        sb.append(", enableDelaySelectedEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C037J() {
        this(null, null, null);
    }

    public C037J(Long l, Long l2, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = bool;
    }
}
