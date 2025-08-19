package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;

/* renamed from: X.0Dk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351900Dk9 {

    @SerializedName("read_cache_optimize")
    public final boolean LIZ;

    @SerializedName("use_fragment_open")
    public final List<String> LIZIZ;

    @SerializedName("opt_preload_layout")
    public final boolean LIZJ;

    @SerializedName("fresco_fade_animation")
    public final boolean LIZLLL;

    @SerializedName("preload_product_cover")
    public final boolean LJ;

    @SerializedName("status_bar_background")
    public final boolean LJFF;

    @SerializedName("slice_element_reuse")
    public final boolean LJI;

    @SerializedName("text_pool_size")
    public final int LJII;

    @SerializedName("image_pool_size")
    public final int LJIIIIZZ;

    @SerializedName("view_pool_size")
    public final int LJIIIZ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public C351900Dk9() {
        this(false, null, false, true, false, false, false, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT);
    }

    public C351900Dk9(boolean z, List<String> list, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
    }
}
