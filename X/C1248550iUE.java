package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iUE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248550iUE {

    @SerializedName("interface")
    public final String LIZ;

    @SerializedName("monitor_normal")
    public final double LIZIZ;

    @SerializedName("monitor_error")
    public final double LIZJ;

    @SerializedName("data_types")
    public final List<String> LIZLLL;

    @SerializedName("methods")
    public final List<C1248530iUC> LJ;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248550iUE) {
            return CheckNpe.checkEqual(((C1248550iUE) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterestBinderConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C1248530iUC> LIZJ() {
        return this.LJ;
    }

    public final double LIZLLL() {
        return this.LIZJ;
    }

    public final double LJ() {
        return this.LIZIZ;
    }

    public C1248550iUE() {
        this("", 0.0d, 0.0d, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1248550iUE(String str, double d, double d2, List<String> list, List<C1248530iUC> list2) {
        this.LIZ = str;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = list;
        this.LJ = list2;
    }
}
