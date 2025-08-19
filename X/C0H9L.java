package X;

import O.O;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H9L, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H9L implements ServiceConnection {
    public AsyncContext _async_context;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(componentName);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        throw null;
    }

    public static void LIZ(ComponentName componentName) {
        try {
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("DaemonStrategy", O.C("bind service = ", componentName.getClassName()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus.daemon.str.BaseDaemonStrategy$1", "com_ss_android_push_daemon_strategy_BaseDaemonStrategy$1_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
