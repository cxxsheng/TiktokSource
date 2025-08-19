package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807390Vf4 {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("bind_type")
    public final String LIZIZ;

    @SerializedName("priority")
    public final int LIZJ;

    @SerializedName("popup_interval")
    public final long LIZLLL;

    @SerializedName("popup_total_times")
    public final int LJ;

    @SerializedName("page_scene_configs")
    public final List<C807500VfF> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807390Vf4)) {
            return false;
        }
        C807390Vf4 c807390Vf4 = (C807390Vf4) obj;
        return Intrinsics.areEqual(this.LIZ, c807390Vf4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c807390Vf4.LIZIZ) && this.LIZJ == c807390Vf4.LIZJ && this.LIZLLL == c807390Vf4.LIZLLL && this.LJ == c807390Vf4.LJ && Intrinsics.areEqual(this.LJFF, c807390Vf4.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ) * 31;
        List<C807500VfF> list = this.LJFF;
        return i + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopTask(taskId=");
        sb.append(this.LIZ);
        sb.append(", bindType=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", popInterval=");
        sb.append(this.LIZLLL);
        sb.append(", popMaxTimes=");
        sb.append(this.LJ);
        sb.append(", sceneList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final List<C807500VfF> LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C807390Vf4() {
        this("", null, 0, 0L, 0, null);
    }

    public C807390Vf4(String str, String str2, int i, long j, int i2, List<C807500VfF> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = i2;
        this.LJFF = list;
    }
}
