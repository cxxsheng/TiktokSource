package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0QHQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QHQ implements IParamModel {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0QHS LIZIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final C0QHS LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
