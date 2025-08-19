package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211451Ba8 {

    @SerializedName("live_icon_style_one")
    public final C2211431Ba6 LIZ;

    @SerializedName("live_icon_style_two")
    public final C2211431Ba6 LIZIZ;

    @SerializedName("local_life_icon_style_one")
    public final C2211431Ba6 LIZJ;

    @SerializedName("local_life_icon_style_two")
    public final C2211431Ba6 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211451Ba8)) {
            return false;
        }
        C2211451Ba8 c2211451Ba8 = (C2211451Ba8) obj;
        return Intrinsics.areEqual(this.LIZ, c2211451Ba8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211451Ba8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2211451Ba8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2211451Ba8.LIZLLL);
    }

    public final int hashCode() {
        C2211431Ba6 c2211431Ba6 = this.LIZ;
        int iHashCode = (c2211431Ba6 == null ? 0 : c2211431Ba6.hashCode()) * 31;
        C2211431Ba6 c2211431Ba62 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2211431Ba62 == null ? 0 : c2211431Ba62.hashCode())) * 31;
        C2211431Ba6 c2211431Ba63 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2211431Ba63 == null ? 0 : c2211431Ba63.hashCode())) * 31;
        C2211431Ba6 c2211431Ba64 = this.LIZLLL;
        return iHashCode3 + (c2211431Ba64 != null ? c2211431Ba64.hashCode() : 0);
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

    public final C2211431Ba6 LIZ() {
        return this.LIZ;
    }

    public C2211451Ba8() {
        this(null, null, null, null);
    }

    public C2211451Ba8(C2211431Ba6 c2211431Ba6, C2211431Ba6 c2211431Ba62, C2211431Ba6 c2211431Ba63, C2211431Ba6 c2211431Ba64) {
        this.LIZ = c2211431Ba6;
        this.LIZIZ = c2211431Ba62;
        this.LIZJ = c2211431Ba63;
        this.LIZLLL = c2211431Ba64;
    }
}
