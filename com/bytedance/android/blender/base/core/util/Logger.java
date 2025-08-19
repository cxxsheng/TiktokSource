package com.bytedance.android.blender.base.core.util;

import O.O;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Logger {
    public static String LIZ;
    public static String LIZIZ = "";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((Logger$deviceId$2) new Function0<String>() { // from class: com.bytedance.android.blender.base.core.util.Logger$deviceId$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                return DeviceRegisterManager.getDeviceId();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.Logger$deviceId$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                String str = Logger.LIZ;
                Logger.LIZJ(th);
                return "";
            }
        }
    });

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECBlender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[scene:");
        sb.append(LIZIZ);
        sb.append("]logId:");
        sb.append(LIZ);
        sb.append("____");
        sb.append(msg);
        eCLoggerTag.d(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECBlender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[scene:");
        sb.append(LIZIZ);
        sb.append("]logId:");
        sb.append(LIZ);
        sb.append("____");
        sb.append(msg);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public static void LIZJ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ECExceptionMonitor.LIZIZ("ECBlender_Error", "blender_default_catch", e);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECBlender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[scene:");
        sb.append(LIZIZ);
        sb.append("]logId:");
        sb.append(LIZ);
        sb.append("____");
        sb.append(e.getMessage());
        ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        String message = e.getMessage();
        if (message == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[scene:");
            sb2.append(LIZIZ);
            sb2.append("]blender_default_catch");
            message = StringBuilderCache.release(sb2);
        }
        LJI("ECBlender_Error", message);
    }

    public static void LIZIZ(String msg, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            ECExceptionMonitor.LIZIZ("ECBlender_Error", msg, th);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECBlender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[scene:");
        sb.append(LIZIZ);
        sb.append("]logId:");
        sb.append(LIZ);
        sb.append("____");
        sb.append(msg);
        sb.append("____");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        eCLoggerTag.e(StringBuilderCache.release(sb), th);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[scene:");
        sb2.append(LIZIZ);
        sb2.append(']');
        sb2.append(msg);
        sb2.append("____");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb2.append(message2);
        LJI("ECBlender_Error", StringBuilderCache.release(sb2));
    }

    public static void LJ(String msg, String eventName) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            LJI(eventName, msg);
            ECLogService.INSTANCE.tag("ECBlender").i(O.C("[scene:", LIZIZ, "]logId:", LIZ, "____", msg));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.Logger", "i", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.LIZIZ("ECBlender_Error", O.C("[scene:", LIZIZ, "]logger i error"), th);
        }
    }

    public static void LJI(String str, String str2) {
        try {
            ECMonitorService.Companion companion = ECMonitorService.Companion;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("did", (String) LIZJ.getValue());
            jSONObject.put("st", System.currentTimeMillis());
            jSONObject.put("sessionId", LIZ);
            jSONObject.put("desc", str2);
            jSONObject.put("eventName", str);
            jSONObject.put("sceneKey", LIZIZ);
            companion.monitorEvent("blender_main_pipeline_trace", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.Logger", "qualityEventSend", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[scene:");
            sb.append(LIZIZ);
            sb.append("]blender_default_catch");
            ECExceptionMonitor.LIZIZ("ECBlender_Error", StringBuilderCache.release(sb), th);
        }
    }

    public static void LJFF(Map performanceLog, Map map) {
        Intrinsics.checkNotNullParameter(performanceLog, "performanceLog");
        try {
            ECMonitorService.Companion companion = ECMonitorService.Companion;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("did", (String) LIZJ.getValue());
            jSONObject.put("st", System.currentTimeMillis());
            jSONObject.put("sessionId", LIZ);
            jSONObject.put("eventName", "blender_performance");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            for (Map.Entry entry2 : performanceLog.entrySet()) {
                jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
            }
            companion.monitorEvent("blender_performance_timing_info", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.Logger", "performanceEventSend", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[scene:");
            sb.append(LIZIZ);
            sb.append("]blender_default_catch");
            ECExceptionMonitor.LIZIZ("ECBlender_Error", StringBuilderCache.release(sb), th);
        }
    }
}
