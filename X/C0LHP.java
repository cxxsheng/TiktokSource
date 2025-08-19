package X;

import android.os.Bundle;

/* renamed from: X.0LHP, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LHP extends C0LHW {
    public String LIZ;

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public final int getType() {
        return 6;
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public final void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putInt("_aweme_share_contact_params_error_code", this.errorCode);
        bundle.putString("_aweme_share_contact_params_error_msg", this.errorMsg);
        bundle.putInt("_aweme_share_contact_params_type", 6);
        bundle.putBundle("_aweme_share_contact_params_extra", this.extras);
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public final void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.errorCode = bundle.getInt("_aweme_share_contact_params_error_code");
        this.errorMsg = bundle.getString("_aweme_share_contact_params_error_msg");
        this.extras = bundle.getBundle("_aweme_share_contact_params_extra");
        this.LIZ = bundle.getString("_aweme_open_sdk_share_contact_state_key");
    }
}
