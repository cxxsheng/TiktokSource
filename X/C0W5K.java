package X;

import Y.AObjectS6S1001000_19;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;

/* renamed from: X.0W5K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W5K extends C2244551CmQ<C0G80<PushSettings>, C0W5M> {
    public final boolean a;
    public final boolean b;

    public C0W5K() {
        LJJJJL();
    }

    public final void LJJJJL() {
        bindModel(new C0W5L(this));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        PushSettings pushSettings;
        PrivacyPermissionService.LIZIZ.LJJIFFI(new C821320W3r("awe_privacy_settings_result", 1, null).LIZ());
        T t2 = this.mModel;
        if (t2 != 0 && (pushSettings = (PushSettings) t2.getData()) != null && this.mView != 0) {
            C0IJF.LJIIL().LJIIJJI(AppContextManager.INSTANCE.getApplicationContext(), "last_user_setting_version", pushSettings.LLZLI());
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().setFrequencyControlSettings(pushSettings.w6);
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            c2397761Imx.setReplaceSeriesCover(pushSettings.LLLZLZ());
            c2397761Imx.setSeriesCoverUserDetected(pushSettings.LJLLILLLL());
            c2397761Imx.setCollectPushEnable(pushSettings.LLIIII());
            PlatformAbility.LIZIZ.getSettings().LJIILIIL(pushSettings, "presenter");
            ((C0W5M) this.mView).onSuccess(pushSettings);
        }
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return super.sendRequest(objArr);
    }

    public C0W5K(Object obj) {
        this.a = true;
        this.b = true;
        LJJJJL();
    }

    public C0W5K(int i) {
        this.a = true;
        LJJJJL();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_settings_result", null, new AObjectS6S1001000_19(privacyPermissionService.LJJIIZI(exc), privacyPermissionService.LJJIJ(exc), 1)));
        K k = this.mView;
        if (k != 0) {
            ((C0W5M) k).onFailed(exc);
        }
    }
}
