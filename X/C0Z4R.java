package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* renamed from: X.0Z4R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4R {

    @SerializedName("business")
    public String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZIZ;

    @SerializedName("status_code")
    public int LIZJ;

    @SerializedName("error_code")
    public int LIZLLL;

    @SerializedName("error_desc")
    public String LJ;

    @SerializedName("render_type")
    public String LJFF;

    @SerializedName("card_type")
    public String LJI;

    @SerializedName("view_type")
    public String LJII;

    @SerializedName("is_first_screen")
    public int LJIIIIZZ;

    @SerializedName("position")
    public int LJIIIZ;
    public final transient JSONObject LJIIJ = new JSONObject();

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZ = str;
    }

    public final void LJIIIZ(String str) {
        this.LJI = str;
    }

    public final void LJIIJ(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJIIJJI(int i) {
        this.LJIIIZ = i;
    }

    public final void LJIIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILIIL(String str) {
        this.LIZIZ = str;
    }

    public final void LJIILL(String str) {
        this.LJII = str;
    }

    public final void LJIILJJIL(int i, int i2, String str) {
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
    }
}
