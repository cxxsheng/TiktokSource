package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0LTU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LTU {

    @SerializedName("enable")
    public final boolean LIZ = true;

    @SerializedName("min_video_length")
    public final long LIZIZ = 180000;

    @SerializedName("max_video_length")
    public final long LIZJ = 900000;

    @SerializedName("max_video_sync_length")
    public final long LIZLLL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("total_timeout")
    public final long LJ = 180000;

    @SerializedName("polling_interval")
    public final long LJFF = 2000;

    @SerializedName("group_size")
    public final int LJI = 50;

    @SerializedName("extract_frame_interval")
    public final int LJII = 1;

    @SerializedName("extract_frame_size_base")
    public final int LJIIIIZZ = 228;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }
}
