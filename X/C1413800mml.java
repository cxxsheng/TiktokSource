package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413800mml implements IParamModel {

    @SerializedName("emojiId")
    public String LIZ;

    @SerializedName("fusionEmoji")
    public String LIZIZ;

    @SerializedName("messageSource")
    public String LIZJ;

    @SerializedName("extraParams")
    public JsonObject LIZLLL;

    @SerializedName("request_source")
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
