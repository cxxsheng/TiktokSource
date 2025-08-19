package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPC {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("record_list")
    public final List<AigcGenerationStruct> LIZJ;

    @SerializedName("cursor")
    public final Long LIZLLL;

    @SerializedName("has_more")
    public final Boolean LJ;

    @SerializedName("limit_exceeded_counts")
    public final Long LJFF;

    @SerializedName("total_counts")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPC)) {
            return false;
        }
        C0GPC c0gpc = (C0GPC) obj;
        return this.LIZ == c0gpc.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gpc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gpc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gpc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gpc.LJ) && Intrinsics.areEqual(this.LJFF, c0gpc.LJFF) && Intrinsics.areEqual(this.LJI, c0gpc.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<AigcGenerationStruct> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJI;
        return iHashCode5 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIPortraitRecordListResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", recordList=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", limitExceededCounts=");
        sb.append(this.LJFF);
        sb.append(", totalCounts=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LJFF;
    }

    public final List<AigcGenerationStruct> LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final Long LJFF() {
        return this.LJI;
    }

    public C0GPC() {
        this(-1, null, null, null, null, null, null);
    }

    public C0GPC(int i, String str, List<AigcGenerationStruct> list, Long l, Boolean bool, Long l2, Long l3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = l;
        this.LJ = bool;
        this.LJFF = l2;
        this.LJI = l3;
    }
}
