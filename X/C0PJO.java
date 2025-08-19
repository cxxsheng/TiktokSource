package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PJO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJO implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("gameId")
    public String LIZIZ;

    @SerializedName("enterFrom")
    public Integer LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer LIZLLL;

    @SerializedName("contentId")
    public String LJ;

    @SerializedName("isAnchor")
    public Integer LJFF;

    @SerializedName("promoterId")
    public String LJI;

    public final String LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
