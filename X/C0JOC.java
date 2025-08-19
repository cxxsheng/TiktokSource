package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JOC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOC {
    public static void LIZ(final BdpAppContext bdpAppContext, String str) {
        try {
            if (str.startsWith("weixin://wap/pay")) {
                C0J9U.LJFF(new Runnable() { // from class: X.0JOD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((PayService) bdpAppContext.getService(PayService.class)).reportPayInformation();
                    }
                }, ThreadPools.longIO(), true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.web52", "shonav1tpay", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("WebviewSchemaUtilFlavor", e);
        }
    }
}
