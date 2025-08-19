package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211441Ba7 {

    @SerializedName("live_icon_style_one")
    public final C2211421Ba5 LIZ;

    @SerializedName("live_icon_style_two")
    public final C2211421Ba5 LIZIZ;

    @SerializedName("local_life_icon_style_one")
    public final C2211421Ba5 LIZJ;

    @SerializedName("local_life_icon_style_two")
    public final C2211421Ba5 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211441Ba7)) {
            return false;
        }
        C2211441Ba7 c2211441Ba7 = (C2211441Ba7) obj;
        return Intrinsics.areEqual(this.LIZ, c2211441Ba7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211441Ba7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2211441Ba7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2211441Ba7.LIZLLL);
    }

    public final int hashCode() {
        C2211421Ba5 c2211421Ba5 = this.LIZ;
        int iHashCode = (c2211421Ba5 == null ? 0 : c2211421Ba5.hashCode()) * 31;
        C2211421Ba5 c2211421Ba52 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2211421Ba52 == null ? 0 : c2211421Ba52.hashCode())) * 31;
        C2211421Ba5 c2211421Ba53 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2211421Ba53 == null ? 0 : c2211421Ba53.hashCode())) * 31;
        C2211421Ba5 c2211421Ba54 = this.LIZLLL;
        return iHashCode3 + (c2211421Ba54 != null ? c2211421Ba54.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponIconStyle(liveIconStyleOne=");
        sb.append(this.LIZ);
        sb.append(", liveIconStyleTwo=");
        sb.append(this.LIZIZ);
        sb.append(", localLifeIconStyleOne=");
        sb.append(this.LIZJ);
        sb.append(", localLifeIconStyleTwo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2211421Ba5 LIZ() {
        return this.LIZ;
    }

    public C2211441Ba7() {
        this(null, null, null, null);
    }

    public C2211441Ba7(C2211421Ba5 c2211421Ba5, C2211421Ba5 c2211421Ba52, C2211421Ba5 c2211421Ba53, C2211421Ba5 c2211421Ba54) {
        this.LIZ = c2211421Ba5;
        this.LIZIZ = c2211421Ba52;
        this.LIZJ = c2211421Ba53;
        this.LIZLLL = c2211421Ba54;
    }
}
