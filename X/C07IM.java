package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07IM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IM implements IParamModel {

    @SerializedName("permission_id")
    public String LIZ;

    @SerializedName("permission_switch")
    public Integer LIZIZ;

    @SerializedName("remove_admin_id")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
