package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TG, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TG {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("first_group_size")
    public final int LIZIZ;

    @SerializedName("second_group_size")
    public final int LIZJ;

    @SerializedName("rank_params")
    public final List<String> LIZLLL;

    @SerializedName("action_mask")
    public final List<C03TH> LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TG) {
            return CheckNpe.checkEqual(((C03TG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceSecondaryMobProviderConfigData:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<C03TH> LIZIZ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C03TG() {
        this("", 10, 5, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C03TG(String name, List<C03TH> list, List<String> rankParams) {
        this(name, 10, 5, rankParams, list);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(rankParams, "rankParams");
    }

    public C03TG(String providerName, int i, int i2, List<String> rankParams, List<C03TH> list) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(rankParams, "rankParams");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = providerName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = rankParams;
        this.LJ = list;
    }
}
