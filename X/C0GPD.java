package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPD {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("tip")
    public final String LIZJ;

    @SerializedName("point_type")
    public final String LIZLLL;

    @SerializedName("point_num")
    public final Integer LJ;

    @SerializedName("task_id_list")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPD)) {
            return false;
        }
        C0GPD c0gpd = (C0GPD) obj;
        return this.LIZ == c0gpd.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gpd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gpd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gpd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gpd.LJ) && Intrinsics.areEqual(this.LJFF, c0gpd.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LJFF;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRecordTipInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", tip=");
        sb.append(this.LIZJ);
        sb.append(", pointType=");
        sb.append(this.LIZLLL);
        sb.append(", pointNum=");
        sb.append(this.LJ);
        sb.append(", taskIdList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C0GPD() {
        this(-1, null, null, null, null, null);
    }

    public C0GPD(int i, String str, String str2, String str3, Integer num, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = list;
    }
}
