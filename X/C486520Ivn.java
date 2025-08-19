package X;

import O.O;
import android.app.Application;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ivn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486520Ivn {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static Object LIZ(String str) {
        String strC = O.C("create new instance of class '", str, "' catch error");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.min49", "cobjfclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("MiniAppIpc", strC, e);
            return null;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.co.min49", "cobjfclana", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            BdpLogger.e("MiniAppIpc", strC, e2);
            return null;
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.co.min49", "cobjfclana", "java/lang/InstantiationException", ProfileManager.VERSION);
            BdpLogger.e("MiniAppIpc", strC, e3);
            return null;
        }
    }

    public static void LIZIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(application.getPackageName(), MainDefaultIpcService.class.getName());
        intent.setPackage(application.getPackageName());
        application.startService(intent);
        BdpManager.getInst().getService(BdpIpcService.class);
        BdpPool.execute(AFLambdaS307S0000000_11.get$arr$(76));
    }
}
