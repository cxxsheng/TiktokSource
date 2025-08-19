package X;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.stability.IndicatorsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0InI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481250InI implements IBdpScreenshotFeedbackService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService
    public final IBdpScreenshotFeedbackService.NetFilterConfig getNetFilterConfig() {
        return IndicatorsManager.INSTANCE.getNetFilterConfig();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService
    public final Integer getPopupDetectionDuration() {
        return Integer.valueOf(IndicatorsManager.INSTANCE.getPopupDetectionDuration());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService
    public final String getHostSessionParam(String str) {
        String str2;
        if (str == null) {
            str = "";
        }
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
        if (!(appContextByUniqueId instanceof MiniAppContext) || appContextByUniqueId == null || (str2 = ((UserInfoManager) appContextByUniqueId.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId) == null || str2.length() <= 0) {
            return "";
        }
        return str2;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService
    public final void checkRuntimeException(String str, IBdpScreenshotFeedbackService.VoucherParams params) {
        MiniAppContext miniAppContext;
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null) {
            str = "";
        }
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
        if ((appContextByUniqueId instanceof MiniAppContext) && (miniAppContext = (MiniAppContext) appContextByUniqueId) != null) {
            IndicatorsManager.INSTANCE.checkRuntimeException(miniAppContext, params);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService
    public final boolean enableScreenshots(String str, int i) {
        if (str == null) {
            str = "";
        }
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
        if ((appContextByUniqueId instanceof MiniAppContext) && appContextByUniqueId != null) {
            return IndicatorsManager.INSTANCE.enableScreenshots(appContextByUniqueId, i);
        }
        return false;
    }
}
