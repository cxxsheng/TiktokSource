package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335231GMk {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("normal_small_card_config")
    public C2335241GMl LIZIZ;

    @SerializedName("normal_large_card_config")
    public C2335241GMl LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335231GMk)) {
            return false;
        }
        C2335231GMk c2335231GMk = (C2335231GMk) obj;
        return Intrinsics.areEqual(this.LIZ, c2335231GMk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2335231GMk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2335231GMk.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C2335241GMl c2335241GMl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2335241GMl == null ? 0 : c2335241GMl.hashCode())) * 31;
        C2335241GMl c2335241GMl2 = this.LIZJ;
        return iHashCode2 + (c2335241GMl2 != null ? c2335241GMl2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JXDoubleColumnCardConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", normalSmallCard=");
        sb.append(this.LIZIZ);
        sb.append(", normalLargeCard=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final C2335241GMl LIZIZ() {
        return this.LIZJ;
    }

    public final C2335241GMl LIZJ() {
        return this.LIZIZ;
    }

    public C2335231GMk() {
        C2335201GMh c2335201GMh = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh2 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh3 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh3.LJFF(0);
        c2335201GMh3.LIZLLL(14);
        C2335201GMh c2335201GMh4 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh4.LJFF(0);
        c2335201GMh4.LIZLLL(16);
        C2335241GMl c2335241GMl = new C2335241GMl(c2335201GMh, c2335201GMh2, 34, "#00000000", "#57000000", 13, 0, 8, 8, 8, 8, 12, 0, 4, 8, 8, 8, c2335201GMh3, c2335201GMh4, 8, 5);
        C2335201GMh c2335201GMh5 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh6 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh7 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh7.LJFF(0);
        c2335201GMh7.LIZLLL(14);
        C2335201GMh c2335201GMh8 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh8.LJFF(0);
        c2335201GMh8.LIZLLL(16);
        C2335241GMl c2335241GMl2 = new C2335241GMl(c2335201GMh5, c2335201GMh6, 34, "#00000000", "#57000000", 13, 0, 8, 8, 8, 8, 12, 0, 4, 8, 8, 8, c2335201GMh7, c2335201GMh8, 8, 5);
        c2335241GMl2.LJIILLIIL(12);
        c2335241GMl2.LJIILJJIL(16);
        c2335241GMl2.LJIILL(16);
        c2335241GMl2.LJIILIIL(11);
        c2335241GMl2.LJIIJJI(16);
        c2335241GMl2.LJIIL(16);
        C2335201GMh c2335201GMhLIZIZ = c2335241GMl2.LIZIZ();
        if (c2335201GMhLIZIZ != null) {
            c2335201GMhLIZIZ.LJ(16);
        }
        C2335201GMh c2335201GMhLIZJ = c2335241GMl2.LIZJ();
        if (c2335201GMhLIZJ != null) {
            c2335201GMhLIZJ.LJ(16);
        }
        c2335241GMl2.LJIIJ(12);
        this(1, c2335241GMl, c2335241GMl2);
    }

    public C2335231GMk(Integer num, C2335241GMl c2335241GMl, C2335241GMl c2335241GMl2) {
        this.LIZ = num;
        this.LIZIZ = c2335241GMl;
        this.LIZJ = c2335241GMl2;
    }
}
