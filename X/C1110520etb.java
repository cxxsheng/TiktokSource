package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0etb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1110520etb {

    @SerializedName("guide_style_type")
    public String LIZ = "unknown";

    @SerializedName("data")
    public String LIZIZ = "{}";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopGuideConfig(guideStyleType=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }
}
