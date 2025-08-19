package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427090Gi8 {

    @SerializedName("config")
    public final AnonymousClass1006 LIZ;

    @SerializedName("room")
    public final String LIZIZ;

    @SerializedName("appointment_id")
    public final Long LIZJ;

    @SerializedName("has_subscribe")
    public Boolean LIZLLL;

    @SerializedName("anchor_id")
    public final Long LJ;

    @SerializedName("status")
    public final Integer LJFF;
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427090Gi8)) {
            return false;
        }
        C427090Gi8 c427090Gi8 = (C427090Gi8) obj;
        return Intrinsics.areEqual(this.LIZ, c427090Gi8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427090Gi8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c427090Gi8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c427090Gi8.LIZLLL) && Intrinsics.areEqual(this.LJ, c427090Gi8.LJ) && Intrinsics.areEqual(this.LJFF, c427090Gi8.LJFF) && this.LJI == c427090Gi8.LJI;
    }

    public final int hashCode() {
        AnonymousClass1006 anonymousClass1006 = this.LIZ;
        int iHashCode = (anonymousClass1006 == null ? 0 : anonymousClass1006.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJFF;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointmentInfo(config=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", appointmentID=");
        sb.append(this.LIZJ);
        sb.append(", hasSubscribe=");
        sb.append(this.LIZLLL);
        sb.append(", anchorID=");
        sb.append(this.LJ);
        sb.append(", status=");
        sb.append(this.LJFF);
        sb.append(", isFirstCardOnStartDay=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final AnonymousClass1006 LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public C427090Gi8() {
        this(null, null, 0L, Boolean.FALSE, 0L, 0, false);
    }

    public final void LJFF(Boolean bool) {
        this.LIZLLL = bool;
    }

    public C427090Gi8(AnonymousClass1006 anonymousClass1006, String str, Long l, Boolean bool, Long l2, Integer num, boolean z) {
        this.LIZ = anonymousClass1006;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = bool;
        this.LJ = l2;
        this.LJFF = num;
        this.LJI = z;
    }
}
