package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734740v8P {

    @SerializedName("keyboard_show")
    public final boolean LIZ;

    @SerializedName("keyboard_cost")
    public final boolean LIZIZ;

    @SerializedName("keyboard_show_rate")
    public final int LIZJ;

    @SerializedName("keyboard_cost_rate")
    public final int LIZLLL;

    @SerializedName("keyboard_cost_monitor_delay")
    public final long LJ;

    @SerializedName("set_text_from_black_list")
    public final List<String> LJFF;

    @SerializedName("sum_event")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734740v8P)) {
            return false;
        }
        C1734740v8P c1734740v8P = (C1734740v8P) obj;
        return this.LIZ == c1734740v8P.LIZ && this.LIZIZ == c1734740v8P.LIZIZ && this.LIZJ == c1734740v8P.LIZJ && this.LIZLLL == c1734740v8P.LIZLLL && this.LJ == c1734740v8P.LJ && Intrinsics.areEqual(this.LJFF, c1734740v8P.LJFF) && Intrinsics.areEqual(this.LJI, c1734740v8P.LJI);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LJFF;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMKeyboardMobConfig(keyboardShow=");
        sb.append(this.LIZ);
        sb.append(", keyboardCost=");
        sb.append(this.LIZIZ);
        sb.append(", keyboardShowRate=");
        sb.append(this.LIZJ);
        sb.append(", keyboardCostRate=");
        sb.append(this.LIZLLL);
        sb.append(", keyboardCostMonitorDelay=");
        sb.append(this.LJ);
        sb.append(", setTextFromBlackList=");
        sb.append(this.LJFF);
        sb.append(", sumEvent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public final List<String> LJI() {
        return this.LJI;
    }

    public C1734740v8P() {
        this(false, false, 5, 5, 1000L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"before", "after", "on", "refresh", "saveDraft"}));
    }

    public C1734740v8P(boolean z, boolean z2, int i, int i2, long j, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = list;
        this.LJI = list2;
    }
}
