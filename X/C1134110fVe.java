package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134110fVe {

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
    public final C968300bCD LJFF;

    @SerializedName("pendant")
    public final C1133690fUy LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134110fVe)) {
            return false;
        }
        C1134110fVe c1134110fVe = (C1134110fVe) obj;
        return Intrinsics.areEqual(this.LIZ, c1134110fVe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134110fVe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134110fVe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134110fVe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134110fVe.LJ) && Intrinsics.areEqual(this.LJFF, c1134110fVe.LJFF) && Intrinsics.areEqual(this.LJI, c1134110fVe.LJI);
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
        C968300bCD c968300bCD = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c968300bCD == null ? 0 : c968300bCD.hashCode())) * 31;
        C1133690fUy c1133690fUy = this.LJI;
        return iHashCode6 + (c1133690fUy != null ? c1133690fUy.hashCode() : 0);
    }

    public C1134110fVe() {
        this(null, null, null, null, null, null, null);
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

    public C1134110fVe(Long l, String str, Integer num, Integer num2, Boolean bool, C968300bCD c968300bCD, C1133690fUy c1133690fUy) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = bool;
        this.LJFF = c968300bCD;
        this.LJI = c1133690fUy;
    }
}
