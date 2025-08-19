package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06xT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1818006xT implements IParamModel {

    @SerializedName("tabId")
    public Integer LIZ;

    @SerializedName("openUrl")
    public String LIZIZ;

    @SerializedName("openPanelHeightPercent")
    public Integer LIZJ;

    @SerializedName("adhereToStream")
    public Boolean LIZLLL;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
