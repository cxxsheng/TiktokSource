package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Dvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359060Dvh implements C0E3X<C359060Dvh> {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("success")
    public final List<C363060E5d> LIZ;

    @SerializedName("failed")
    public final List<C363060E5d> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C359060Dvh) {
            return CheckNpe.checkEqual(((C359060Dvh) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Next:%s,%s", LIZIZ());
    }

    public final List<C363060E5d> LIZ() {
        return this.LIZIZ;
    }

    public final List<C363060E5d> LJ() {
        return this.LIZ;
    }

    public C359060Dvh() {
        this(null, null);
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        ArrayList arrayList;
        Map<String, Object> mapLIZLLL;
        Map<String, Object> mapLIZLLL2;
        Pair[] pairArr = new Pair[2];
        List<C363060E5d> list = this.LIZ;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C363060E5d c363060E5d : list) {
                if (c363060E5d != null) {
                    mapLIZLLL2 = c363060E5d.LIZLLL();
                } else {
                    mapLIZLLL2 = null;
                }
                arrayList.add(mapLIZLLL2);
            }
        } else {
            arrayList = null;
        }
        pairArr[0] = TuplesKt.to("success", arrayList);
        List<C363060E5d> list2 = this.LIZIZ;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C363060E5d c363060E5d2 : list2) {
                if (c363060E5d2 != null) {
                    mapLIZLLL = c363060E5d2.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                arrayList3.add(mapLIZLLL);
            }
            arrayList2 = arrayList3;
        }
        pairArr[1] = TuplesKt.to("failed", arrayList2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.C0E3X
    public final C359060Dvh LIZJ(int i) {
        return new C359060Dvh(this.LIZ, this.LIZIZ);
    }

    public C359060Dvh(List<C363060E5d> list, List<C363060E5d> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
