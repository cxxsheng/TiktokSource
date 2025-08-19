package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0QH0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QH0 implements IParamModel {

    @SerializedName("nodePaths")
    public List<String> LIZ;

    @SerializedName("tags")
    public List<String> LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZLLL;

    @SerializedName("channel")
    public String LJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
