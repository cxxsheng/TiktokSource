package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWH {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("task_id")
    public final Integer LIZIZ;

    @SerializedName("count")
    public final Integer LIZJ;

    @SerializedName("customer_time")
    public final Long LIZLLL;

    @SerializedName("action_type")
    public final Integer LJ;

    @SerializedName("action_time")
    public final Long LJFF;

    @SerializedName("scene_type")
    public final Integer LJI;

    @SerializedName("transparent_transmission_data")
    public final String LJII;

    @SerializedName("pv_data")
    public final String LJIIIIZZ;

    @SerializedName("user_location_enable")
    public final Boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FWH)) {
            return false;
        }
        C0FWH c0fwh = (C0FWH) obj;
        return this.LIZ == c0fwh.LIZ && Intrinsics.areEqual(this.LIZIZ, c0fwh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fwh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0fwh.LIZLLL) && Intrinsics.areEqual(this.LJ, c0fwh.LJ) && Intrinsics.areEqual(this.LJFF, c0fwh.LJFF) && Intrinsics.areEqual(this.LJI, c0fwh.LJI) && Intrinsics.areEqual(this.LJII, c0fwh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0fwh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0fwh.LJIIIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        return iHashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetTaskParams(type=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", customerTime=");
        sb.append(this.LIZLLL);
        sb.append(", actionType=");
        sb.append(this.LJ);
        sb.append(", actionTime=");
        sb.append(this.LJFF);
        sb.append(", sceneType=");
        sb.append(this.LJI);
        sb.append(", transparentTransmissionData=");
        sb.append(this.LJII);
        sb.append(", pvData=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableVideoSearch=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FWH() {
        this(0, null, null, null, null, null, null, null, null, null);
    }

    public C0FWH(int i, Integer num, Integer num2, Long l, Integer num3, Long l2, Integer num4, String str, String str2, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = l;
        this.LJ = num3;
        this.LJFF = l2;
        this.LJI = num4;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = bool;
    }
}
