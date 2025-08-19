package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.StrategyConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407390FrS {

    @SerializedName("list")
    public final List<StrategyConfig> LIZ;

    public final List<StrategyConfig> LIZ() {
        return this.LIZ;
    }

    public C407390FrS() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrategyListConfig:%s", this.LIZ);
    }

    public C407390FrS(List<StrategyConfig> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407390FrS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C407390FrS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
