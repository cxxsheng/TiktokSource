package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PGQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGQ implements IParamModel {

    @SerializedName("btm")
    public String LIZ;

    @SerializedName("bcm")
    public JsonObject LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
