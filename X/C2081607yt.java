package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081607yt {

    @SerializedName("ac15day")
    public Integer LIZ;

    @SerializedName("uav")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081607yt)) {
            return false;
        }
        C2081607yt c2081607yt = (C2081607yt) obj;
        return Intrinsics.areEqual(this.LIZ, c2081607yt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2081607yt.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SatiParamForPitaya(ac15day=");
        sb.append(this.LIZ);
        sb.append(", uav=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C2081607yt() {
        this(null, null);
    }

    public C2081607yt(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
