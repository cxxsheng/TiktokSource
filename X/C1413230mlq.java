package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413230mlq implements IParamModel {

    @SerializedName("identifier")
    public String LIZ;

    @SerializedName("info")
    public JsonObject LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
