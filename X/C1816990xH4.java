package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0xH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816990xH4 {

    @SerializedName("sync_interval_before_accept_group_audio_v2")
    public final long LIZ = -1;

    @SerializedName("sync_interval_before_accept_group_video_v2")
    public final long LIZIZ = -1;

    @SerializedName("sync_interval_before_accept_single_audio")
    public long LIZJ = 2000;

    @SerializedName("sync_interval_before_accept_single_video")
    public long LIZLLL = -1;

    @SerializedName("sync_interval_group")
    public long LJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("sync_interval_feed_share")
    public long LJFF = 5000;

    @SerializedName("sync_interval_before_accept")
    public long LJI = 2000;

    @SerializedName("sync_before_caller_connect_by_local_push")
    public boolean LJII = true;

    @SerializedName("sync_use_new_interface")
    public boolean LJIIIIZZ = true;

    public final boolean LIZ() {
        return this.LJII;
    }

    public final long LIZIZ() {
        long j = this.LJFF;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public final long LIZJ() {
        long j = this.LIZ;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public final long LIZLLL() {
        long j = this.LJ;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public final long LJ() {
        long j = this.LIZIZ;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public final long LJFF() {
        long j = this.LIZJ;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public final long LJI() {
        long j = this.LIZLLL;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }
}
