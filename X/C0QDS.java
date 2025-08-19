package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0QDS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDS {

    @SerializedName("ui_layout")
    public final int LIZ;

    @SerializedName("sei_version")
    public final int LIZIZ;

    @SerializedName("orientation")
    public final int LIZJ;

    @SerializedName("device_platform")
    public final String LIZLLL = "";

    @SerializedName("file_name")
    public final String LJ = "";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkWindowLayoutConfigParams{uiLayout=");
        sb.append(this.LIZ);
        sb.append(", seiVersion=");
        sb.append(this.LIZIZ);
        sb.append(", orientation=");
        sb.append(this.LIZJ);
        sb.append(", fileName=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
