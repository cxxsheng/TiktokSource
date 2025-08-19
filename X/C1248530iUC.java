package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248530iUC {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("monitor_normal")
    public double LIZIZ;

    @SerializedName("monitor_error")
    public double LIZJ;

    @SerializedName("data_types")
    public final List<String> LIZLLL;

    @SerializedName("api_ids")
    public final List<Integer> LJ;

    @SerializedName("skip_sys_calls")
    public final List<String> LJFF;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248530iUC) {
            return CheckNpe.checkEqual(((C1248530iUC) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderMethodConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final List<Integer> LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final double LIZJ() {
        return this.LIZJ;
    }

    public final double LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LJFF;
    }

    public C1248530iUC() {
        this("", -1.0d, -1.0d, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1248530iUC(String str, double d, double d2, List<String> list, List<Integer> list2, List<String> list3) {
        this.LIZ = str;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
    }
}
