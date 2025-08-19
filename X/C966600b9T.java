package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966600b9T {

    @SerializedName("trip_lynx_preload")
    public final C966640b9X LIZ;

    @SerializedName("precache")
    public final C966630b9W LIZIZ;

    @SerializedName("preset_size_lynx_card_allow_list")
    public final List<String> LIZJ;

    @SerializedName("preset_size_lynx_card_black_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966600b9T)) {
            return false;
        }
        C966600b9T c966600b9T = (C966600b9T) obj;
        return Intrinsics.areEqual(this.LIZ, c966600b9T.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966600b9T.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966600b9T.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966600b9T.LIZLLL);
    }

    public final int hashCode() {
        C966640b9X c966640b9X = this.LIZ;
        int iHashCode = (c966640b9X == null ? 0 : c966640b9X.hashCode()) * 31;
        C966630b9W c966630b9W = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c966630b9W == null ? 0 : c966630b9W.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTripTradeSettingEntity(tripGoodsDetailPreloadStrategy=");
        sb.append(this.LIZ);
        sb.append(", precache=");
        sb.append(this.LIZIZ);
        sb.append(", presetSizeLynxCardAllowList=");
        sb.append(this.LIZJ);
        sb.append(", presetSizeLynxCardBlackList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C966630b9W LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final C966640b9X LIZLLL() {
        return this.LIZ;
    }

    public C966600b9T() {
        this(null, null, null, null);
    }

    public C966600b9T(C966640b9X c966640b9X, C966630b9W c966630b9W, List<String> list, List<String> list2) {
        this.LIZ = c966640b9X;
        this.LIZIZ = c966630b9W;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
