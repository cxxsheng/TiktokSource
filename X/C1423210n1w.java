package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423210n1w implements IParamModel {

    @SerializedName("serviceType")
    public String LIZ;

    @SerializedName("serviceName")
    public String LIZIZ;

    @SerializedName("timeout")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
