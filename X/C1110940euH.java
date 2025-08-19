package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110940euH extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ = "";

    @SerializedName("right_button_text")
    public final String LIZLLL = "";

    @SerializedName("component_id")
    public final String LJ = "";

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabBubbleDesktopGuideData(title='");
        sb.append(this.LIZJ);
        sb.append("', rightButtonText='");
        sb.append(this.LIZLLL);
        sb.append("', componentId='");
        sb.append(this.LJ);
        sb.append("') ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
