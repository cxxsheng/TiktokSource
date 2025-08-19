package X;

import android.os.Bundle;
import com.bytedance.sdk.account.common.model.BaseResp;

/* renamed from: X.0LHW, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0LHW extends BaseResp {
    public Bundle callbackExtras = new Bundle();
    public C0LI7 openExtraData = null;

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.callbackExtras);
        C0LI7 c0li7 = this.openExtraData;
        if (c0li7 != null) {
            bundle.putString("__aweme_open_sdk_params_open_extra_data", c0li7.LJII());
        }
    }

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        Bundle bundle2 = bundle.getBundle("__aweme_open_sdk_params_callback_extra");
        this.callbackExtras = bundle2;
        if (bundle2 == null) {
            this.callbackExtras = new Bundle();
        }
        C0LI7 c0li7LIZLLL = C0LI7.LIZLLL(bundle.getString("__aweme_open_sdk_params_open_extra_data"));
        if (c0li7LIZLLL != null) {
            this.openExtraData = c0li7LIZLLL;
        }
    }
}
