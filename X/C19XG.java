package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.19XG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19XG implements IParamModel {

    @SerializedName("identifyId")
    public String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("value")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
