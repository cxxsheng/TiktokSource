package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407580Frl {

    @SerializedName("type")
    public final Long LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("min_cursor")
    public final Long LIZJ;

    @SerializedName("max_cursor")
    public final Long LIZLLL;

    @SerializedName("has_more")
    public final Boolean LJ;

    @SerializedName("video_list")
    public final List<C409370Fue> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407580Frl)) {
            return false;
        }
        C407580Frl c407580Frl = (C407580Frl) obj;
        return Intrinsics.areEqual(this.LIZ, c407580Frl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407580Frl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407580Frl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407580Frl.LIZLLL) && Intrinsics.areEqual(this.LJ, c407580Frl.LJ) && Intrinsics.areEqual(this.LJFF, c407580Frl.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<C409370Fue> list = this.LJFF;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkVideoListResponse(type=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", minCursor=");
        sb.append(this.LIZJ);
        sb.append(", maxCursor=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", videoList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C409370Fue> LIZJ() {
        return this.LJFF;
    }

    public C407580Frl() {
        this(null, null, null, null, null, null);
    }

    public C407580Frl(Long l, Integer num, Long l2, Long l3, Boolean bool, List<C409370Fue> list) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = bool;
        this.LJFF = list;
    }
}
