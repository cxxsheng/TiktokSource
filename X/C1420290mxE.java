package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420290mxE implements IParamModel {

    @SerializedName("page_source")
    public String LIZ;

    @SerializedName("page_type")
    public Integer LIZIZ;

    @SerializedName("params")
    public C1420300mxF LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final C1420300mxF LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
