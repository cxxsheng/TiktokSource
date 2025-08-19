package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0Dk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351890Dk8 {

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

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C351890Dk8() {
        this(1000, 5, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, true, true);
    }

    public C351890Dk8(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = z;
        this.LJI = z2;
    }
}
