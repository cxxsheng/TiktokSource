package X;

import android.os.Bundle;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0kyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1344390kyo extends AbstractC942680aWt {
    public final C1344410kyq LIZJ = new InterfaceC1343620kxZ() { // from class: X.0kyq
        @Override // X.InterfaceC1343620kxZ
        public final void onFinish(int i) {
            if (i == 2006) {
                EventBus.getDefault().post(new HandleSuccessEvent(3, 0, null, 6, null));
                return;
            }
            if (i != -1) {
                if (i != 0) {
                    EventBus.getDefault().post(new HandleSuccessEvent(1, 1500, null, 4, null));
                    return;
                } else {
                    EventBus.getDefault().post(new HandleSuccessEvent(1, 700, null, 4, null));
                    return;
                }
            }
            EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
        }
    };

    @Override // X.AbstractC942680aWt
    public final void LIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "video_shoot_page";
    }

    public abstract void LIZLLL(ScanResult scanResult, String str);

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(final ScanResult result) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(result, "result");
        super.LIZIZ(result);
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!iAVPublishServicePublishService.checkIsAlreadyPublished(appMonitor.getCurrentActivity())) {
            UIUtils.displayToast(appMonitor.getCurrentActivity(), R.string.__res_0x7f1105cc);
            EventBus.getDefault().post(new HandleSuccessEvent(2, 0, null, 6, null));
            return true;
        }
        final String strLIZIZ = C022H.LIZIZ(result.getResult(), "grade_key");
        if (!AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            LIZLLL(result, strLIZIZ);
            return true;
        }
        AccountProxyService.showLogin(appMonitor.getCurrentActivity(), "scan", "click_my_qr", null, new AccountProxyService.OnLoginCallback() { // from class: X.0kyp
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                AbstractC1344390kyo abstractC1344390kyo = this.a;
                ScanResult scanResult = result;
                String str = strLIZIZ;
                if (str == null) {
                    str = "";
                }
                abstractC1344390kyo.LIZLLL(scanResult, str);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                EventBus.getDefault().post(new HandleSuccessEvent(2, 0, null, 6, null));
            }
        });
        return true;
    }
}
