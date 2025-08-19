package X;

import android.os.Bundle;

/* renamed from: X.0LHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544510LHa extends C0LHW {
    public String LIZ;
    public int LIZIZ;

    @Override // com.bytedance.sdk.account.common.model.BaseResp
    public final int getType() {
        return 10;
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public final void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.LIZ = bundle.getString("_aweme_open_sdk_params_ability_state");
        this.LIZIZ = bundle.getInt("__aweme_open_sdk_params_ability_type");
    }

    @Override // X.C0LHW, com.bytedance.sdk.account.common.model.BaseResp
    public final void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putString("_aweme_open_sdk_params_ability_state", this.LIZ);
        bundle.putInt("__aweme_open_sdk_params_ability_type", this.LIZIZ);
    }
}
