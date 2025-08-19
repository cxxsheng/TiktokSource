package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aNU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936850aNU {
    public static PthreadHandlerThreadV2 LIZIZ;
    public static TransmitHandler LIZJ;
    public static C2237351Cao LJI;
    public static int LJIIIIZZ;
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"room_id", "live_mode", "tag", "device_performance", "monitor_by", "device_id", "webcast_sdk_version", "user_id", "os", "anchor_top_flag", "anchor_trace_uuid"});
    public static String LIZLLL = "";
    public static Map<String, JSONObject> LJ = new LinkedHashMap();
    public static final Map<String, C936880aNX> LJFF = new LinkedHashMap();
    public static JSONObject LJII = new JSONObject();
    public static final SimpleDateFormat LJIIIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss_SSS", Locale.CHINA);

    public static void LIZIZ() {
        if (LIZIZ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("broadcast monitor");
            LIZIZ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "NewBroadcastMonitor$MergeReportHelper_initHandler_handler");
            LIZJ = transmitHandler;
        }
    }

    public static void LIZJ() {
        final C2237351Cao c2237351Cao;
        if (LJIIIIZZ == 0 || (c2237351Cao = LJI) == null) {
            return;
        }
        String str = LIZLLL;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2237351Cao.LIZ = str;
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", LJIIIIZZ);
        final JSONObject jSONObject2 = new JSONObject(LJII, (String[]) LIZ.toArray(new String[0]));
        Boolean bool = NewBroadcastMonitor.LIZ;
        if (C1925007Zd.LIZ.getValue().booleanValue()) {
            Map<String, C936880aNX> map = LJFF;
            LIZIZ();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                String str2 = (String) entry.getKey();
                entry.getValue().getClass();
                JSONObject jSONObject3 = ((C936880aNX) entry.getValue()).LIZ;
                JSONObject jSONObject4 = ((C936880aNX) entry.getValue()).LIZIZ;
                JSONObject jSONObject5 = ((C936880aNX) entry.getValue()).LIZJ;
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("timestamp", LJIIIZ.format((Object) 0L));
                jSONObject6.put("metric", jSONObject4);
                jSONObject6.put("category", jSONObject3);
                if (jSONObject5 != null) {
                    jSONObject6.put(MiPushMessage.KEY_EXTRA, jSONObject5);
                }
                C460901k4.LIZ(jSONObject2, str2, jSONObject6);
            }
            TransmitHandler transmitHandler = LIZJ;
            if (transmitHandler != null) {
                transmitHandler.post(new Runnable() { // from class: X.0aNW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<String> list = C936850aNU.LIZ;
                        C936850aNU.LIZ(c2237351Cao, jSONObject, null, jSONObject2);
                    }
                });
            }
        } else {
            for (Map.Entry entry2 : ((LinkedHashMap) LJ).entrySet()) {
                C460901k4.LIZ(jSONObject2, (String) entry2.getKey(), entry2.getValue());
            }
            LIZ(c2237351Cao, jSONObject, null, jSONObject2);
        }
        LJI = null;
        LJIIIIZZ = 0;
        LJ = new LinkedHashMap();
    }

    public static void LIZ(final C2237351Cao traceMeta, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        if (new SSettingKey<Boolean>() { // from class: X.0Oq4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            LIZIZ();
            Boolean bool = NewBroadcastMonitor.LIZ;
            if (C1925007Zd.LIZ.getValue().booleanValue()) {
                if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
                    Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                    TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
                    return;
                } else {
                    TransmitHandler transmitHandler = LIZJ;
                    if (transmitHandler != null) {
                        transmitHandler.post(new Runnable() { // from class: X.0ZdT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2237351Cao traceMeta2 = traceMeta;
                                JSONObject jSONObject4 = jSONObject;
                                JSONObject jSONObject5 = jSONObject2;
                                JSONObject jSONObject6 = jSONObject3;
                                TraceMonitorConfig traceMonitorConfig2 = C914880Zo3.LIZ;
                                Intrinsics.checkNotNullParameter(traceMeta2, "traceMeta");
                                TraceMonitor.LJI(traceMeta2, jSONObject4, jSONObject5, jSONObject6);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            TransmitHandler transmitHandler2 = LIZJ;
            if (transmitHandler2 != null) {
                transmitHandler2.post(new Runnable() { // from class: X.0ZdU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2237351Cao traceMeta2 = traceMeta;
                        JSONObject jSONObject4 = jSONObject;
                        JSONObject jSONObject5 = jSONObject2;
                        JSONObject jSONObject6 = jSONObject3;
                        TraceMonitorConfig traceMonitorConfig2 = C914880Zo3.LIZ;
                        Intrinsics.checkNotNullParameter(traceMeta2, "traceMeta");
                        TraceMonitor.LJI(traceMeta2, jSONObject4, jSONObject5, jSONObject6);
                    }
                });
                return;
            }
            return;
        }
        TraceMonitorConfig traceMonitorConfig2 = C914880Zo3.LIZ;
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
    }
}
