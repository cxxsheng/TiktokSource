package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZX {

    @SerializedName("nearby_feed_bubble")
    public final C02ZY LIZ;

    @SerializedName("nearby_2tab_status_bar_background")
    public final C02ZW LIZIZ;

    @SerializedName("nearby_2tab_top_background")
    public final C02ZW LIZJ;

    @SerializedName("nearby_main_top_background")
    public final C02ZW LIZLLL;

    @SerializedName("nearby_main_roam_background")
    public final C02ZW LJ;

    @SerializedName("nearby_feed_top_tab")
    public final C02ZZ LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ZX)) {
            return false;
        }
        C02ZX c02zx = (C02ZX) obj;
        return Intrinsics.areEqual(this.LIZ, c02zx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02zx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02zx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02zx.LIZLLL) && Intrinsics.areEqual(this.LJ, c02zx.LJ) && Intrinsics.areEqual(this.LJFF, c02zx.LJFF);
    }

    public final int hashCode() {
        C02ZY c02zy = this.LIZ;
        int iHashCode = (c02zy == null ? 0 : c02zy.hashCode()) * 31;
        C02ZW c02zw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c02zw == null ? 0 : c02zw.hashCode())) * 31;
        C02ZW c02zw2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c02zw2 == null ? 0 : c02zw2.hashCode())) * 31;
        C02ZW c02zw3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c02zw3 == null ? 0 : c02zw3.hashCode())) * 31;
        C02ZW c02zw4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c02zw4 == null ? 0 : c02zw4.hashCode())) * 31;
        C02ZZ c02zz = this.LJFF;
        return iHashCode5 + (c02zz != null ? c02zz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceGroup(nearbyFeedBubbleRes=");
        sb.append(this.LIZ);
        sb.append(", nearby2TabStatusBarBg=");
        sb.append(this.LIZIZ);
        sb.append(", nearby2tabTopBg=");
        sb.append(this.LIZJ);
        sb.append(", nearbyMainTopBg=");
        sb.append(this.LIZLLL);
        sb.append(", nearbyMainRoamBg=");
        sb.append(this.LJ);
        sb.append(", nearbyTabResource=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02ZX() {
        this(null, null, null, null, null, null);
    }

    public C02ZX(C02ZY c02zy, C02ZW c02zw, C02ZW c02zw2, C02ZW c02zw3, C02ZW c02zw4, C02ZZ c02zz) {
        this.LIZ = c02zy;
        this.LIZIZ = c02zw;
        this.LIZJ = c02zw2;
        this.LIZLLL = c02zw3;
        this.LJ = c02zw4;
        this.LJFF = c02zz;
    }
}
