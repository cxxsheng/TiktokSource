package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0etk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110610etk extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL = "";

    @SerializedName("guide_pic")
    public final String LJ = "";

    @SerializedName("left_button_text")
    public final String LJFF = "";

    @SerializedName("right_button_text")
    public String LJI = "";

    @SerializedName("right_button_icon")
    public String LJII = "";

    @SerializedName("right_button_badges")
    public String LJIIIIZZ = "";
    public transient View LJIIIZ;

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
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

    public final void LJII(String str) {
        this.LJIIIIZZ = null;
    }

    public final void LJIIIIZZ(String str) {
        this.LJII = null;
    }
}
