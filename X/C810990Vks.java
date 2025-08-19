package X;

import android.os.Bundle;

/* renamed from: X.0Vks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810990Vks extends AbstractC811040Vkx {
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public C810990Vks() {
    }

    public C810990Vks(Bundle bundle) {
        this.LIZ = bundle.getInt("_bytedance_params_error_code");
        this.LIZIZ = bundle.getString("_bytedance_params_error_msg");
        this.LIZJ = bundle.getBundle("_bytedance_params_extra");
        this.LIZLLL = bundle.getString("_bytedance_params_authcode");
        this.LJ = bundle.getString("_bytedance_params_state");
        this.LJFF = bundle.getString("_bytedance_params_granted_permission");
    }
}
