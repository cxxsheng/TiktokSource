package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4P, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4P {

    @SerializedName("cell_type")
    public String LIZ;

    @SerializedName("top_state")
    public Integer LIZIZ;

    @SerializedName("set_top_time")
    public Long LIZJ;

    @SerializedName("cancel_top_time")
    public Long LIZLLL;

    @SerializedName("cell_delete_time")
    public Long LJ;

    @SerializedName("cell_not_display_time")
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0K4P)) {
            return false;
        }
        C0K4P c0k4p = (C0K4P) obj;
        return Intrinsics.areEqual(this.LIZ, c0k4p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0k4p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0k4p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0k4p.LIZLLL) && Intrinsics.areEqual(this.LJ, c0k4p.LJ) && Intrinsics.areEqual(this.LJFF, c0k4p.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJFF;
        return iHashCode5 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizCellInfoContent(cellType=");
        sb.append(this.LIZ);
        sb.append(", topState=");
        sb.append(this.LIZIZ);
        sb.append(", setTopTime=");
        sb.append(this.LIZJ);
        sb.append(", cancelTopTime=");
        sb.append(this.LIZLLL);
        sb.append(", deleteTime=");
        sb.append(this.LJ);
        sb.append(", hideTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public C0K4P() {
        this(null, null, null, null, null, null);
    }

    public C0K4P(String str, Integer num, Long l, Long l2, Long l3, Long l4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
    }
}
