package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247820iT3 {

    @SerializedName("api_ids")
    public final List<Integer> LIZ;

    @SerializedName("resource_ids")
    public final List<String> LIZIZ;

    @SerializedName("frequency_config")
    public final C1246810iRQ LIZJ;

    @SerializedName("return_config")
    public final C1246460iQr LIZLLL;

    @SerializedName("monitor_configs")
    public final List<C1247140iRx> LJ;

    @SerializedName("block_configs")
    public final List<C1247140iRx> LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247820iT3) {
            return CheckNpe.checkEqual(((C1247820iT3) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiInfo:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public final List<C1247140iRx> LIZIZ() {
        return this.LJFF;
    }

    public final List<C1247140iRx> LIZJ() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public final C1246460iQr LJFF() {
        return this.LIZLLL;
    }

    public C1247820iT3() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1247820iT3(List<Integer> list, List<String> list2, C1246810iRQ c1246810iRQ, C1246460iQr c1246460iQr, List<C1247140iRx> list3, List<C1247140iRx> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c1246810iRQ;
        this.LIZLLL = c1246460iQr;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
