package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WY5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY5 {

    @SerializedName("charge_info")
    public final MixChargeStruct LIZ;

    @SerializedName("charge_strategy")
    public final ChargeStrategyStruct LIZIZ;

    @SerializedName("is_exclusive")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WY5)) {
            return false;
        }
        C0WY5 c0wy5 = (C0WY5) obj;
        return Intrinsics.areEqual(this.LIZ, c0wy5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wy5.LIZIZ) && this.LIZJ == c0wy5.LIZJ;
    }

    public final int hashCode() {
        MixChargeStruct mixChargeStruct = this.LIZ;
        int iHashCode = (mixChargeStruct == null ? 0 : mixChargeStruct.hashCode()) * 31;
        ChargeStrategyStruct chargeStrategyStruct = this.LIZIZ;
        return ((iHashCode + (chargeStrategyStruct != null ? chargeStrategyStruct.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopLeftLabel(chargeInfo=");
        sb.append(this.LIZ);
        sb.append(", chargeStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", isExclusive=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MixChargeStruct LIZ() {
        return this.LIZ;
    }

    public final ChargeStrategyStruct LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C0WY5() {
        this(null, null, false);
    }

    public C0WY5(MixChargeStruct mixChargeStruct, ChargeStrategyStruct chargeStrategyStruct, boolean z) {
        this.LIZ = mixChargeStruct;
        this.LIZIZ = chargeStrategyStruct;
        this.LIZJ = z;
    }
}
