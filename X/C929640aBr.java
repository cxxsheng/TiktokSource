package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929640aBr implements IPaidLiveTraceMonitor {
    public static InterfaceC929650aBs LIZLLL;
    public static final C929640aBr LIZIZ = new C929640aBr();
    public static String LIZJ = "";
    public static final Map<String, String> LJ = new LinkedHashMap();
    public static final Map<String, String> LJFF = new LinkedHashMap();

    public static String LIZ(InterfaceC929650aBs interfaceC929650aBs) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaidlive: ");
        sb.append(interfaceC929650aBs.LIZJ());
        sb.append(" watchPaidliveStatus: ");
        sb.append(interfaceC929650aBs.LIZIZ());
        sb.append(" ticketId: ");
        sb.append(interfaceC929650aBs.getTicketId());
        sb.append(" isVs: ");
        sb.append(interfaceC929650aBs.LIZ());
        sb.append(" roomId: ");
        sb.append(interfaceC929650aBs.getRoomId());
        sb.append(" episodeId: ");
        interfaceC929650aBs.getEpisodeId();
        sb.append("");
        sb.append(" userId: ");
        sb.append(interfaceC929650aBs.getUserId());
        sb.append(" playerScene: ");
        sb.append(interfaceC929650aBs.H());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(InterfaceC929650aBs categoryGetter) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(categoryGetter, "categoryGetter");
        LIZLLL = categoryGetter;
        if (LJ.isEmpty()) {
            try {
                Field[] declaredFields = IPaidLiveTraceMonitor.SERVICE.class.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                for (Field field : declaredFields) {
                    IPaidLiveTraceMonitor.SCENE scene = (IPaidLiveTraceMonitor.SCENE) field.getAnnotation(IPaidLiveTraceMonitor.SCENE.class);
                    if (scene != null) {
                        Object obj = field.get(IPaidLiveTraceMonitor.SERVICE.Companion);
                        if ((obj instanceof String) && (str2 = (String) obj) != null) {
                            LJ.put(str2, scene.scene());
                        }
                    }
                    IPaidLiveTraceMonitor.PRIORITY priority = (IPaidLiveTraceMonitor.PRIORITY) field.getAnnotation(IPaidLiveTraceMonitor.PRIORITY.class);
                    if (priority != null) {
                        Object obj2 = field.get(IPaidLiveTraceMonitor.SERVICE.Companion);
                        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                            LJFF.put(str, priority.priority());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc2.pai.pai5", "inbusty", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("PaidLiveTraceMonitor", e);
            }
        }
        String str3 = new SimpleDateFormat("SSSssmmHHddMMyyyy", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append((int) (new Random().nextDouble() * 1000000000));
        LIZJ = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor
    public final void trace(@IPaidLiveTraceMonitor.SERVICE String eventType, Map<String, String> categoryMap, Map<String, String> extraParam, String str, String str2) {
        Object objCreateFailure;
        String userId;
        String roomId;
        Long lValueOf;
        String strLIZJ;
        String strLIZIZ;
        String strLIZ;
        Long lValueOf2;
        JSONObject jSONObject;
        String strH = str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(categoryMap, "categoryMap");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        try {
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, "paid_live_user");
            c929660aBtLIZ.LJ = "webcast_server_paid_live_user";
            InterfaceC929650aBs interfaceC929650aBs = LIZLLL;
            String strLIZ2 = null;
            if (interfaceC929650aBs != null) {
                userId = interfaceC929650aBs.getUserId();
            } else {
                userId = null;
            }
            c929660aBtLIZ.LJIIIIZZ = userId;
            InterfaceC929650aBs interfaceC929650aBs2 = LIZLLL;
            if (interfaceC929650aBs2 != null) {
                roomId = interfaceC929650aBs2.getRoomId();
            } else {
                roomId = null;
            }
            c929660aBtLIZ.LJI = roomId;
            c929660aBtLIZ.LIZIZ("android", "event_source");
            InterfaceC929650aBs interfaceC929650aBs3 = LIZLLL;
            if (interfaceC929650aBs3 != null) {
                lValueOf = Long.valueOf(interfaceC929650aBs3.getTicketId());
            } else {
                lValueOf = null;
            }
            c929660aBtLIZ.LIZIZ(String.valueOf(lValueOf), "ticket_id");
            c929660aBtLIZ.LIZJ = LIZJ;
            if (strH == null) {
                InterfaceC929650aBs interfaceC929650aBs4 = LIZLLL;
                if (interfaceC929650aBs4 != null) {
                    strH = interfaceC929650aBs4.H();
                } else {
                    strH = null;
                }
            }
            c929660aBtLIZ.LIZIZ(strH, "paidlive_entry");
            c929660aBtLIZ.LIZIZ(str2, "paid_scene");
            String str3 = (String) ((LinkedHashMap) LJ).get(eventType);
            if (str3 != null && str3.length() != 0) {
                c929660aBtLIZ.LIZIZ(str3, "business_scene");
            }
            String str4 = (String) ((LinkedHashMap) LJFF).get(eventType);
            if (str4 != null && str4.length() != 0) {
                c929660aBtLIZ.LIZIZ(str4, "priority");
            }
            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
            JSONObject jSONObject2 = new JSONObject(categoryMap);
            InterfaceC929650aBs interfaceC929650aBs5 = LIZLLL;
            if (interfaceC929650aBs5 != null) {
                strLIZJ = interfaceC929650aBs5.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!jSONObject2.has("is_paidlive")) {
                jSONObject2.put("is_paidlive", strLIZJ);
            }
            InterfaceC929650aBs interfaceC929650aBs6 = LIZLLL;
            if (interfaceC929650aBs6 != null) {
                strLIZIZ = interfaceC929650aBs6.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!jSONObject2.has("watch_paidlive_status")) {
                jSONObject2.put("watch_paidlive_status", strLIZIZ);
            }
            InterfaceC929650aBs interfaceC929650aBs7 = LIZLLL;
            if (interfaceC929650aBs7 != null) {
                strLIZ = interfaceC929650aBs7.LIZ();
            } else {
                strLIZ = null;
            }
            if (!jSONObject2.has("is_vs")) {
                jSONObject2.put("is_vs", strLIZ);
            }
            if (!jSONObject2.has("is_use_scope")) {
                jSONObject2.put("is_use_scope", "true");
            }
            JSONObject jSONObject3 = new JSONObject();
            InterfaceC929650aBs interfaceC929650aBs8 = LIZLLL;
            if (interfaceC929650aBs8 != null) {
                lValueOf2 = Long.valueOf(interfaceC929650aBs8.getTicketId());
            } else {
                lValueOf2 = null;
            }
            String strValueOf = String.valueOf(lValueOf2);
            if (!jSONObject3.has("ticket_id")) {
                jSONObject3.put("ticket_id", strValueOf);
            }
            if (extraParam.isEmpty()) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : extraParam.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("EventType: ");
            sb.append(eventType);
            sb.append("\n CategoryInfo: ");
            InterfaceC929650aBs interfaceC929650aBs9 = LIZLLL;
            if (interfaceC929650aBs9 != null) {
                strLIZ2 = LIZ(interfaceC929650aBs9);
            }
            sb.append(strLIZ2);
            sb.append(" , categoryMap:");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(categoryMap.entrySet(), null, null, null, 0, null, null, 63, null));
            sb.append(", extra params ");
            sb.append(extraParam);
            ALogger.d("PaidLiveTraceMonitor", sb.toString());
            TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, jSONObject2, jSONObject3, jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.vsc2.pai.pai5", "tra1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("PaidLiveTraceMonitor", thM1869exceptionOrNullimpl);
        }
    }
}
