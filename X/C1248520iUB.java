package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iUB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248520iUB {

    @SerializedName("monitor_rate")
    public final double LIZ;

    @SerializedName("applog_rate")
    public final double LIZIZ;

    @SerializedName("npth_rate")
    public final double LIZJ;

    @SerializedName("used_control")
    public final String LIZLLL;

    @SerializedName("interest_binders")
    public final List<C20965083c> LJ;

    @SerializedName("skip_actions")
    public final List<String> LJFF;

    @SerializedName("skip_providers")
    public final List<String> LJI;

    public final Object[] LJ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248520iUB) {
            return CheckNpe.checkEqual(((C1248520iUB) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final List<C20965083c> LIZIZ() {
        return this.LJ;
    }

    public final double LIZJ() {
        return this.LIZ;
    }

    public final double LIZLLL() {
        return this.LIZJ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public final List<String> LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C1248520iUB() {
        this(0.0d, 0.0d, 0.0d, "legacy", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1248520iUB(double d, double d2, double d3, String str, List<C20965083c> list, List<String> list2, List<String> list3) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = str;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = list3;
    }
}
