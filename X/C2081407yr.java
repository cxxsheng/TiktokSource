package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081407yr {

    @SerializedName("hosts")
    public final List<String> LIZ;

    @SerializedName("launch_delay_time")
    public final Long LIZIZ;

    @SerializedName("launch_alive_time")
    public final Long LIZJ;

    @SerializedName("portrait_match_list")
    public final List<String> LIZLLL;

    @SerializedName("need_match_portrait")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081407yr)) {
            return false;
        }
        C2081407yr c2081407yr = (C2081407yr) obj;
        return Intrinsics.areEqual(this.LIZ, c2081407yr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2081407yr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2081407yr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2081407yr.LIZLLL) && Intrinsics.areEqual(this.LJ, c2081407yr.LJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreConnectLaunchItem(hosts=");
        sb.append(this.LIZ);
        sb.append(", launchDelayTime=");
        sb.append(this.LIZIZ);
        sb.append(", launchAliveTime=");
        sb.append(this.LIZJ);
        sb.append(", portraitMatchList=");
        sb.append(this.LIZLLL);
        sb.append(", needMatchPortrait=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZLLL;
    }

    public C2081407yr() {
        this(null, null, null, null, null);
    }

    public C2081407yr(List<String> list, Long l, Long l2, List<String> list2, Integer num) {
        this.LIZ = list;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = list2;
        this.LJ = num;
    }
}
