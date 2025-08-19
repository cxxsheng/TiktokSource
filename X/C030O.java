package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030O {

    @SerializedName("feature_name")
    public final String LIZ;

    @SerializedName("is_strict_session_mode")
    public final int LIZIZ;

    @SerializedName("feed_index_init_pull_type_list")
    public final List<Integer> LIZJ;

    @SerializedName("feed_index_increase_pull_type_list")
    public final List<Integer> LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030O) {
            return CheckNpe.checkEqual(((C030O) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedIndexFeatureConfigBean:%s,%s,%s,%s", LIZLLL());
    }

    public final List<Integer> LIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C030O() {
        this("", 0, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 4, 17}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5, 6, 7}));
    }

    public C030O(String name, int i, List<Integer> indexInitPullTypeList, List<Integer> indexIncreasePullTypeList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(indexInitPullTypeList, "indexInitPullTypeList");
        Intrinsics.checkNotNullParameter(indexIncreasePullTypeList, "indexIncreasePullTypeList");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = indexInitPullTypeList;
        this.LIZLLL = indexIncreasePullTypeList;
    }
}
