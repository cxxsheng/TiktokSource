package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.impl.ListenMainProcessService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H9R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9R {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ() {
        if (LIZIZ) {
            return;
        }
        synchronized (C0H9R.class) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intent intent = new Intent(applicationContext, (Class<?>) ListenMainProcessService.class);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WsChannelRedirect_startMainProcessListener");
            Messenger messenger = new Messenger(transmitHandler);
            Bundle bundle = new Bundle();
            bundle.putBinder("main_process_binder", messenger.getBinder());
            intent.putExtra("main_process_bundle", bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, new ServiceConnection() { // from class: X.0H9S
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
                }

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                }
            }, 1);
        }
    }
}
