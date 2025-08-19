package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.business.ban.MABannedComponent;
import com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.AccountInitOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0VUW, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VUW extends AbstractC803710VXy {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final String getSDKVersion() {
        return "2";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final BaseComponent<ViewModel> getMABannedComponent() {
        return new MABannedComponent();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final String getUserTTToken() {
        String strLJFF = TTTokenManager.LJFF();
        if (strLJFF == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // X.AbstractC803710VXy
    public void LIZ() {
        super.LIZ();
        if (!AbstractC803710VXy.LJIJJ) {
            if (!((Boolean) AccountInitOptAB.LIZ.getValue()).booleanValue()) {
                C0VUV.LIZ();
            }
            C2249061Cth.LIZ(DYBindMobileActivity.class, "aweme://bind/mobile/");
            AbstractC803710VXy.LJIJJ = true;
            C800130VKe.LIZIZ(this);
        }
    }

    @Subscribe
    public final void onWxPayCallback(C786570Uma event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC802730VUe interfaceC802730VUe = C802850VUq.LIZ;
        if (interfaceC802730VUe != null) {
            interfaceC802730VUe.LJFF(event.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void initAccountSync(InterfaceC801860VQv config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AccountService.LIZLLL().tryInit();
        if (TTAccountInit.getConfig() != null && !C0VUV.LIZ) {
            synchronized (C0VUV.class) {
                if (!C0VUV.LIZ) {
                    C0VUV.LIZ();
                    C0VUV.LIZIZ(config);
                    C0VUV.LIZ = true;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void addAutoSyncAccount(Context context, long j) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(2)) {
            CrashlyticsWrapper.log(4, "KeepAliveLancet", "Hook BaseAccountServiceWrapper.addAutoSyncAccount");
        } else {
            C0VUT.h.getClass();
            C0VUT.LIZ(context, j);
        }
    }
}
