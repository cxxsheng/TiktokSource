package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15L4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15L4 {

    @SerializedName("push_media_guide_switch")
    public boolean LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ;

    @SerializedName("dynamic_animator_config_str")
    public String LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "点击卡片，去打开通知提醒";

    @SerializedName("stay_duration")
    public long LIZLLL = 300;

    @SerializedName("min_interval")
    public long LJ = 86400;

    @SerializedName("show_count_limit")
    public int LJFF = 3;

    @SerializedName("max_interval")
    public long LJI = 1296000;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final long LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZIZ;
    }
}
