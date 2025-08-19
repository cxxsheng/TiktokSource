package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.127R, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127R implements IParamModel {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LIZ;

    @SerializedName("errorInfo")
    public C0UM2 LIZIZ;

    @SerializedName("extraInfo")
    public C0UM3 LIZJ;

    public final C0UM3 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
