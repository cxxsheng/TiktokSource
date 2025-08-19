package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1813506wk {
    public static final /* synthetic */ int LJIIJ = 0;

    @SerializedName("follow_waiting_time")
    public long LIZ = 60000;

    @SerializedName("follow_max_times")
    public int LIZIZ = 5;

    @SerializedName("gift_guide_follow_show_delay")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("gift_guide_unfollow_show_delay")
    public long LIZLLL = 70000;

    @SerializedName("gift_guide_loop_time")
    public long LJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("gift_guide_max_times")
    public int LJFF = 10;

    @SerializedName("gift_webp_url")
    public String LJI;

    @SerializedName("ec_shop_cart_loop_time")
    public long LJII;

    @SerializedName("local_life_loop_time")
    public int LJIIIIZZ;

    @SerializedName("vr_loop_time")
    public int LJIIIZ;

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public C1813506wk() {
        boolean z = LiveFlavorUtils.isDouyin;
        this.LJI = "https://p3.douyinpic.com/aweme-client-static-resource/dy_gift_motion.webp~tplv-obj.image";
        this.LJII = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIIIZZ = 10000;
        this.LJIIIZ = 10000;
    }
}
