package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855810yHg {

    @SerializedName(Scene.SCENE_SERVICE)
    public final List<String> LIZ;

    @SerializedName("biz_type")
    public final String LIZIZ;

    @SerializedName("task_id")
    public final long LIZJ;

    @SerializedName("task_key")
    public final String LIZLLL;

    @SerializedName("task_info")
    public final C2051307u0 LJ;

    @SerializedName("quota")
    public final int LJFF;

    @SerializedName("used_quota")
    public final int LJI;

    @SerializedName("expire_time")
    public final long LJII;

    @SerializedName("friend_white_list")
    public final List<Long> LJIIIIZZ;

    @SerializedName("friend_black_list")
    public final List<Long> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855810yHg)) {
            return false;
        }
        C1855810yHg c1855810yHg = (C1855810yHg) obj;
        return Intrinsics.areEqual(this.LIZ, c1855810yHg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1855810yHg.LIZIZ) && this.LIZJ == c1855810yHg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1855810yHg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1855810yHg.LJ) && this.LJFF == c1855810yHg.LJFF && this.LJI == c1855810yHg.LJI && this.LJII == c1855810yHg.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1855810yHg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1855810yHg.LJIIIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        C2051307u0 c2051307u0 = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (c2051307u0 == null ? 0 : c2051307u0.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        long j2 = this.LJII;
        int i2 = (iHashCode4 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<Long> list2 = this.LJIIIIZZ;
        int iHashCode5 = (i2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Long> list3 = this.LJIIIZ;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTask(scene=");
        sb.append(this.LIZ);
        sb.append(", bizType=");
        sb.append(this.LIZIZ);
        sb.append(", taskId=");
        sb.append(this.LIZJ);
        sb.append(", taskKey=");
        sb.append(this.LIZLLL);
        sb.append(", taskInfo=");
        sb.append(this.LJ);
        sb.append(", quota=");
        sb.append(this.LJFF);
        sb.append(", usedQuota=");
        sb.append(this.LJI);
        sb.append(", expireTime=");
        sb.append(this.LJII);
        sb.append(", friendWhiteList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", friendBlackList=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJII;
    }

    public final List<Long> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final List<String> LJFF() {
        return this.LIZ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final C2051307u0 LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public C1855810yHg() {
        this(null, null, 0L, null, null, 0, 0, 0L, null, null);
    }

    public static C1855810yHg LIZ(C1855810yHg c1855810yHg, int i, List list) {
        return new C1855810yHg(c1855810yHg.LIZ, c1855810yHg.LIZIZ, c1855810yHg.LIZJ, c1855810yHg.LIZLLL, c1855810yHg.LJ, c1855810yHg.LJFF, i, c1855810yHg.LJII, list, c1855810yHg.LJIIIZ);
    }

    public C1855810yHg(List<String> list, String str, long j, String str2, C2051307u0 c2051307u0, int i, int i2, long j2, List<Long> list2, List<Long> list3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = c2051307u0;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = j2;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = list3;
    }
}
