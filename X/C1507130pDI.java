package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0pDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507130pDI implements IParamModel {

    @SerializedName("openSwitch")
    public Boolean LIZ;

    @SerializedName("time")
    public Integer LIZIZ;

    @SerializedName("token")
    public String LIZJ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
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
