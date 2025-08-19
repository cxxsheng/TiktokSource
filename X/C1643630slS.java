package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0slS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643630slS {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fuzzy_match")
    public final Map<String, String> LIZIZ = new LinkedHashMap();

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZJ = "";

    @SerializedName("recommend_continue_time")
    public final long LIZLLL = 86400;

    @SerializedName("end_interval_time")
    public final long LJ = 5;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }
}
