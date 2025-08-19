package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* renamed from: X.0DKA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKA {

    @SerializedName("link")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("icon")
    public final ECUrlModel LIZJ;

    @SerializedName("color")
    public final String LIZLLL;

    @SerializedName("text_size")
    public final Integer LJ;

    @SerializedName("icon_margin")
    public final HashMap<String, Integer> LJFF;

    @SerializedName("text_margin")
    public final HashMap<String, Integer> LJI;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        HashMap<String, Integer> map = this.LJFF;
        if (map != null) {
            return map.get("left");
        }
        return null;
    }

    public final Integer LJI() {
        HashMap<String, Integer> map = this.LJFF;
        if (map != null) {
            return map.get("right");
        }
        return null;
    }

    public final Integer LJII() {
        HashMap<String, Integer> map = this.LJI;
        if (map != null) {
            return map.get("left");
        }
        return null;
    }

    public final Integer LJIIIIZZ() {
        HashMap<String, Integer> map = this.LJI;
        if (map != null) {
            return map.get("right");
        }
        return null;
    }
}
