package X;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20311714Sy implements ByteXGenericLifecycleObserver {
    public long a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public boolean c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onAnyActivityStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onAnyActivityResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onAnyActivityPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onAnyActivityStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private void onAnyActivityPause() {
        C20332614aP.LIZ("WsMonitor ON_PAUSE");
        this.c = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void onAnyActivityResume() {
        C20332614aP.LIZ("WsMonitor ON_RESUME");
        this.c = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onAnyActivityStart() {
        C20332614aP.LIZ("WsMonitor ON_START");
        this.c = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onAnyActivityStop() {
        C20332614aP.LIZ("WsMonitor ON_STOP");
        this.c = true;
    }

    public final void LIZIZ(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WsMonitor_runOnMainThread");
        transmitHandler.post(runnable);
    }

    public final void LIZ(long j) throws JSONException {
        boolean z = false;
        if (this.b.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            if (j <= 0) {
                z = true;
            }
            try {
                jSONObject.put("socket_connected_when_start", z);
                jSONObject.put("foreground_may_launch", this.c);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.v4.mon.WsMonitor", "monitorConnected", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", j);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sy.v4.mon.WsMonitor", "monitorConnected", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            C20331914aI.LIZ("sync_sdk_ws_connect_ts", jSONObject, jSONObject2, null);
        }
    }
}
