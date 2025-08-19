package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.DspLargeFontUtils;
import kotlin.Lazy;

/* renamed from: X.1AlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192831AlC {

    @SerializedName("luna_button_text")
    public String LIZ = "下载汽水听完整歌单";

    @SerializedName("luna_button_text_installed")
    public String LIZIZ = "去汽水听完整歌单";

    @SerializedName("alert_title")
    public String LIZJ = "即将离开抖音";

    @SerializedName("alert_subtitle_installed")
    public String LIZLLL = "打开汽水音乐，畅听完整歌单";

    @SerializedName("alert_subtitle")
    public String LJ = "下载汽水音乐，畅听完整歌单";

    @SerializedName("collect_button_text_installed")
    public String LJFF = "去汽水收藏完整歌单";

    @SerializedName("collect_button_text")
    public String LJI = "下载汽水收藏完整歌单";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        Lazy lazy = DspLargeFontUtils.LIZ;
        if (DspLargeFontUtils.LIZIZ >= DspLargeFontUtils.LIZJ) {
            return "去汽水收藏歌单";
        }
        return this.LJFF;
    }
}
