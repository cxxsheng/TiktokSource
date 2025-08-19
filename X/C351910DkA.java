package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0DkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351910DkA {

    @SerializedName("click_debounce_duration")
    public final int LIZ;

    @SerializedName("server_time_offset_duration")
    public final int LIZIZ;

    @SerializedName("text_pool_size")
    public final int LIZJ;

    @SerializedName("image_pool_size")
    public final int LIZLLL;

    @SerializedName("view_pool_size")
    public final int LJ;

    @SerializedName("enable_refactor_text")
    public final boolean LJFF;

    @SerializedName("enable_layout_twice_opt")
    public final boolean LJI;

    @SerializedName("enable_layout_dirty_opt")
    public final boolean LJII;

    @SerializedName("enable_layout_dirty_opt")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_layout_dirty_opt")
    public final boolean LJIIIZ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public C351910DkA() {
        this(1000, 5, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, true, true, true, true, true);
    }

    public C351910DkA(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = z5;
    }
}
