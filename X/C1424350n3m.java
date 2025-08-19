package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0n3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424350n3m implements IParamModel {

    @SerializedName("operateType")
    public String LIZ;

    @SerializedName("params")
    public JsonObject LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
