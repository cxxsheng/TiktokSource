package X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.02aU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C656302aU {
    public final Handler LIZ;

    public C656302aU() {
        Handler transmitHandler;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (Build.VERSION.SDK_INT >= 28) {
            transmitHandler = AsyncStackHandler.createAsync(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        } else {
            try {
                transmitHandler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, null, Boolean.TRUE);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.obj2.AsyncHandlerExecutor", "createAsync", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "AsyncHandlerExecutor_createAsync");
            } catch (InstantiationException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.obj2.AsyncHandlerExecutor", "createAsync", "java/lang/InstantiationException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "AsyncHandlerExecutor_createAsync");
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.obj2.AsyncHandlerExecutor", "createAsync", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "AsyncHandlerExecutor_createAsync");
            } catch (InvocationTargetException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.obj2.AsyncHandlerExecutor", "createAsync", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "AsyncHandlerExecutor_createAsync");
            }
        }
        this.LIZ = transmitHandler;
    }
}
