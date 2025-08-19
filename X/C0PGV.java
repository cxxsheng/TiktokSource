package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PGV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGV implements IParamModel {

    @SerializedName("btmAB")
    public String LIZ;

    @SerializedName("sourceBtmToken")
    public String LIZIZ;

    @SerializedName("bcm")
    public JsonObject LIZJ;

    public final JsonObject LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
