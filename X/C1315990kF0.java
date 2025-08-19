package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315990kF0 {

    @SerializedName("teen_activity_monitor_enable")
    public final boolean LIZ;

    @SerializedName("teen_activity_white_list")
    public final List<String> LIZIZ;

    @SerializedName("teen_activity_black_list")
    public final List<String> LIZJ;

    @SerializedName("teen_activity_monitor_kill_enable")
    public final boolean LIZLLL;

    @SerializedName("teen_activity_monitor_kill_except_white")
    public final boolean LJ;

    @SerializedName("teen_activity_kill_list")
    public final List<String> LJFF;

    @SerializedName("teen_activity_sample_list")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1315990kF0)) {
            return false;
        }
        C1315990kF0 c1315990kF0 = (C1315990kF0) obj;
        return this.LIZ == c1315990kF0.LIZ && Intrinsics.areEqual(this.LIZIZ, c1315990kF0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1315990kF0.LIZJ) && this.LIZLLL == c1315990kF0.LIZLLL && this.LJ == c1315990kF0.LJ && Intrinsics.areEqual(this.LJFF, c1315990kF0.LJFF) && Intrinsics.areEqual(this.LJI, c1315990kF0.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<String> list = this.LJFF;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenActivityMonitorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(", blackList=");
        sb.append(this.LIZJ);
        sb.append(", killEnable=");
        sb.append(this.LIZLLL);
        sb.append(", killExceptWhite=");
        sb.append(this.LJ);
        sb.append(", killList=");
        sb.append(this.LJFF);
        sb.append(", sampleList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public final List<String> LJFF() {
        return this.LIZIZ;
    }

    public C1315990kF0() {
        this(true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, false, null, null);
    }

    public C1315990kF0(boolean z, List<String> whiteList, List<String> blackList, boolean z2, boolean z3, List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        this.LIZ = z;
        this.LIZIZ = whiteList;
        this.LIZJ = blackList;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = list;
        this.LJI = list2;
    }
}
