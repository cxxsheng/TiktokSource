package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0HbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448370HbM {

    @SerializedName("opt_push_click_session_id")
    public boolean LIZ;

    @SerializedName("min_delay_time_in_mill")
    public long LIZIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("max_delay_time_in_mill")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
}
