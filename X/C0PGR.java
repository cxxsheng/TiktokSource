package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PGR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGR implements IParamModel {

    @SerializedName("bcm")
    public JsonObject LIZ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
