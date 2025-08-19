package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0BpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304060BpB implements IParamModel {

    @SerializedName("product")
    public String LIZ;

    @SerializedName("businessType")
    public String LIZIZ;

    @SerializedName("traceName")
    public String LIZJ;

    @SerializedName("step")
    public String LIZLLL;

    @SerializedName("errorCode")
    public Integer LJ;

    @SerializedName("errorMessage")
    public String LJFF;

    @SerializedName("index")
    public JsonObject LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LJII;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final JsonObject LIZLLL() {
        return this.LJII;
    }

    public final JsonObject LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
