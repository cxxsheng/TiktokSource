package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110880euB extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZLLL = "";

    @SerializedName("guide_pic")
    public String LJ = "";

    @SerializedName("left_button_text")
    public String LJFF = "";

    @SerializedName("right_button_text")
    public String LJI = "";

    @SerializedName("right_button_icon")
    public String LJII = "";

    @SerializedName("right_button_badges")
    public String LJIIIIZZ = "";

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfScreenDesktopGuideData(title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", guidePic=");
        sb.append(this.LJ);
        sb.append(", leftButtonText=");
        sb.append(this.LJFF);
        sb.append(", rightButtonText=");
        sb.append(this.LJI);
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
