package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0PJY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJY implements IParamModel {

    @SerializedName("game_id")
    public String LIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
