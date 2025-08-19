package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mrj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416880mrj implements IParamModel {

    @SerializedName("back_url")
    public String LIZ;

    @SerializedName("conversation_id")
    public String LIZIZ;

    @SerializedName("enter_from")
    public String LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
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

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
