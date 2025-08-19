package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.13Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20035813Kv {

    @SerializedName("tab_id")
    public String LIZ = "";

    @SerializedName("player_progress")
    public int LIZIZ = 100;

    @SerializedName("trigger_count")
    public int LIZJ = 15;

    @SerializedName("stragety")
    public int LIZLLL = 1;

    @SerializedName("guide_type")
    public int LJ = 1;

    @SerializedName("guide_desc")
    public String LJFF = "更新看完了";

    @SerializedName("guide_title")
    public String LJI = "回推荐页";

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandBackHotItemConfig(tabId=");
        sb.append(this.LIZ);
        sb.append(", player_progress=");
        sb.append(this.LIZIZ);
        sb.append(", trigger_count=");
        sb.append(this.LIZJ);
        sb.append(", stragety=");
        sb.append(this.LIZLLL);
        sb.append(", guide_type=");
        sb.append(this.LJ);
        sb.append(", guide_desc=");
        sb.append(this.LJFF);
        sb.append(", guide_title=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }
}
