package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.06AJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AJ {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("enable_landscape_draw_contour")
    public boolean LIZIZ = true;

    @SerializedName("landscape_contour_can_draw_edge")
    public boolean LIZJ = true;

    @SerializedName("landscape_enable_danmaku_edge")
    public boolean LIZLLL = true;

    @SerializedName("mock_wrds")
    public boolean LJ;

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }
}
