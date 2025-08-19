package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19642611mP {

    @SerializedName("support_reserve_platforms")
    public final Long LIZ;

    @SerializedName("reserved_status")
    public final Long LIZIZ;

    @SerializedName("gift_num")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19642611mP)) {
            return false;
        }
        C19642611mP c19642611mP = (C19642611mP) obj;
        return Intrinsics.areEqual(this.LIZ, c19642611mP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19642611mP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19642611mP.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleReserveButtonData(supportReservePlatform=");
        sb.append(this.LIZ);
        sb.append(", reserveStatus=");
        sb.append(this.LIZIZ);
        sb.append(", giftNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C19642611mP() {
        this(0L, null, null);
    }

    public C19642611mP(Long l, Long l2, Long l3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
    }
}
