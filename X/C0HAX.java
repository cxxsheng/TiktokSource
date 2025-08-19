package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0HAX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAX {

    @SerializedName("enable_token_retry")
    public boolean LIZ = true;

    @SerializedName("token_register_timeout_in_second")
    public long LIZIZ = 60;

    @SerializedName("need_retry_channel")
    public List<Integer> LIZJ = Arrays.asList(1, 7, 10, 11, 22);

    @SerializedName("retry_after_network_changed")
    public boolean LIZLLL = true;

    @SerializedName("max_loop_retry_times")
    public int LJ = -1;

    @SerializedName("loop_retry_interval_in_second")
    public long LJFF = 60;

    @SerializedName("retry_after_enter_background")
    public boolean LJI = true;

    @SerializedName("trigger_retry_event_list")
    public List<String> LJII = new ArrayList();
}
