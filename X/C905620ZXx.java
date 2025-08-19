package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0ZXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905620ZXx {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_hardware_buffer_output")
    public final boolean LIZIZ;

    @SerializedName("smooth_render_solution")
    public final int LIZJ = 2;

    @SerializedName("create_scene")
    public final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("feed_preview");

    @SerializedName("force_reset_delay")
    public final long LJ = 1000;

    @SerializedName("fix_surface_render_callback")
    public final boolean LJFF = true;

    @SerializedName("render_count")
    public final int LJI = 1;

    @SerializedName("enable_exception_report")
    public final boolean LJII = true;

    @SerializedName("enable_notsupport_report")
    public final boolean LJIIIIZZ = true;

    @SerializedName("enable_avoid_stall")
    public final boolean LJIIIZ = true;

    @SerializedName("enable_check_codec_info")
    public final boolean LJIIJ = true;

    @SerializedName("only_support_sdr")
    public final boolean LJIIJJI = true;

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJJI;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LIZJ;
    }
}
