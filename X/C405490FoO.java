package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405490FoO {

    @SerializedName("prize_activity_id")
    public final Long LIZ;

    @SerializedName("prize_id")
    public final Long LIZIZ;

    @SerializedName("prize_status")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405490FoO)) {
            return false;
        }
        C405490FoO c405490FoO = (C405490FoO) obj;
        return Intrinsics.areEqual(this.LIZ, c405490FoO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c405490FoO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c405490FoO.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotifyRequestBody(prizeActivityId=");
        sb.append(this.LIZ);
        sb.append(", prizeId=");
        sb.append(this.LIZIZ);
        sb.append(", prizeStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C405490FoO() {
        this(null, null, null);
    }

    public C405490FoO(Long l, Long l2, Integer num) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
    }
}
