package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409980mgb implements IParamModel {

    @SerializedName("non_vip_trial_switch_checked")
    public Boolean LIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
