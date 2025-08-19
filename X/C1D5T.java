package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;

/* renamed from: X.1D5T, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D5T {
    public static volatile boolean LIZ = true;

    public static final void LIZ(String str, boolean z) {
        if (!z && AppMonitor.INSTANCE.isAppBackground()) {
            return;
        }
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
        String strTryGetInstallId = deviceidManager.tryGetInstallId();
        if (!StringUtils.isEmpty(strTryGetDeviceId) && !StringUtils.isEmpty(strTryGetInstallId)) {
            WsServiceManager.INSTANCE.getWsMessageService().connectMessageWS(str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deviceId:");
        sb.append(strTryGetDeviceId);
        sb.append(" or iid:");
        sb.append(strTryGetInstallId);
        sb.append(" is empty!");
        CrashlyticsWrapper.log(6, "ws", StringBuilderCache.release(sb));
    }
}
