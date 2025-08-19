package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDZ {

    @SerializedName("logistics_card_specific")
    public final C1113200exv LIZ;

    @SerializedName("live_card_specific")
    public final C0NG3 LIZIZ;

    @SerializedName("common_shopping_card_specific")
    public final C1113210exw LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NDZ)) {
            return false;
        }
        C0NDZ c0ndz = (C0NDZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ndz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ndz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ndz.LIZJ);
    }

    public final int hashCode() {
        C1113200exv c1113200exv = this.LIZ;
        int iHashCode = (c1113200exv == null ? 0 : c1113200exv.hashCode()) * 31;
        C0NG3 c0ng3 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0ng3 == null ? 0 : c0ng3.hashCode())) * 31;
        C1113210exw c1113210exw = this.LIZJ;
        return iHashCode2 + (c1113210exw != null ? c1113210exw.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Specific(logisticsModule=");
        sb.append(this.LIZ);
        sb.append(", liveModule=");
        sb.append(this.LIZIZ);
        sb.append(", commonShoppingCard=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NDZ() {
        this(null, null, null);
    }

    public C0NDZ(C1113200exv c1113200exv, C0NG3 c0ng3, C1113210exw c1113210exw) {
        this.LIZ = c1113200exv;
        this.LIZIZ = c0ng3;
        this.LIZJ = c1113210exw;
    }
}
