package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0slv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643920slv {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("gift_guide_follow_show_delay")
    public long LIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("gift_guide_unfollow_show_delay")
    public long LIZIZ = 70000;

    @SerializedName("gift_guide_loop_time")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("gift_guide_max_times")
    public int LIZLLL = 10;

    @SerializedName("gift_webp_url")
    public String LJ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1643920slv() {
        C1641000shD.LIZ();
        this.LJ = "https://p3.douyinpic.com/aweme-client-static-resource/dy_gift_motion.webp~tplv-obj.image";
    }
}
