package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0gHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164020gHt {

    @SerializedName("new_photo_storage_time")
    public long LIZ;

    @SerializedName("image_toast_size")
    public int LIZJ;

    @SerializedName("image_toast_style")
    public int LJ;

    @SerializedName("image_toast_text")
    public String LIZIZ = "";

    @SerializedName("image_toast_display_time")
    public long LIZLLL = PageSessionHandleDelay.DEFAULT;

    public final void LJII() {
        this.LJ = 0;
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final void LJFF() {
        this.LIZLLL = PageSessionHandleDelay.DEFAULT;
    }

    public final void LJI() {
        this.LIZJ = 60;
    }

    public final void LJIIIIZZ() {
        this.LIZIZ = "你可能要搜的图片";
    }

    public final void LJIIIZ() {
        this.LIZ = 60000L;
    }
}
