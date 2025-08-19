package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405500FoP {

    @SerializedName("coupon")
    public final C1111110euY LIZ;

    @SerializedName("prize_activity_id")
    public final Long LIZIZ;

    @SerializedName("prize_id")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405500FoP)) {
            return false;
        }
        C405500FoP c405500FoP = (C405500FoP) obj;
        return Intrinsics.areEqual(this.LIZ, c405500FoP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c405500FoP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c405500FoP.LIZJ);
    }

    public final int hashCode() {
        C1111110euY c1111110euY = this.LIZ;
        int iHashCode = (c1111110euY == null ? 0 : c1111110euY.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitInfo(coupon=");
        sb.append(this.LIZ);
        sb.append(", prizeActivityId=");
        sb.append(this.LIZIZ);
        sb.append(", prizeId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1111110euY LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C405500FoP() {
        this(new C1111110euY("", "", "", null, null), 0L, 0L);
    }

    public C405500FoP(C1111110euY c1111110euY, Long l, Long l2) {
        this.LIZ = c1111110euY;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
