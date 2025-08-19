package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* renamed from: X.0DKB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKB {

    @SerializedName("icon")
    public final ECUrlModel LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("color")
    public final String LIZJ;

    @SerializedName("text_size")
    public final Integer LIZLLL;

    @SerializedName("margin")
    public final HashMap<String, Integer> LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        HashMap<String, Integer> map = this.LJ;
        if (map != null) {
            return map.get("left");
        }
        return null;
    }

    public final Integer LJFF() {
        HashMap<String, Integer> map = this.LJ;
        if (map != null) {
            return map.get("right");
        }
        return null;
    }
}
