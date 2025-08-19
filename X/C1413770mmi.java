package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413770mmi implements IParamModel {

    @SerializedName("emojiId")
    public String LIZ;

    @SerializedName("extraParams")
    public JsonObject LIZIZ;

    @SerializedName("messageSource")
    public String LIZJ;

    @SerializedName("request_source")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
