package X;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HI8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI8 {
    public static WeakHandler LIZIZ;
    public static long LIZLLL;
    public static final WeakHandler.IHandler LIZ = new WeakHandler.IHandler() { // from class: X.0HI9
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            if (message != null && message.what == 2) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HIA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C0HZ3.LJIJJLI.LIZJ().LJIJJ) {
                            C0HZB.LIZIZ().getClass();
                            if (TextUtils.isEmpty(C441120HBj.LIZIZ().LIZ())) {
                                return;
                            }
                        }
                        C0HI8.LIZIZ(201, ToolUtils.LJFF() - C0HI8.LIZLLL);
                    }
                });
            }
        }
    };
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static Handler LIZ() {
        if (LIZIZ == null) {
            WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), LIZ);
            QmiHandler.setName2(weakHandler, "InitializationMonitor_getHandler_sHandler");
            LIZIZ = weakHandler;
        }
        return LIZIZ;
    }

    public static void LIZIZ(int i, long j) {
        String str;
        if (i != 201) {
            str = "init success";
        } else {
            str = "not invoke start() method/not invoke start() when 30s passed";
        }
        if (i == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Push init error:");
            sb.append(str);
            C0HZA.LJI("Monitor", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Push init error:");
            sb2.append(str);
            C0HZA.LJ("Monitor", StringBuilderCache.release(sb2));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.InitializationMonitor", "sendToMonitor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("delta", j);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.mon.InitializationMonitor", "sendToMonitor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C0HIE.LIZJ("push_monitor_applog_timeout", jSONObject, jSONObject2, null);
    }
}
