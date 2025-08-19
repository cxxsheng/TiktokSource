package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423510n2Q implements IParamModel {

    @SerializedName("panel")
    public String LIZ;

    @SerializedName("effectId")
    public String LIZIZ;

    public final String LIZ() {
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
