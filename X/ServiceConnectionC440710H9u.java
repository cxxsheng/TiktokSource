package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC440710H9u implements ServiceConnection {
    public AsyncContext _async_context;
    public final Intent a;
    public final boolean b = true;
    public final Context c;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        try {
            this.c.unbindService(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedbadgeServiceConnection", "onServiceDisconnected", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZ(IBinder iBinder) {
        Context context;
        Messenger messenger = new Messenger(iBinder);
        Message message = new Message();
        try {
            try {
                try {
                    message.what = 101;
                    message.getData().putParcelable("intent", this.a);
                    AsyncStackHandler.send(messenger, message);
                    C0HZA.LIZIZ("RedbadgeServiceConnection", "unbindService");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedbadgeServiceConnection", "com_ss_android_newmedia_redbadge_RedbadgeServiceConnection_fork_by_transmit_onServiceConnected", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C0HZA.LIZIZ("RedbadgeServiceConnection", "unbindService");
                    if (this.b) {
                        context = this.c;
                    } else {
                        return;
                    }
                }
                if (this.b) {
                    context = this.c;
                    context.unbindService(this);
                }
            } catch (Throwable th) {
                C0HZA.LIZIZ("RedbadgeServiceConnection", "unbindService");
                try {
                    if (this.b) {
                        this.c.unbindService(this);
                        throw th;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.new3.redbadge.RedbadgeServiceConnection", "com_ss_android_newmedia_redbadge_RedbadgeServiceConnection_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.new3.redbadge.RedbadgeServiceConnection", "com_ss_android_newmedia_redbadge_RedbadgeServiceConnection_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
    }

    public ServiceConnectionC440710H9u(Context context, Intent intent) {
        this.a = intent;
        this.c = context;
    }
}
