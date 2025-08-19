package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966260b8v {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("tab_change_strategy_list")
    public final List<C966240b8t> LIZIZ;

    @SerializedName("time_limit_strategy_list")
    public final List<C966240b8t> LIZJ;

    @SerializedName("anr_strategy")
    public final C966200b8p LIZLLL;

    @SerializedName("low_memory_strategy")
    public final C966230b8s LJ;

    @SerializedName("low_interactive_strategy")
    public final List<C966240b8t> LJFF;

    @SerializedName("black_tab_list")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966260b8v)) {
            return false;
        }
        C966260b8v c966260b8v = (C966260b8v) obj;
        return Intrinsics.areEqual(this.LIZ, c966260b8v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966260b8v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966260b8v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966260b8v.LIZLLL) && Intrinsics.areEqual(this.LJ, c966260b8v.LJ) && Intrinsics.areEqual(this.LJFF, c966260b8v.LJFF) && Intrinsics.areEqual(this.LJI, c966260b8v.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<C966240b8t> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C966240b8t> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C966200b8p c966200b8p = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c966200b8p == null ? 0 : c966200b8p.hashCode())) * 31;
        C966230b8s c966230b8s = this.LJ;
        int iHashCode5 = (iHashCode4 + (c966230b8s == null ? 0 : c966230b8s.hashCode())) * 31;
        List<C966240b8t> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJI;
        return iHashCode6 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabFragmentCleanStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", tabChangeStrategyList=");
        sb.append(this.LIZIZ);
        sb.append(", tabLeaveTimeStrategyList=");
        sb.append(this.LIZJ);
        sb.append(", anrStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", lowMemoryStrategy=");
        sb.append(this.LJ);
        sb.append(", lowInteractiveStrategy=");
        sb.append(this.LJFF);
        sb.append(", blackTabList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJI;
    }

    public C966260b8v() {
        this(0, null, null, null, null, null, null);
    }

    public final List<C966240b8t> LJ() {
        if (!LJIIJ()) {
            return null;
        }
        return this.LIZIZ;
    }

    public final List<C966240b8t> LJFF() {
        if (!LJIIJJI()) {
            return null;
        }
        return this.LIZJ;
    }

    public final C966240b8t LIZJ() {
        List<C966240b8t> list;
        if (!LJIIIIZZ() || (list = this.LJFF) == null) {
            return null;
        }
        return (C966240b8t) CollectionsKt___CollectionsKt.firstOrNull((List) list);
    }

    public final boolean LJII() {
        C966200b8p c966200b8p;
        if (!LJI() || (c966200b8p = this.LIZLLL) == null || !c966200b8p.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        C966230b8s c966230b8s;
        if (!LJI() || (c966230b8s = this.LJ) == null || !c966230b8s.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        if (!LJI()) {
            return false;
        }
        List<C966240b8t> list = this.LJFF;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((C966240b8t) it.next()).LJ()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final boolean LJIIJ() {
        if (!LJI()) {
            return false;
        }
        List<C966240b8t> list = this.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((C966240b8t) it.next()).LJ()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final boolean LJIIJJI() {
        if (!LJI()) {
            return false;
        }
        List<C966240b8t> list = this.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((C966240b8t) it.next()).LJ()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final boolean LJI() {
        C966200b8p c966200b8p = this.LIZLLL;
        if (c966200b8p != null && !c966200b8p.LIZIZ()) {
            return false;
        }
        C966230b8s c966230b8s = this.LJ;
        if (c966230b8s != null && !c966230b8s.LIZIZ()) {
            return false;
        }
        List<C966240b8t> list = this.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((C966240b8t) it.next()).LJ()) {
                    return false;
                }
            }
        }
        List<C966240b8t> list2 = this.LIZJ;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((C966240b8t) it2.next()).LJ()) {
                    return false;
                }
            }
        }
        List<C966240b8t> list3 = this.LJFF;
        if (list3 != null) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (!((C966240b8t) it3.next()).LJ()) {
                    return false;
                }
            }
        }
        Integer num = this.LIZ;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final C966240b8t LIZIZ(int i) {
        C966200b8p c966200b8p;
        if (!LJII() || (c966200b8p = this.LIZLLL) == null) {
            return null;
        }
        return c966200b8p.LIZ(i);
    }

    public final C966240b8t LIZLLL(long j, long j2) {
        C966230b8s c966230b8s;
        if (!LJIIIZ() || (c966230b8s = this.LJ) == null) {
            return null;
        }
        return c966230b8s.LIZ(j, j2);
    }

    public C966260b8v(Integer num, List<C966240b8t> list, List<C966240b8t> list2, C966200b8p c966200b8p, C966230b8s c966230b8s, List<C966240b8t> list3, List<String> list4) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = c966200b8p;
        this.LJ = c966230b8s;
        this.LJFF = list3;
        this.LJI = list4;
    }
}
