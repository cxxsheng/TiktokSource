package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0CHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315230CHe {

    @SerializedName("enable_wrds_method_sampling")
    public final boolean LIZ = true;

    @SerializedName("enable_wrds_method_sampling_key")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("RoomLinkMicSyncData");

    @SerializedName("wrds_method_sampling_interval_ms")
    public long LIZJ = 500;

    @SerializedName("enable_sei_handler_sampling")
    public final boolean LIZLLL = true;

    @SerializedName("sei_handler_sampling_interval_ms")
    public long LJ = 500;

    @SerializedName("enable_backup_sei_cdn_pts_invalid_opt")
    public boolean LJFF = true;

    @SerializedName("backup_sei_cdn_pts_internal_max_ms")
    public int LJI = 15000;

    @SerializedName("freq_func_opt")
    public final boolean LJII = true;

    @SerializedName("lynx_seat_get_last_version_func_opt")
    public final boolean LJIIIIZZ = true;

    @SerializedName("try_prefetch_gecko_res_opt")
    public final boolean LJIIIZ = true;

    public final int LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final long LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LJIIIZ;
    }

    public final long LJIIIIZZ() {
        return this.LIZJ;
    }
}
