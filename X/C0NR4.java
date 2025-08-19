package X;

import com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR4 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    @SerializedName("font_size")
    public final Long LIZJ;

    @SerializedName("font_width")
    public final Long LIZLLL;

    @SerializedName("bg_color")
    public final String LJ;

    @SerializedName("freq_ctrl")
    public final ShopRemoteStruct LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NR4)) {
            return false;
        }
        C0NR4 c0nr4 = (C0NR4) obj;
        return Intrinsics.areEqual(this.LIZ, c0nr4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nr4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nr4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nr4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nr4.LJ) && Intrinsics.areEqual(this.LJFF, c0nr4.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ShopRemoteStruct shopRemoteStruct = this.LJFF;
        return iHashCode5 + (shopRemoteStruct != null ? shopRemoteStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleConfig(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", fontWidth=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundColor=");
        sb.append(this.LJ);
        sb.append(", freqCtrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final ShopRemoteStruct LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C0NR4() {
        this(null, null, null, null, null, null);
    }

    public C0NR4(String str, String str2, Long l, Long l2, String str3, ShopRemoteStruct shopRemoteStruct) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = str3;
        this.LJFF = shopRemoteStruct;
    }
}
