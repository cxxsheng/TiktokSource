package X;

import android.os.Bundle;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LJN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LJN extends SendAuth$Response {
    public String LIZIZ;
    public Bundle LIZJ;
    public C0LI7 LIZLLL = new C0LI7();

    @Override // com.bytedance.sdk.account.common.model.SendAuth$Response, com.bytedance.sdk.account.common.model.BaseResp
    public final void fromBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.fromBundle(bundle);
        this.LIZIZ = bundle.getString("_aweme_params_grant_template_key");
        Bundle bundle2 = bundle.getBundle("__aweme_open_sdk_params_callback_extra");
        if (bundle2 != null) {
            this.LIZJ = bundle2;
        }
        C0LI7 c0li7LIZLLL = C0LI7.LIZLLL(bundle.getString("__aweme_open_sdk_params_open_extra_data"));
        if (c0li7LIZLLL != null) {
            this.LIZLLL = c0li7LIZLLL;
        }
    }

    @Override // com.bytedance.sdk.account.common.model.SendAuth$Response, com.bytedance.sdk.account.common.model.BaseResp
    public final void toBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.toBundle(bundle);
        bundle.putString("_aweme_params_grant_template_key", this.LIZIZ);
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.LIZJ);
        bundle.putString("__aweme_open_sdk_params_open_extra_data", this.LIZLLL.LJII());
    }
}
