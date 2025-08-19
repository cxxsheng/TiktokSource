package android.view;

import X.C658302ao;
import android.os.Looper;
import android.util.Pair;
import android.view.DisplayEventReceiver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ReceiverBridge extends DisplayEventReceiver implements Runnable {
    public CallbackRunnable _d_p;
    public boolean firstVsync;
    public final C658302ao mInjector;
    public final DisplayEventReceiver mOrigin;
    public Method oRunMethod;

    public void scheduleVsync() {
        super.scheduleVsync();
    }

    @Override // java.lang.Runnable
    public void run() {
        DisplayEventReceiver displayEventReceiver = this.mOrigin;
        if (displayEventReceiver != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.oRunMethod, displayEventReceiver, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void onVsync(long j, int i) {
        if (this.firstVsync) {
            this.firstVsync = false;
            this.mOrigin.dispose();
        }
        this.mOrigin.onVsync(j, i);
        LIZJ(j, i);
    }

    public void onVsync(long j, int i, int i2) {
        if (this.firstVsync) {
            this.firstVsync = false;
            this.mOrigin.dispose();
        }
        this.mOrigin.onVsync(j, i, i2);
        LIZJ(j, i2);
    }

    public void onVsync(long j, long j2, int i) {
        if (this.firstVsync) {
            this.firstVsync = false;
            this.mOrigin.dispose();
        }
        this.mOrigin.onVsync(j, j2, i);
        LIZJ(j, i);
    }

    public ReceiverBridge(Looper looper, Object obj, Pair<Method, Method> pair, C658302ao c658302ao) {
        super(looper, 0, 0);
        if (obj instanceof DisplayEventReceiver) {
            this.mOrigin = (DisplayEventReceiver) obj;
            this.oRunMethod = (Method) pair.second;
            this.mInjector = c658302ao;
            return;
        }
        throw new RuntimeException("origin is not DisplayEventReceiver");
    }

    public void onVsync(long j, long j2, int i, DisplayEventReceiver.VsyncEventData vsyncEventData) {
        if (this.firstVsync) {
            this.firstVsync = false;
            this.mOrigin.dispose();
        }
        this.mOrigin.onVsync(j, j2, i, vsyncEventData);
        LIZJ(j, i);
    }
}
