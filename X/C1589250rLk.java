package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0rLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589250rLk {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("can_pin")
    public boolean LIZJ;

    @SerializedName("pin_show_style")
    public int LIZLLL;

    @SerializedName("pin_dismiss_type")
    public int LJFF;

    @SerializedName("show_enable")
    public boolean LIZ = true;

    @SerializedName("need_show_duration")
    public long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("pin_show_duration")
    public long LJ = PageSessionHandleDelay.DEFAULT;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }
}
