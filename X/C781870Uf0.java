package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781870Uf0 {

    @SerializedName("strategy")
    public final List<C1619770s8y> LIZ;

    public final List<C1619770s8y> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicStrategyCacheManager$StrategyData:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C781870Uf0(List<? extends C1619770s8y> strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781870Uf0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C781870Uf0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
