package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0rGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585970rGS implements IParamModel {

    @SerializedName("userId")
    public String LIZ;

    @SerializedName("nickName")
    public String LIZIZ;

    @SerializedName("msgId")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJ;

    @SerializedName("contentType")
    public String LJFF;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
