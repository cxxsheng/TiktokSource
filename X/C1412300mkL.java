package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412300mkL implements IParamModel {

    @SerializedName("eventName")
    public String LIZ;

    @SerializedName("withCommonParams")
    public Boolean LIZIZ;

    @SerializedName("logParams")
    public JsonObject LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
