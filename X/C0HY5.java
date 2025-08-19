package X;

import com.bytedance.common.push.BaseJson;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0HY5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HY5 extends BaseJson {

    @SerializedName("enable_monitor_start_activity_return_value")
    public boolean a;

    @SerializedName("enable_monitor_activity_device_status")
    public boolean b;

    @SerializedName("enable_monitor_activity_start_result")
    public boolean c;

    @SerializedName("user_operate_time_cost")
    public long d = 1500;

    @SerializedName("time_lock_return_value")
    public int e = 100;

    @SerializedName("next_on_resume_time_cost")
    public int f = 1000;

    @SerializedName("black_list_package")
    public List<String> g;

    @SerializedName("black_list_activity")
    public List<String> h;

    @SerializedName("enable_detect_top_app")
    public boolean i;
}
