package X;

import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21102017bD {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_show_times")
    public int LIZIZ = 6;

    @SerializedName("notice_text")
    public String LIZJ;

    @SerializedName("alert_title_text")
    public String LIZLLL;

    @SerializedName("alert_des_text")
    public String LJ;

    @SerializedName("alert_max_times")
    public int LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C21102017bD() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("抖币即日起更名为\"");
        sb.append(LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
        sb.append('\"');
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = "1月7日起\"抖币\"更名为\"钻石\"";
        this.LJ = "感谢您一直以来对抖音直播的关心与支持，1月7日起将原\"抖币\"正式更名为\"抖音钻石\"，相关功能与权益和抖币完全一致";
        this.LJFF = 3;
    }
}
