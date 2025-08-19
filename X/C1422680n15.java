package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422680n15 implements IParamModel {

    @SerializedName("message")
    public String LIZ;

    @SerializedName("customIcon")
    public String LIZIZ;

    @SerializedName("icon")
    public String LIZJ;

    @SerializedName("duration")
    public Integer LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
