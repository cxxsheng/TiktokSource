package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413830mmo implements IParamModel {

    @SerializedName("emojiTab")
    public String LIZ;

    @SerializedName("messageSource")
    public String LIZIZ;

    @SerializedName("request_source")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
