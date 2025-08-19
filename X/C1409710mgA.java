package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409710mgA implements IParamModel {

    @SerializedName("show_outsite_push_auth_panel")
    public Boolean LIZ;

    @SerializedName("enter_from")
    public String LIZIZ;

    @SerializedName("ticket_generate")
    public String LIZJ;

    @SerializedName("extra_params")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
