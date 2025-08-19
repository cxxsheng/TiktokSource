package X;

import android.os.Bundle;
import com.bytedance.sdk.account.common.model.BaseReq;

/* renamed from: X.0LHV, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0LHV extends BaseReq {
    public Bundle callbackExtras = new Bundle();
    public C0LI7 openExtraData = null;
    public long sdkLaunchTime;

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putLong("_aweme_open_sdk_params_sdk_launch_time", this.sdkLaunchTime);
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.callbackExtras);
        C0LI7 c0li7 = this.openExtraData;
        if (c0li7 != null) {
            bundle.putString("__aweme_open_sdk_params_open_extra_data", c0li7.LJII());
        }
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.sdkLaunchTime = bundle.getLong("_aweme_open_sdk_params_sdk_launch_time");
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
