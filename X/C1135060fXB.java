package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135060fXB {

    @SerializedName("task_type")
    public final Integer LIZ;

    @SerializedName("count_down_task")
    public final C1135050fXA LIZIZ;

    @SerializedName("type")
    public final Integer LIZJ;

    @SerializedName("pendant")
    public final C1132990fTq LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135060fXB)) {
            return false;
        }
        C1135060fXB c1135060fXB = (C1135060fXB) obj;
        return Intrinsics.areEqual(this.LIZ, c1135060fXB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135060fXB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135060fXB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1135060fXB.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1135050fXA c1135050fXA = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1135050fXA == null ? 0 : c1135050fXA.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1132990fTq c1132990fTq = this.LIZLLL;
        return iHashCode3 + (c1132990fTq != null ? c1132990fTq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantTask(taskType=");
        sb.append(this.LIZ);
        sb.append(", countDownTask=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", pendant=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1135050fXA LIZ() {
        return this.LIZIZ;
    }

    public final C1132990fTq LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1135060fXB() {
        this(null, null, null, null);
    }

    public C1135060fXB(Integer num, C1135050fXA c1135050fXA, Integer num2, C1132990fTq c1132990fTq) {
        this.LIZ = num;
        this.LIZIZ = c1135050fXA;
        this.LIZJ = num2;
        this.LIZLLL = c1132990fTq;
    }
}
