package X;

import O.O;
import android.app.Application;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ivo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486530Ivo {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(String str) {
        String strC = O.C("create new instance of class '", str, "' catch error");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.int34", "cobjfclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("InteractGameIpc", strC, e);
            return null;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.pro3.int34", "cobjfclana", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            BdpLogger.e("InteractGameIpc", strC, e2);
            return null;
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.int4.pro3.int34", "cobjfclana", "java/lang/InstantiationException", ProfileManager.VERSION);
            BdpLogger.e("InteractGameIpc", strC, e3);
            return null;
        }
    }

    @JvmStatic
    public static final void LIZIZ(Application application, boolean z) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intent intent = new Intent();
        intent.setClassName(application.getPackageName(), MainDefaultIpcService.class.getName());
        intent.setPackage(application.getPackageName());
        application.startService(intent);
        final BdpIpcService bdpIpcService = (BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class);
        if (z) {
            BdpPool.execute(AFLambdaS307S0000000_11.get$arr$(26));
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Ivq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bdpIpcService.bindHostIpcService();
                }
            });
        }
    }
}
