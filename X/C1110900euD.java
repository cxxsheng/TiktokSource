package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110900euD extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL = "";

    @SerializedName("guide_pic")
    public final String LJ = "";

    @SerializedName("main_button_text")
    public final String LJFF = "";

    @SerializedName("coupon_value")
    public String LJI = "";

    @SerializedName("coupon_unit")
    public String LJII = "";

    @SerializedName("coupon_desc")
    public String LJIIIIZZ = "";

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponHalfScreenDesktopGuideData(title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", guidePic=");
        sb.append(this.LJ);
        sb.append(", MainButtonText=");
        sb.append(this.LJFF);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIJJI(String str) {
        this.LJII = str;
    }

    public final void LJIIL(String str) {
        this.LJI = str;
    }
}
