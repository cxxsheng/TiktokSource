package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110890euC extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL = "";

    @SerializedName("guide_pic")
    public final String LJ = "";

    @SerializedName("left_button_text")
    public final String LJFF = "";

    @SerializedName("right_button_text")
    public final String LJI = "";

    @SerializedName("coupon_value")
    public String LJII = "";

    @SerializedName("coupon_unit")
    public String LJIIIIZZ = "";

    @SerializedName("coupon_desc")
    public String LJIIIZ = "";

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJII;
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
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponRetainPopupGuideData(title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", leftButtonText=");
        sb.append(this.LJFF);
        sb.append(", rightButtonText=");
        sb.append(this.LJI);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJJI(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIILIIL(String str) {
        this.LJII = str;
    }
}
