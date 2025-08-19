package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVY {

    @SerializedName("nearby_avoid_grounon_snackbar")
    public int LIZ;

    @SerializedName("count_config_list")
    public final List<C781370UeC> LIZIZ;

    @SerializedName("duration_config_list")
    public final List<C781360UeB> LIZJ;

    @SerializedName("make_deal_events")
    public final List<String> LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVY) {
            return CheckNpe.checkEqual(((C0UVY) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyTabPinTopConfig$PinTopConfig:%s,%s,%s,%s", LJ());
    }

    public final List<C781370UeC> LIZ() {
        return this.LIZIZ;
    }

    public final List<C781360UeB> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C0UVY() {
        this(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new ArrayList());
    }

    public C0UVY(int i, List<C781370UeC> countConfigList, List<C781360UeB> durationConfigList, List<String> makeDealEvents) {
        Intrinsics.checkNotNullParameter(countConfigList, "countConfigList");
        Intrinsics.checkNotNullParameter(durationConfigList, "durationConfigList");
        Intrinsics.checkNotNullParameter(makeDealEvents, "makeDealEvents");
        this.LIZ = i;
        this.LIZIZ = countConfigList;
        this.LIZJ = durationConfigList;
        this.LIZLLL = makeDealEvents;
    }
}
