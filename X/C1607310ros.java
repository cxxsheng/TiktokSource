package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ros, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607310ros implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("eventParams")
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
