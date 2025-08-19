package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1017903ri {

    @SerializedName("task_id")
    public Integer LIZ;

    @SerializedName("task_key")
    public String LIZIZ;

    @SerializedName("interval")
    public Integer LIZJ;

    @SerializedName("schema")
    public String LIZLLL;

    @SerializedName("fe_data")
    public String LJ;

    @SerializedName("index")
    public Integer LJFF;

    @SerializedName("unshow_reason")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1017903ri)) {
            return false;
        }
        C1017903ri c1017903ri = (C1017903ri) obj;
        return Intrinsics.areEqual(this.LIZ, c1017903ri.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1017903ri.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1017903ri.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1017903ri.LIZLLL) && Intrinsics.areEqual(this.LJ, c1017903ri.LJ) && Intrinsics.areEqual(this.LJFF, c1017903ri.LJFF) && Intrinsics.areEqual(this.LJI, c1017903ri.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideStatusData(taskId=");
        sb.append(this.LIZ);
        sb.append(", taskKey=");
        sb.append(this.LIZIZ);
        sb.append(", interval=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", feData=");
        sb.append(this.LJ);
        sb.append(", index=");
        sb.append(this.LJFF);
        sb.append(", unShowReason=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public C1017903ri() {
        this(null, null, null, null, null, null, null);
    }

    public C1017903ri(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num3;
        this.LJI = str4;
    }
}
