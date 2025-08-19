package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103720eid {

    @SerializedName("task_finish")
    public final C1103740eif LIZ;

    @SerializedName("task_pause")
    public final C1103760eih LIZIZ;

    @SerializedName("task_start")
    public final C964510b66 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103720eid)) {
            return false;
        }
        C1103720eid c1103720eid = (C1103720eid) obj;
        return Intrinsics.areEqual(this.LIZ, c1103720eid.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103720eid.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103720eid.LIZJ);
    }

    public final int hashCode() {
        C1103740eif c1103740eif = this.LIZ;
        int iHashCode = (c1103740eif == null ? 0 : c1103740eif.hashCode()) * 31;
        C1103760eih c1103760eih = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1103760eih == null ? 0 : c1103760eih.hashCode())) * 31;
        C964510b66 c964510b66 = this.LIZJ;
        return iHashCode2 + (c964510b66 != null ? c964510b66.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskStateAction(taskFinishAction=");
        sb.append(this.LIZ);
        sb.append(", taskPauseAction=");
        sb.append(this.LIZIZ);
        sb.append(", taskStartAction=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1103740eif LIZ() {
        return this.LIZ;
    }

    public final C1103760eih LIZIZ() {
        return this.LIZIZ;
    }

    public final C964510b66 LIZJ() {
        return this.LIZJ;
    }

    public C1103720eid() {
        this(null, null, null);
    }

    public C1103720eid(C1103740eif c1103740eif, C1103760eih c1103760eih, C964510b66 c964510b66) {
        this.LIZ = c1103740eif;
        this.LIZIZ = c1103760eih;
        this.LIZJ = c964510b66;
    }
}
