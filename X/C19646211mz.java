package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19646211mz implements IParamModel {

    @SerializedName("gameId")
    public String LIZ;

    @SerializedName("gameName")
    public String LIZIZ;

    @SerializedName("promoterId")
    public String LIZJ;

    @SerializedName("roomId")
    public String LIZLLL;

    @SerializedName("videoId")
    public String LJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJFF;

    @SerializedName("promoteInstanceId")
    public String LJI;

    @SerializedName("reportParams")
    public String LJII;

    @SerializedName("componentTypeString")
    public String LJIIIIZZ;

    @SerializedName("componentAction")
    public Integer LJIIIZ;

    public final Integer LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
