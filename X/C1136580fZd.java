package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136580fZd {

    @SerializedName("read_task_list")
    public final List<C1136570fZc> LIZ;

    @SerializedName("pendant")
    public C1132990fTq LIZIZ;

    @SerializedName("reward_toast")
    public C1109560es3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136580fZd)) {
            return false;
        }
        C1136580fZd c1136580fZd = (C1136580fZd) obj;
        return Intrinsics.areEqual(this.LIZ, c1136580fZd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1136580fZd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1136580fZd.LIZJ);
    }

    public final int hashCode() {
        List<C1136570fZc> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1132990fTq c1132990fTq = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132990fTq == null ? 0 : c1132990fTq.hashCode())) * 31;
        C1109560es3 c1109560es3 = this.LIZJ;
        return iHashCode2 + (c1109560es3 != null ? c1109560es3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletVideoModel(readTaskList=");
        sb.append(this.LIZ);
        sb.append(", pendantData=");
        sb.append(this.LIZIZ);
        sb.append(", rewardToast=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1132990fTq LIZ() {
        return this.LIZIZ;
    }

    public final List<C1136570fZc> LIZIZ() {
        return this.LIZ;
    }

    public final C1109560es3 LIZJ() {
        return this.LIZJ;
    }

    public C1136580fZd() {
        this(null, null, null);
    }

    public C1136580fZd(List<C1136570fZc> list, C1132990fTq c1132990fTq, C1109560es3 c1109560es3) {
        this.LIZ = list;
        this.LIZIZ = c1132990fTq;
        this.LIZJ = c1109560es3;
    }
}
