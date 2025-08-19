package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.vo.WindowSubTagType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0O20, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O20 {

    @SerializedName("image")
    public ECUrlModel LIZJ;

    @SerializedName("special_image")
    public ECUrlModel LIZLLL;

    @SerializedName("margin_left")
    public double LJFF;

    @SerializedName("margin_right")
    public double LJI;

    @SerializedName("padding")
    public C0O29 LJII;

    @SerializedName("type")
    public int LIZ = WindowSubTagType.TEXT.getType();

    @SerializedName("text")
    public C0O27 LIZIZ = new C0O27();

    @SerializedName("divider_line")
    public C0O28 LJ = new C0O28();

    public final C0O28 LIZ() {
        return this.LJ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZJ;
    }

    public final double LIZJ() {
        return this.LJFF;
    }

    public final double LIZLLL() {
        return this.LJI;
    }

    public final C0O29 LJ() {
        return this.LJII;
    }

    public final ECUrlModel LJFF() {
        return this.LIZLLL;
    }

    public final C0O27 LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final void LJIIIIZZ() {
        this.LIZIZ.getClass();
    }
}
