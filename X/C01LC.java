package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LC {

    @SerializedName("live_time_workday_list")
    public final List<Double> LIZ;

    @SerializedName("fatigue_value_workday_list")
    public final List<Double> LIZIZ;

    @SerializedName("live_time_weekend_list")
    public final List<Double> LIZJ;

    @SerializedName("fatigue_value_weekend_list")
    public final List<Double> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LC)) {
            return false;
        }
        C01LC c01lc = (C01LC) obj;
        return Intrinsics.areEqual(this.LIZ, c01lc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01lc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01lc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01lc.LIZLLL);
    }

    public final int hashCode() {
        List<Double> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Double> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Double> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Double> list4 = this.LIZLLL;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DayDialogStrategy(usageMinutesWorkdayList=");
        sb.append(this.LIZ);
        sb.append(", fatigueWorkdayList=");
        sb.append(this.LIZIZ);
        sb.append(", usageMinutesWeekendList=");
        sb.append(this.LIZJ);
        sb.append(", fatigueWeekendList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LC() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C01LC(List<Double> list, List<Double> list2, List<Double> list3, List<Double> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
    }
}
