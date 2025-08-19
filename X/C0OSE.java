package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSE {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("room_unique_key")
    public final String LIZIZ;

    @SerializedName("ecom_entrance_form")
    public final String LIZJ;

    @SerializedName("source_page")
    public final Integer LIZLLL;

    @SerializedName("entrance_info")
    public final Map<String, Object> LJ;

    @SerializedName("add_to_cart_entrance_info")
    public final Map<String, Object> LJFF;

    @SerializedName("promotion")
    public final C0OPC LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OSE)) {
            return false;
        }
        C0OSE c0ose = (C0OSE) obj;
        return Intrinsics.areEqual(this.LIZ, c0ose.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ose.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ose.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ose.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ose.LJ) && Intrinsics.areEqual(this.LJFF, c0ose.LJFF) && Intrinsics.areEqual(this.LJI, c0ose.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        C0OPC c0opc = this.LJI;
        return iHashCode6 + (c0opc != null ? c0opc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IParams(roomId=");
        sb.append(this.LIZ);
        sb.append(", roomUniqueKey=");
        sb.append(this.LIZIZ);
        sb.append(", ecomEntranceForm=");
        sb.append(this.LIZJ);
        sb.append(", sourcePage=");
        sb.append(this.LIZLLL);
        sb.append(", entranceInfo=");
        sb.append(this.LJ);
        sb.append(", addToCartEntranceInfo=");
        sb.append(this.LJFF);
        sb.append(", promotion=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJ;
    }

    public final C0OPC LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public C0OSE() {
        this(null, null, null, null, null, null, null);
    }

    public C0OSE(String str, String str2, String str3, Integer num, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C0OPC c0opc) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = c0opc;
    }
}
