package X;

import android.os.Bundle;

/* renamed from: X.0LHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544600LHj extends C0LHV {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public long LJIIIIZZ;

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public final int getType() {
        return 9;
    }

    public C544600LHj() {
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public final boolean checkArgs() {
        if (this.LIZIZ <= 0) {
            return false;
        }
        return super.checkArgs();
    }

    public C544600LHj(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public final void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.LIZ = bundle.getString("_aweme_open_sdk_params_ability_state");
        this.LIZIZ = bundle.getInt("__aweme_open_sdk_params_ability_type");
        this.LIZJ = bundle.getString("__aweme_open_sdk_params_ability_data");
        this.LIZLLL = bundle.getString("_aweme_open_sdk_params_ability_client_key");
        bundle.getString("_aweme_open_sdk_params_ability_caller_package");
        this.LJ = bundle.getString("_aweme_params_caller_open_sdk_common_version");
        this.LJFF = bundle.getString("_aweme_params_caller_open_sdk_name");
        this.LJI = bundle.getString("_aweme_params_caller_open_sdk_version");
        this.LJII = bundle.getLong("_aweme_open_sdk_params_sdk_launch_time");
        this.LJIIIIZZ = bundle.getLong("_aweme_open_sdk_params_app_launch_time");
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public final void toBundle(Bundle bundle) {
        super.toBundle(bundle);
        bundle.putString("_bytedance_params_type_caller_package", this.callerPackage);
        bundle.putString("_aweme_open_sdk_params_ability_state", this.LIZ);
        bundle.putInt("__aweme_open_sdk_params_ability_type", this.LIZIZ);
        bundle.putString("__aweme_open_sdk_params_ability_data", this.LIZJ);
        bundle.putString("_aweme_open_sdk_params_ability_client_key", this.LIZLLL);
        bundle.putLong("_aweme_open_sdk_params_sdk_launch_time", this.LJII);
        bundle.putLong("_aweme_open_sdk_params_app_launch_time", this.LJIIIIZZ);
        bundle.putString("_aweme_params_caller_open_sdk_common_version", this.LJ);
        bundle.putString("_aweme_params_caller_open_sdk_name", this.LJFF);
        bundle.putString("_aweme_params_caller_open_sdk_version", this.LJI);
    }
}
