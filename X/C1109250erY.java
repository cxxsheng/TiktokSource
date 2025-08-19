package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0erY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109250erY extends C1109290erc {

    @SerializedName("icon_pic")
    public final String LIZIZ = "";

    @SerializedName("title_text")
    public final String LIZJ = "";

    @SerializedName("desc_text")
    public final String LIZLLL = "";

    @SerializedName("button_text")
    public final String LJ = "";

    @SerializedName("button_schema")
    public final String LJFF = "";

    @SerializedName("duration")
    public final int LJI = 5;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LJII = MapsKt__MapsKt.emptyMap();

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("iconPic=");
        sb.append(this.LIZIZ);
        sb.append(", titleText=");
        sb.append(this.LIZJ);
        sb.append(", descText=");
        sb.append(this.LIZLLL);
        sb.append(", buttonText=");
        sb.append(this.LJ);
        sb.append(", buttonSchema=");
        sb.append(this.LJFF);
        sb.append(", duration=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }
}
