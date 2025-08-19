package X;

import android.app.Application;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.IsSupportWakeUp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HYD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HYD {
    public volatile C447790HaQ LIZ;

    public final Map<String, String> LIZ() {
        boolean zIsSupportProxyNotification;
        HashMap map = new HashMap();
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = C447790HaQ.LJJJJIZL;
                }
            }
        }
        Application application = this.LIZ.LIZ;
        String str = ProfileManager.VERSION;
        boolean z = false;
        try {
            zIsSupportProxyNotification = PushServiceManager.get().getIPushNotificationService().isSupportProxyNotification();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.n.CommonParamProvider", "isSupportProxyNotification", "java/lang/Throwable", ProfileManager.VERSION);
            zIsSupportProxyNotification = false;
        }
        try {
            IsSupportWakeUp isSupportWakeUp = PushServiceManager.get().getIAllianceService().isSupportWakeUp(application);
            if (isSupportWakeUp != null) {
                PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(application, PushOnlineSettings.class);
                if (pushOnlineSettings.LJJIJLIJ() == 1) {
                    z = isSupportWakeUp.mIsSupportWakeUp;
                } else if (pushOnlineSettings.LJJIJLIJ() == 2) {
                    z = isSupportWakeUp.mIsEnableWakeUp;
                } else if (pushOnlineSettings.LJJIJLIJ() == 3 && isSupportWakeUp.mIsEnableWakeUp && isSupportWakeUp.mIsSupportWakeUp) {
                    z = true;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.n.CommonParamProvider", "isSupportWakeUpChannel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (zIsSupportProxyNotification && z) {
            str = "3";
        } else if (!z) {
            if (zIsSupportProxyNotification) {
                str = "2";
            } else {
                str = "";
            }
        }
        map.put("proxy_support_type", str);
        return PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams(map);
    }

    public C0HYD(C447790HaQ c447790HaQ) {
        this.LIZ = c447790HaQ;
    }
}
