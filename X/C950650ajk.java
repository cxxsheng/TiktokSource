package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ajk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950650ajk implements IParamModel {

    @SerializedName("appointment_status")
    public Boolean LIZ;

    @SerializedName("appointment_info")
    public JsonObject LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
