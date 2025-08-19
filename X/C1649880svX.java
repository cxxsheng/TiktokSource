package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0svX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649880svX implements IParamModel {

    @SerializedName("boxId")
    public Long LIZ;

    @SerializedName("boxStatus")
    public Integer LIZIZ;

    @SerializedName("extraInfo")
    public JsonObject LIZJ;

    @SerializedName("type")
    public String LIZLLL;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
