package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0i9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235510i9C {

    @SerializedName("performance_sample")
    public final int LIZ;

    @SerializedName("item_feature_sample")
    public final List<C471550IUk> LIZIZ;

    @SerializedName("trace_feature_sample")
    public final List<C471550IUk> LIZJ;

    @SerializedName("max_trace_length")
    public final int LIZLLL;

    @SerializedName("report_to_slardar")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235510i9C) {
            return CheckNpe.checkEqual(((C1235510i9C) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteSample:%s,%s,%s,%s,%s", LIZJ());
    }

    public final List<C471550IUk> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final List<C471550IUk> LJFF() {
        return this.LIZJ;
    }

    public C1235510i9C() {
        this(10000, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 10, false);
    }

    public C1235510i9C(int i, List<C471550IUk> list, List<C471550IUk> list2, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i2;
        this.LJ = z;
    }
}
