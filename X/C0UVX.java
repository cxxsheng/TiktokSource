package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVX {

    @SerializedName("temp_id")
    public final String LIZ;

    @SerializedName("unmark_cnt")
    public final Integer LIZIZ;

    @SerializedName("last_nid_time")
    public final Long LIZJ;

    @SerializedName("temp_status")
    public final Integer LIZLLL;

    @SerializedName("msg_list")
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UVX)) {
            return false;
        }
        C0UVX c0uvx = (C0UVX) obj;
        return Intrinsics.areEqual(this.LIZ, c0uvx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uvx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uvx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uvx.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uvx.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseTemplateNoticeEntity(templateId=");
        sb.append(this.LIZ);
        sb.append(", unreadCount=");
        sb.append(this.LIZIZ);
        sb.append(", latestTime=");
        sb.append(this.LIZJ);
        sb.append(", templateStatus=");
        sb.append(this.LIZLLL);
        sb.append(", msgStrategyList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C0UVX() {
        this(null, null, null, null, null);
    }

    public final boolean LJFF(C0UVX c0uvx) {
        if (c0uvx == null || !Intrinsics.areEqual(this.LIZ, c0uvx.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c0uvx.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c0uvx.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c0uvx.LIZLLL)) {
            return false;
        }
        List<String> list = this.LJ;
        List<String> list2 = c0uvx.LJ;
        if (list != null ? list2 == null || list.size() != list2.size() || !Intrinsics.areEqual(CollectionsKt___CollectionsKt.sorted(list), CollectionsKt___CollectionsKt.sorted(list2)) : list2 != null) {
            return false;
        }
        return true;
    }

    public C0UVX(String str, Integer num, Long l, Integer num2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = num2;
        this.LJ = list;
    }
}
