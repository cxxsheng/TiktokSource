package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0sGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624500sGb implements IParamModel {

    @SerializedName("entry")
    public String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer LIZIZ;

    @SerializedName("btm_token")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
