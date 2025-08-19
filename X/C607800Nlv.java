package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607800Nlv {

    @SerializedName("item_type")
    public Integer LIZ;

    @SerializedName("appointment_text")
    public String LIZIZ;

    @SerializedName("appointment_id")
    public Long LIZJ;

    @SerializedName("appointment_status")
    public Integer LIZLLL;

    @SerializedName("appointment_shcema")
    public String LJ;

    @SerializedName("product_num")
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607800Nlv)) {
            return false;
        }
        C607800Nlv c607800Nlv = (C607800Nlv) obj;
        return Intrinsics.areEqual(this.LIZ, c607800Nlv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607800Nlv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c607800Nlv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c607800Nlv.LIZLLL) && Intrinsics.areEqual(this.LJ, c607800Nlv.LJ) && Intrinsics.areEqual(this.LJFF, c607800Nlv.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.LJFF;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopHotLiveAppointmentDTO(itemType=");
        sb.append(this.LIZ);
        sb.append(", appointmentText=");
        sb.append(this.LIZIZ);
        sb.append(", appointmentId=");
        sb.append(this.LIZJ);
        sb.append(", appointmentStatus=");
        sb.append(this.LIZLLL);
        sb.append(", appointmentSchema=");
        sb.append(this.LJ);
        sb.append(", productNum=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C607800Nlv() {
        this(null, null, null, null, null, null);
    }

    public C607800Nlv(Integer num, String str, Long l, Integer num2, String str2, Long l2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = num2;
        this.LJ = str2;
        this.LJFF = l2;
    }
}
