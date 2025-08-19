package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110930euG extends C1110520etb {

    @SerializedName("guide_pic_res_id")
    public Integer LJFF;

    @SerializedName("bottom_height")
    public final String LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL = "";

    @SerializedName("guide_pic")
    public final String LJ = "";

    @SerializedName("right_button_text")
    public final String LJI = "";

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackbarDesktopGuideData(title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", guidePic=");
        sb.append(this.LJ);
        sb.append(", rightButtonText=");
        sb.append(this.LJI);
        sb.append(", bottomHeight=");
        sb.append(this.LJII);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ(Integer num) {
        this.LJFF = num;
    }
}
