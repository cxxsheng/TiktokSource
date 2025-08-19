package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0BsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306100BsT implements IParamModel {

    @SerializedName("params")
    public C306110BsU LIZ;

    public final C306110BsU LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
