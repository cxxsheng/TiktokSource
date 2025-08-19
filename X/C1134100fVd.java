package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134100fVd {

    @SerializedName("task_id")
    public final Long LIZ;

    @SerializedName("task_key")
    public final String LIZIZ;

    @SerializedName("cur_times")
    public final Integer LIZJ;

    @SerializedName("max_times")
    public final Integer LIZLLL;

    @SerializedName("task_completed")
    public final Boolean LJ;

    @SerializedName("mask_data")
    public final C968290bCC LJFF;

    @SerializedName("pendant")
    public final C1132990fTq LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134100fVd)) {
            return false;
        }
        C1134100fVd c1134100fVd = (C1134100fVd) obj;
        return Intrinsics.areEqual(this.LIZ, c1134100fVd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134100fVd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134100fVd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134100fVd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134100fVd.LJ) && Intrinsics.areEqual(this.LJFF, c1134100fVd.LJFF) && Intrinsics.areEqual(this.LJI, c1134100fVd.LJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        C968290bCC c968290bCC = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c968290bCC == null ? 0 : c968290bCC.hashCode())) * 31;
        C1132990fTq c1132990fTq = this.LJI;
        return iHashCode6 + (c1132990fTq != null ? c1132990fTq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwipeTask(taskId=");
        sb.append(this.LIZ);
        sb.append(", taskKey=");
        sb.append(this.LIZIZ);
        sb.append(", curTimes=");
        sb.append(this.LIZJ);
        sb.append(", maxTimes=");
        sb.append(this.LIZLLL);
        sb.append(", taskCompleted=");
        sb.append(this.LJ);
        sb.append(", maskData=");
        sb.append(this.LJFF);
        sb.append(", pendant=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final C968290bCC LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final C1132990fTq LIZLLL() {
        return this.LJI;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public final Long LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C1134100fVd() {
        this(null, null, null, null, null, null, null);
    }

    public C1134100fVd(Long l, String str, Integer num, Integer num2, Boolean bool, C968290bCC c968290bCC, C1132990fTq c1132990fTq) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = bool;
        this.LJFF = c968290bCC;
        this.LJI = c1132990fTq;
    }
}
