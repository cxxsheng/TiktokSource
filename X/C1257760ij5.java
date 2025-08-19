package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.drill.IPublishDrillService;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishTestSupportTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0ij5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257760ij5 implements InterfaceC789150Uqk {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ PublishTestSupportTask LIZIZ;

    @Override // X.InterfaceC789150Uqk
    public final void onFailed(String str, boolean z) {
    }

    @Override // X.InterfaceC789150Uqk
    public final /* synthetic */ void onFailed(String str, boolean z, int i) {
    }

    @Override // X.InterfaceC789150Uqk
    public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
        C789140Uqj.LIZ(this, str, z, i);
    }

    @Override // X.InterfaceC789150Uqk
    public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
        C789140Uqj.LIZIZ(this, str, z);
    }

    public C1257760ij5(PublishTestSupportTask publishTestSupportTask, Context context) {
        this.LIZIZ = publishTestSupportTask;
        this.LIZ = context;
    }

    @Override // X.InterfaceC789150Uqk
    public final void onSuccess(String str, boolean z) {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0ij4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.publish_test.PluginPublishTest").getMethod("report", Context.class), null, new Object[]{this.a.LIZ});
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String)) {
                        C1257760ij5 c1257760ij5 = this.a;
                        IPublishDrillService iPublishDrillService = c1257760ij5.LIZIZ.a;
                        if (iPublishDrillService != null) {
                            iPublishDrillService.LIZ(c1257760ij5.LIZ, (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pub1.PublishTestSupportTask$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }));
    }
}
