package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110910euE extends C1110520etb {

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
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveDialogDesktopGuideData(title=");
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
}
