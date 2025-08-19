package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529400Kil {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("delete_version")
    public final Long LIZIZ;

    @SerializedName("delete_all_memory_time")
    public Long LIZJ;

    @SerializedName("delete_all_topic_time")
    public Long LIZLLL;

    @SerializedName("topic_records")
    public final List<C515680K4d> LJ;

    @SerializedName("delete_custom_archive_time")
    public Map<String, Long> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529400Kil)) {
            return false;
        }
        C529400Kil c529400Kil = (C529400Kil) obj;
        return Intrinsics.areEqual(this.LIZ, c529400Kil.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529400Kil.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529400Kil.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c529400Kil.LIZLLL) && Intrinsics.areEqual(this.LJ, c529400Kil.LJ) && Intrinsics.areEqual(this.LJFF, c529400Kil.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<C515680K4d> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Long> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrDeleteRecordResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", deleteVersion=");
        sb.append(this.LIZIZ);
        sb.append(", deleteAllMemoryTime=");
        sb.append(this.LIZJ);
        sb.append(", deleteAllTopicTime=");
        sb.append(this.LIZLLL);
        sb.append(", topicRecords=");
        sb.append(this.LJ);
        sb.append(", deleteCustomArchiveTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, Long> LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final List<C515680K4d> LJFF() {
        return this.LJ;
    }

    public C529400Kil() {
        this(null, null, null, null, null, null);
    }

    public C529400Kil(Integer num, Long l, Long l2, Long l3, List<C515680K4d> list, Map<String, Long> map) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = list;
        this.LJFF = map;
    }
}
