package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HXO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("push_process_started", "The push process is started");
            C0HZA.LIZIZ("NotifyService", "onServiceStart");
            C446560HWh.LIZIZ().LJI(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
            try {
                C0HKW.LJ().LJFF(this.a);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.NotifyService$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mes.NotifyService$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C0HXO(Intent intent) {
        this.a = intent;
    }
}
