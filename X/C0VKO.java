package X;

import android.os.Bundle;

/* renamed from: X.0VKO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKO extends C0VA8 {
    public String LIZJ;

    public C0VKO(Bundle bundle) {
        this.LIZ = bundle.getInt("_bytedance_params_error_code");
        this.LIZIZ = bundle.getString("_bytedance_params_error_msg");
        bundle.getBundle("_bytedance_params_extra");
        this.LIZJ = bundle.getString("_bytedance_params_authcode");
        bundle.getString("_bytedance_params_state");
        bundle.getString("_bytedance_params_granted_permission");
    }
}
