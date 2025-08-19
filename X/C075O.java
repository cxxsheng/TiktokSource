package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.075O, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075O implements IParamModel {

    @SerializedName(Constants.APP_ID)
    public String LIZ;

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
