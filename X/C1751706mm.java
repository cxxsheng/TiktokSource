package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.06mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1751706mm implements IParamModel {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZ;

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
