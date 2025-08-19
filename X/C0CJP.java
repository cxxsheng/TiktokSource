package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0CJP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJP {

    @SerializedName("send_backup_sei_interval_ms")
    public long LIZ = 1000;

    @SerializedName("server_mix_stream_is_supported")
    public boolean LIZIZ = true;

    @SerializedName("cdn_sei_invalid_interval_ms")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("receive_backup_sei_count_threshold")
    public long LIZLLL = 3;

    @SerializedName("backup_sei_behind_range_ms")
    public long LJ = 500;

    @SerializedName("backup_sei_guest_version_enable")
    public boolean LJFF = true;

    @SerializedName("enable_test_log_and_info")
    public boolean LJI;

    @SerializedName("force_dispatch_backup_sei")
    public boolean LJII;

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }
}
