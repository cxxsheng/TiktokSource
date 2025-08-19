package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PFN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFN implements IParamModel {

    @SerializedName("gameId")
    public String LIZ;

    @SerializedName("gameName")
    public String LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer LIZJ;

    @SerializedName("promoterId")
    public String LIZLLL;

    @SerializedName("contentId")
    public Integer LJ;

    @SerializedName("contentIdStr")
    public String LJFF;

    @SerializedName("reserve_type")
    public Integer LJI;

    @SerializedName("reserve_version_num")
    public String LJII;

    @SerializedName("game_package_names")
    public List<String> LJIIIIZZ;

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
