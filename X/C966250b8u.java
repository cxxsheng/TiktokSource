package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966250b8u {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("anr_strategy")
    public final C966200b8p LIZIZ;

    @SerializedName("low_memory_strategy")
    public final C966230b8s LIZJ;

    @SerializedName("tab_change_strategy")
    public final C966240b8t LIZLLL;

    @SerializedName("time_limit_strategy")
    public final C966240b8t LJ;

    @SerializedName("low_interactive_strategy")
    public final C966240b8t LJFF;

    @SerializedName("black_tab_list")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966250b8u)) {
            return false;
        }
        C966250b8u c966250b8u = (C966250b8u) obj;
        return Intrinsics.areEqual(this.LIZ, c966250b8u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966250b8u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966250b8u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966250b8u.LIZLLL) && Intrinsics.areEqual(this.LJ, c966250b8u.LJ) && Intrinsics.areEqual(this.LJFF, c966250b8u.LJFF) && Intrinsics.areEqual(this.LJI, c966250b8u.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C966200b8p c966200b8p = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c966200b8p == null ? 0 : c966200b8p.hashCode())) * 31;
        C966230b8s c966230b8s = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c966230b8s == null ? 0 : c966230b8s.hashCode())) * 31;
        C966240b8t c966240b8t = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c966240b8t == null ? 0 : c966240b8t.hashCode())) * 31;
        C966240b8t c966240b8t2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c966240b8t2 == null ? 0 : c966240b8t2.hashCode())) * 31;
        C966240b8t c966240b8t3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c966240b8t3 == null ? 0 : c966240b8t3.hashCode())) * 31;
        List<String> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopTabFragmentCleanStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", anrStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", lowMemoryStrategy=");
        sb.append(this.LIZJ);
        sb.append(", tabChangeStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", timeLimitStrategy=");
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

    public C966250b8u() {
        this(0, null, null, null, null, null, null);
    }

    public final C966240b8t LIZJ() {
        if (!LJIIIZ()) {
            return null;
        }
        return this.LJFF;
    }

    public final C966240b8t LJ() {
        C966240b8t c966240b8t;
        if (LJI() && (c966240b8t = this.LIZLLL) != null && c966240b8t.LJ()) {
            return this.LIZLLL;
        }
        return null;
    }

    public final C966240b8t LJFF() {
        C966240b8t c966240b8t;
        if (LJI() && (c966240b8t = this.LJ) != null && c966240b8t.LJ()) {
            return this.LJ;
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        C966200b8p c966200b8p;
        if (!LJI() || (c966200b8p = this.LIZIZ) == null || !c966200b8p.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        C966240b8t c966240b8t;
        if (!LJI() || (c966240b8t = this.LJFF) == null || !c966240b8t.LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJ() {
        C966230b8s c966230b8s;
        if (!LJI() || (c966230b8s = this.LIZJ) == null || !c966230b8s.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        C966240b8t c966240b8t;
        C966240b8t c966240b8t2;
        if (LJIIIIZZ() || LJIIJ()) {
            return true;
        }
        if (LJI() && (c966240b8t2 = this.LIZLLL) != null && c966240b8t2.LJ()) {
            return true;
        }
        if ((LJI() && (c966240b8t = this.LJ) != null && c966240b8t.LJ()) || LJIIIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        Integer num;
        C966200b8p c966200b8p = this.LIZIZ;
        if (c966200b8p != null && !c966200b8p.LIZIZ()) {
            return false;
        }
        C966230b8s c966230b8s = this.LIZJ;
        if (c966230b8s != null && !c966230b8s.LIZIZ()) {
            return false;
        }
        C966240b8t c966240b8t = this.LIZLLL;
        if (c966240b8t != null && !c966240b8t.LJ()) {
            return false;
        }
        C966240b8t c966240b8t2 = this.LJ;
        if (c966240b8t2 != null && !c966240b8t2.LJ()) {
            return false;
        }
        C966240b8t c966240b8t3 = this.LJFF;
        if ((c966240b8t3 != null && !c966240b8t3.LJ()) || (num = this.LIZ) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final C966240b8t LIZIZ(int i) {
        C966200b8p c966200b8p;
        if (!LJIIIIZZ() || (c966200b8p = this.LIZIZ) == null) {
            return null;
        }
        return c966200b8p.LIZ(i);
    }

    public final C966240b8t LIZLLL(long j, long j2) {
        C966230b8s c966230b8s;
        if (!LJIIJ() || (c966230b8s = this.LIZJ) == null) {
            return null;
        }
        return c966230b8s.LIZ(j, j2);
    }

    public C966250b8u(Integer num, C966200b8p c966200b8p, C966230b8s c966230b8s, C966240b8t c966240b8t, C966240b8t c966240b8t2, C966240b8t c966240b8t3, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = c966200b8p;
        this.LIZJ = c966230b8s;
        this.LIZLLL = c966240b8t;
        this.LJ = c966240b8t2;
        this.LJFF = c966240b8t3;
        this.LJI = list;
    }
}
