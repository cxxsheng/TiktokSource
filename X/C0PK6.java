package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0PK6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PK6 implements IParamModel {

    @SerializedName("unifiedGameId")
    public String LIZ;

    @SerializedName("promoterId")
    public String LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZJ;

    @SerializedName("actionString")
    public String LIZLLL;

    @SerializedName("roomId")
    public String LJ;

    @SerializedName("isAds")
    public Integer LJFF;

    @SerializedName("requestId")
    public String LJI;

    @SerializedName("isPromotionGame")
    public Integer LJII;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LJIIIIZZ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final Integer LJII() {
        return this.LJII;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
