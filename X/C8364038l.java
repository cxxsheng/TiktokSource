package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8364038l {

    @SerializedName("enable_pre_create")
    public Integer LIZ;

    @SerializedName("pre_create_time_interval")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8364038l)) {
            return false;
        }
        C8364038l c8364038l = (C8364038l) obj;
        return Intrinsics.areEqual(this.LIZ, c8364038l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8364038l.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerCreateV2Config(enablePreCreateV2=");
        sb.append(this.LIZ);
        sb.append(", preCreateInterval=");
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

    public C8364038l() {
        this(0, 5000L);
    }

    public C8364038l(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
