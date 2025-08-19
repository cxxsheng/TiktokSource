package X;

import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0GvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435380GvV {
    public static final HashMap<String, HandlerThread> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PlatformHandlerThread_<clinit>_defaultMainHandler");
        LIZ = new HashMap<>();
        LIZIZ = Arrays.asList("NpthHandlerThread", "NewVideo-HandlerThread", "trace_time_update_thread");
        LIZJ = Arrays.asList("DBHelper-AsyncOp-New");
        new HashMap();
    }

    public static HandlerThread LIZ() {
        Iterator<Map.Entry<String, HandlerThread>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            if (!ThreadMethodProxy.isAlive(it.next().getValue())) {
                it.remove();
            }
        }
        HashMap<String, HandlerThread> map = LIZ;
        HandlerThread handlerThread = map.get("ParseThread");
        if (handlerThread == null) {
            TransmitHandlerThread transmitHandlerThread = new TransmitHandlerThread() { // from class: X.0GvW
                public CallbackRunnable _d_p;
                public volatile boolean b;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
                public final synchronized void start() {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    super.start();
                }
            };
            ThreadMethodProxy.start(transmitHandlerThread);
            map.put("ParseThread", transmitHandlerThread);
            return transmitHandlerThread;
        }
        return handlerThread;
    }
}
