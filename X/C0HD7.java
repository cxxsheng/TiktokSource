package X;

import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushConfigurationService;

/* renamed from: X.0HD7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD7 {
    public static void LIZ(Runnable runnable) {
        PushCommonConfiguration pushCommonConfiguration;
        IPushConfigurationService pushConfigurationService = PushCommonSupport.getInstance().getPushConfigurationService();
        if (pushConfigurationService != null && (pushCommonConfiguration = pushConfigurationService.getPushCommonConfiguration()) != null && pushCommonConfiguration.mIPushCommonConfiguration.optAnr()) {
            C440770HAa.LIZJ().LIZLLL(runnable);
        } else {
            runnable.run();
        }
    }
}
