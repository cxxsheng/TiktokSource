package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Csg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331710Csg {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("ad_refer")
    public final String LIZ;

    @SerializedName("ad_label")
    public final String LIZIZ;

    @SerializedName("event_name")
    public final String LIZJ;

    @SerializedName("params")
    public final Map<String, Object> LIZLLL;

    @SerializedName("group_id")
    public final String LJ;

    @SerializedName("event_type")
    public final Integer LJFF;

    @SerializedName("timestamp_key")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C331710Csg)) {
            return false;
        }
        C331710Csg c331710Csg = (C331710Csg) obj;
        return Intrinsics.areEqual(this.LIZ, c331710Csg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c331710Csg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c331710Csg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c331710Csg.LIZLLL) && Intrinsics.areEqual(this.LJ, c331710Csg.LJ) && Intrinsics.areEqual(this.LJFF, c331710Csg.LJFF) && Intrinsics.areEqual(this.LJI, c331710Csg.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLogAction(adRefer=");
        sb.append(this.LIZ);
        sb.append(", adLabel=");
        sb.append(this.LIZIZ);
        sb.append(", eventName=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", eventType=");
        sb.append(this.LJFF);
        sb.append(", timestampKey=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Map<String, Object> LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJI;
    }

    public C331710Csg() {
        this(null, null, null, null, null, null, null);
    }

    public C331710Csg(String str, String str2, String str3, Map<String, ? extends Object> map, String str4, Integer num, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
        this.LJ = str4;
        this.LJFF = num;
        this.LJI = str5;
    }
}
