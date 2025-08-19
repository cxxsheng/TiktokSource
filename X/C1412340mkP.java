package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412340mkP implements IParamModel {

    @SerializedName("emojiId")
    public String LIZ;

    @SerializedName("ratioType")
    public Integer LIZIZ;

    @SerializedName("type")
    public Integer LIZJ;

    @SerializedName("messageSource")
    public String LIZLLL;

    @SerializedName("extraParams")
    public JsonObject LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
