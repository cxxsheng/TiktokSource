package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* renamed from: X.0mr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416440mr1 implements IParamModel {

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZ;

    @SerializedName("flow")
    public String LIZIZ;

    @SerializedName("ticket")
    public String LIZJ;

    @SerializedName("cert_app_id")
    public String LIZLLL;

    @SerializedName("identity_name")
    public String LJ;

    @SerializedName("identity_code")
    public String LJFF;

    @SerializedName("face_only")
    public Boolean LJI;

    @SerializedName("extra_params")
    public JSONObject LJII;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final JSONObject LIZIZ() {
        return this.LJII;
    }

    public final Boolean LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
