package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07IN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IN implements IParamModel {

    @SerializedName("show")
    public Boolean LIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
