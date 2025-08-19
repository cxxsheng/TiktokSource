package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KQ {

    @SerializedName("delay_time")
    public Long LIZ;

    @SerializedName("valid_days")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KQ)) {
            return false;
        }
        C01KQ c01kq = (C01KQ) obj;
        return Intrinsics.areEqual(this.LIZ, c01kq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01kq.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(delayTime=");
        sb.append(this.LIZ);
        sb.append(", validDays=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C01KQ() {
        this(0L, 0);
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public final void LIZLLL(Integer num) {
        this.LIZIZ = num;
    }

    public C01KQ(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
