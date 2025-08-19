package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113170exs {

    @SerializedName("common_shopping_card_specific")
    public final C1113180ext LIZ;

    @SerializedName("live_card_specific")
    public final C0OBS LIZIZ;

    @SerializedName("logistics_card_specific")
    public final C1113190exu LIZJ;

    @SerializedName("static_card_specific")
    public final C084Y LIZLLL;

    @SerializedName("task_card_specific")
    public final C1113150exq LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113170exs)) {
            return false;
        }
        C1113170exs c1113170exs = (C1113170exs) obj;
        return Intrinsics.areEqual(this.LIZ, c1113170exs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113170exs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113170exs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113170exs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113170exs.LJ);
    }

    public final int hashCode() {
        C1113180ext c1113180ext = this.LIZ;
        int iHashCode = (c1113180ext == null ? 0 : c1113180ext.hashCode()) * 31;
        C0OBS c0obs = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0obs == null ? 0 : c0obs.hashCode())) * 31;
        C1113190exu c1113190exu = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1113190exu == null ? 0 : c1113190exu.hashCode())) * 31;
        C084Y c084y = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c084y == null ? 0 : c084y.hashCode())) * 31;
        C1113150exq c1113150exq = this.LJ;
        return iHashCode4 + (c1113150exq != null ? c1113150exq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Specific(commonShoppingCardSpecific=");
        sb.append(this.LIZ);
        sb.append(", liveCardSpecific=");
        sb.append(this.LIZIZ);
        sb.append(", logisticsCardSpecific=");
        sb.append(this.LIZJ);
        sb.append(", staticCardSpecific=");
        sb.append(this.LIZLLL);
        sb.append(", taskCardSpecific=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1113180ext LIZ() {
        return this.LIZ;
    }

    public final C0OBS LIZIZ() {
        return this.LIZIZ;
    }

    public final C1113190exu LIZJ() {
        return this.LIZJ;
    }

    public final C1113150exq LIZLLL() {
        return this.LJ;
    }

    public C1113170exs() {
        this(null, null, null, null, null);
    }

    public C1113170exs(C1113180ext c1113180ext, C0OBS c0obs, C1113190exu c1113190exu, C084Y c084y, C1113150exq c1113150exq) {
        this.LIZ = c1113180ext;
        this.LIZIZ = c0obs;
        this.LIZJ = c1113190exu;
        this.LIZLLL = c084y;
        this.LJ = c1113150exq;
    }
}
