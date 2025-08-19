package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123313hk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cacheplay", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.wea1", "rcaple", "org/json/JSONException", ProfileManager.VERSION);
        }
        MonitorUtils.monitorEvent("WeakNetEvent", jSONObject, null, null);
    }

    public static void LIZLLL(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("preload", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.wea1", "rcapree", "org/json/JSONException", ProfileManager.VERSION);
        }
        MonitorUtils.monitorEvent("WeakNetEvent", jSONObject, null, null);
    }

    public static void LJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.wea1", "rernet1e", "org/json/JSONException", ProfileManager.VERSION);
        }
        MonitorUtils.monitorEvent("WeakNetEvent", jSONObject, null, null);
    }

    public static void LJFF(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recive", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.wea1", "rrev5net1e", "org/json/JSONException", ProfileManager.VERSION);
        }
        MonitorUtils.monitorEvent("WeakNetEvent", jSONObject, null, null);
    }

    public static void LIZ(Object msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String string = msg.toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append("\t+");
        sb.append(ThreadMethodProxy.currentThread().getName());
        StringBuilderCache.release(sb);
    }

    public static void LJI(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringUtils.equal(AppContextManager.INSTANCE.getChannel(), "weak_net_platform")) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WeakNetUtils_showToast_handler");
            transmitHandler.post(new Runnable() { // from class: X.01xI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), text, 1));
                }
            });
        }
    }

    public static void LJII(final String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringUtils.equal(AppContextManager.INSTANCE.getChannel(), "weak_net_platform") && i == 3) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WeakNetUtils_showToast_handler");
            transmitHandler.post(new Runnable() { // from class: X.01xH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), text, 1));
                }
            });
        }
    }
}
