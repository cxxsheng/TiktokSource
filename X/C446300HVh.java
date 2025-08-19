package X;

import com.bytedance.common.push.BaseJson;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0HVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446300HVh extends BaseJson {

    @SerializedName("enable_push_launch_monitor")
    public boolean a;

    @SerializedName("enable_message_show_monitor")
    public boolean b;

    @SerializedName("enable_real_badge_set_monitor")
    public boolean d;

    @SerializedName("enable_dau_monitor")
    public boolean e;

    @SerializedName("enable_network_request_monitor")
    public boolean f;

    @SerializedName("enable_content_show_monitor")
    public boolean g;

    @SerializedName("enable_content_request_monitor")
    public boolean h;

    @SerializedName("enable_keep_alive_from_monitor")
    public boolean i;

    @SerializedName("enable_transmit_strategy_request_monitor")
    public boolean j;

    @SerializedName("enable_badge_apply_monitor")
    public boolean c = false;

    @SerializedName("depths_process_start_monitor_model")
    public C446320HVj k = new C446320HVj();
}
