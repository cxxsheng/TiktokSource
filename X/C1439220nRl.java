package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439220nRl implements IParamModel {

    @SerializedName("contentDesc")
    public String LIZ;

    @SerializedName("role")
    public String LIZIZ;

    @SerializedName("isButton")
    public Boolean LIZJ;

    @SerializedName("focusNow")
    public Boolean LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
