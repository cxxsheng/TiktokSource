package X;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H9N, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9N {
    public static volatile boolean LIZ;
    public static ActivityStack.OnAppBackGroundListener LIZIZ;
    public static int LIZJ;
    public static Handler LIZLLL;
    public static final C0H71 LJ = new Runnable() { // from class: X.0H71
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler = C0H9N.LIZLLL;
            if (handler == null) {
                return;
            }
            QmiHandler.removeCallbacks2(handler, this);
            Application application = ApplicationHolder.getApplication();
            String strLIZ = C438070Gzq.LIZ(application);
            Intent intent = new Intent();
            intent.setAction(strLIZ);
            intent.putExtra("KILL_EXTRA", 1);
            application.sendBroadcast(intent);
        }
    };
    public static boolean LJFF = false;
    public static final C0H9M LJI = new ServiceConnection() { // from class: X.0H9M
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    };
}
