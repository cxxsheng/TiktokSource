package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407780Fs5 {

    @SerializedName("type_list")
    public final List<Integer> LIZ;

    @SerializedName("conversation_type")
    public final Integer LIZIZ;

    @SerializedName("conversation_short_id")
    public final Long LIZJ;

    @SerializedName("overall_progress")
    public final Long LIZLLL;

    @SerializedName("target_progress")
    public final Long LJ;

    @SerializedName("compeleted")
    public final Boolean LJFF;

    @SerializedName("version")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407780Fs5)) {
            return false;
        }
        C407780Fs5 c407780Fs5 = (C407780Fs5) obj;
        return Intrinsics.areEqual(this.LIZ, c407780Fs5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407780Fs5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407780Fs5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407780Fs5.LIZLLL) && Intrinsics.areEqual(this.LJ, c407780Fs5.LJ) && Intrinsics.areEqual(this.LJFF, c407780Fs5.LJFF) && Intrinsics.areEqual(this.LJI, c407780Fs5.LJI);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l4 = this.LJI;
        return iHashCode6 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveReportRequestBody(typeList=");
        sb.append(this.LIZ);
        sb.append(", conversationType=");
        sb.append(this.LIZIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZJ);
        sb.append(", overallProgress=");
        sb.append(this.LIZLLL);
        sb.append(", targetProgress=");
        sb.append(this.LJ);
        sb.append(", completed=");
        sb.append(this.LJFF);
        sb.append(", version=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407780Fs5() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, 0L, 0L, 0L, Boolean.FALSE, 0L);
    }

    public C407780Fs5(List<Integer> list, Integer num, Long l, Long l2, Long l3, Boolean bool, Long l4) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = bool;
        this.LJI = l4;
    }
}
