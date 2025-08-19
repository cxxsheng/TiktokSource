package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419180GOz {

    @SerializedName("fetch_task_status")
    public final FetchTaskStatus LIZ;

    @SerializedName("record_list")
    public final List<AigcGenerationStruct> LIZIZ;

    @SerializedName("limit_exceeded_counts")
    public Long LIZJ;

    @SerializedName("total_counts")
    public Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419180GOz)) {
            return false;
        }
        C419180GOz c419180GOz = (C419180GOz) obj;
        return this.LIZ == c419180GOz.LIZ && Intrinsics.areEqual(this.LIZIZ, c419180GOz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c419180GOz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c419180GOz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRecordListInfoModel(fetchTaskStatus=");
        sb.append(this.LIZ);
        sb.append(", recordList=");
        sb.append(this.LIZIZ);
        sb.append(", limitExceededCounts=");
        sb.append(this.LIZJ);
        sb.append(", totalCounts=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FetchTaskStatus LJ() {
        return this.LIZ;
    }

    public final Long LJFF() {
        return this.LIZJ;
    }

    public final List<AigcGenerationStruct> LJI() {
        return this.LIZIZ;
    }

    public final Long LJII() {
        return this.LIZLLL;
    }

    public C419180GOz(FetchTaskStatus fetchTaskStatus, List<AigcGenerationStruct> recordList, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(fetchTaskStatus, "fetchTaskStatus");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        this.LIZ = fetchTaskStatus;
        this.LIZIZ = recordList;
        this.LIZJ = l;
        this.LIZLLL = l2;
    }
}
