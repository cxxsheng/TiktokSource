package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0MkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581310MkI {

    @SerializedName("tips")
    public final String LIZ;

    @SerializedName("icon")
    public final Integer LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZJ;

    @SerializedName("visible_uid")
    public final List<Long> LIZLLL;

    @SerializedName("invisible_uid")
    public final List<Long> LJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final List<Long> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<Long> LIZLLL() {
        return this.LIZLLL;
    }

    public C581310MkI() {
        this(null, null, null, null, null);
    }

    public C581310MkI(String str, Integer num, String str2, List<Long> list, List<Long> list2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = list2;
    }
}
