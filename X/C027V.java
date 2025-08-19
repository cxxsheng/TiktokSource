package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.027V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C027V {

    @SerializedName("api_ids")
    public final List<Integer> LIZ;

    @SerializedName("exclude_api_ids")
    public final List<Integer> LIZIZ;

    @SerializedName("data_types")
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C027V) {
            return CheckNpe.checkEqual(((C027V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuardRange:%s,%s,%s", LIZ());
    }

    public C027V() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final boolean LIZIZ(int i, Set<String> set) {
        if (this.LIZIZ.contains(Integer.valueOf(i))) {
            return false;
        }
        if (!this.LIZ.contains(Integer.valueOf(i)) && !(!CollectionsKt___CollectionsKt.intersect(this.LIZJ, set).isEmpty())) {
            return false;
        }
        return true;
    }

    public C027V(List<Integer> list, List<Integer> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
