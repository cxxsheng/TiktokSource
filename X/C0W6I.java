package X;

import Y.AObjectS310S0100000_19;
import Y.AObjectS5S1101000_19;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* renamed from: X.0W6I, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0W6I extends C2244551CmQ<C0G80<BaseResponse>, C0W6B> {
    public int a;
    public String b;
    public final boolean c;

    public C0W6I() {
        this(false, false);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        K k;
        PrivacyPermissionService.LIZIZ.LJJIFFI(C821330W3s.LIZ(1, "awe_privacy_settings_change_result", this.b, new AObjectS310S0100000_19(this, 24)));
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null && (k = this.mView) != 0) {
            ((C0W6B) k).onChangeSuccess();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_settings_change_result", this.b, new AObjectS5S1101000_19(privacyPermissionService.LJJIIZI(exc), this, privacyPermissionService.LJJIJ(exc), 0)));
        K k = this.mView;
        if (k != 0) {
            ((C0W6B) k).onChangeFailed();
        }
    }

    public C0W6I(boolean z, boolean z2) {
        this.b = "";
        this.c = z;
        bindModel(new C0W6J(this, z2));
    }
}
