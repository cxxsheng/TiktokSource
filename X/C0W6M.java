package X;

import Y.AObjectS310S0100000_19;
import Y.AObjectS5S1101000_19;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* renamed from: X.0W6M, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6M extends C2244551CmQ<C0G80<BaseResponse>, C0W6N> {
    public int a;

    public C0W6M() {
        bindModel(new C411340Fxp());
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(1, "awe_privacy_settings_change_result", "contact_shield", new AObjectS310S0100000_19(this, 27)));
        K k = this.mView;
        if (k != 0) {
            ((C0W6N) k).kB0();
        }
        if (this.a == 1) {
            privacyPermissionService.LJIIL();
        }
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        this.a = ((Integer) objArr[0]).intValue();
        return super.sendRequest(objArr);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_settings_change_result", "contact_shield", new AObjectS5S1101000_19(privacyPermissionService.LJJIIZI(exc), this, privacyPermissionService.LJJIJ(exc), 1)));
        K k = this.mView;
        if (k != 0) {
            ((C0W6N) k).fj1();
        }
    }
}
