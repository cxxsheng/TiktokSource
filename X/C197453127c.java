package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.127c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197453127c implements IParamModel {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LIZ;

    @SerializedName("errorInfo")
    public C197476127z LIZIZ;

    public final C197476127z LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
