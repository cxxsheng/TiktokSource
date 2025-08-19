package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.06UW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UW {
    public static final /* synthetic */ int LJFF = 0;
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0Guz
        public final AtomicInteger a = new AtomicInteger(1);
        public final String b = "min-priority-thread-for-widget-log";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(this.a.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 1) {
                ThreadMethodProxy.setPriority(transmitThread, 1);
            }
            return transmitThread;
        }
    });
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public C06UW(DataCenter dataCenter) {
        String strName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_logger_widget");
        sb.append("_lifecycle");
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ttlive_logger_widget");
        sb2.append("_load_state");
        this.LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttlive_logger_widget");
        sb3.append("_state");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ttlive_logger_widget");
        sb4.append("_clear_screen");
        this.LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ttlive_logger_widget");
        sb5.append("_interaction_state");
        StringBuilderCache.release(sb5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (dataCenter != null) {
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null) {
                linkedHashMap.put("room_id", String.valueOf(room.getId()));
            }
            LiveMode liveMode = (LiveMode) dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
            if (liveMode != null && (strName = liveMode.name()) != null) {
                linkedHashMap.put("live_mode", strName);
            }
            Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
            if (bool != null) {
                linkedHashMap.put("is_anchor", String.valueOf(bool.booleanValue()));
            }
            Boolean bool2 = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
            if (bool2 != null) {
                linkedHashMap.put("is_portrait", String.valueOf(bool2.booleanValue()));
            }
        }
        if (C277790Anu.LIZIZ() != null) {
            linkedHashMap.put("is_first_start", String.valueOf(C277790Anu.LIZLLL));
        }
        this.LJ = linkedHashMap;
    }

    public final void LIZIZ(Widget widget, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL(this, this.LIZIZ, msg, widget);
    }

    public final void LIZJ(Widget widget, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL(this, this.LIZJ, msg, widget);
    }

    public static String LIZ(String str, String str2, Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    boolean z = true;
                    if (!StringsKt__StringsKt.isBlank((CharSequence) entry.getKey())) {
                        if (((String) entry.getValue()) == null || !(!StringsKt__StringsKt.isBlank(r0))) {
                            z = false;
                        }
                        if (z) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.w.mon.liv554", "glms", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        jSONObject.put("tag", str);
        Result.m1866constructorimpl(jSONObject.put("msg", str2));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static void LIZLLL(final C06UW c06uw, final String str, final String str2, Widget widget) {
        LiveWidgetMonitorConfig config;
        c06uw.getClass();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (widget != null) {
            String widgetTag = widget.getWidgetTag();
            if (widgetTag != null) {
                linkedHashMap2.put("widget_name", widgetTag);
            }
            linkedHashMap2.put("has_ui", String.valueOf(widget.getStatusHasUI()));
            linkedHashMap2.put("is_async", String.valueOf(widget.getStatusAsync()));
            linkedHashMap2.put("is_recycle", String.valueOf(widget.getStatusRecycle()));
        }
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(c06uw.LJ);
        LiveWidgetMonitorSwitch.LIZ.getClass();
        if (LiveWidgetMonitorSwitch.LIZ() && (config = LiveWidgetMonitorSwitch.getConfig()) != null && config.getEnableAsyncLog()) {
            c06uw.LIZ.submit(new Runnable() { // from class: X.06UX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = str;
                    C06UW c06uw2 = c06uw;
                    String str4 = str2;
                    Map<String, String> map = linkedHashMap;
                    c06uw2.getClass();
                    ALogger.i(str3, C06UW.LIZ(str3, str4, map));
                }
            });
        } else {
            ALogger.i(str, LIZ(str, str2, linkedHashMap));
        }
    }
}
