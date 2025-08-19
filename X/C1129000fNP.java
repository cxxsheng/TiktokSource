package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129000fNP {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("ug_pendant", ProfileManager.VERSION);
            linkedHashMap.put("old_pendant_state", String.valueOf(FloatLayerScheduler.n));
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.ev.pen4", "gbasj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return linkedHashMap;
        }
    }

    public static Map LIZJ(InterfaceC1129060fNV interfaceC1129060fNV) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1129060fNV != null) {
            try {
                linkedHashMap.put("pendant_name", interfaceC1129060fNV.getName());
                interfaceC1129060fNV.getType();
                linkedHashMap.put("pendant_type", "pendant");
                interfaceC1129060fNV.getExtra();
                return linkedHashMap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.ev.pen4", "gflj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return linkedHashMap;
    }

    public static Map LIZIZ(InterfaceC1128610fMm interfaceC1128610fMm) {
        String scheduleType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1128610fMm != null) {
            try {
                linkedHashMap.put("current_scene", String.valueOf(interfaceC1128610fMm.LIZIZ()));
                if (Intrinsics.areEqual(interfaceC1128610fMm.getScheduleType(), "Trigger")) {
                    C1127740fLN c1127740fLNLIZ = interfaceC1128610fMm.LIZ();
                    if (c1127740fLNLIZ == null || (scheduleType = c1127740fLNLIZ.LIZ) == null) {
                        scheduleType = "";
                    }
                } else {
                    scheduleType = interfaceC1128610fMm.getScheduleType();
                }
                linkedHashMap.put("trigger_reason", scheduleType);
                linkedHashMap.put("last_scene", String.valueOf(interfaceC1128610fMm.LIZJ()));
                return linkedHashMap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.ev.pen4", "gcon5j", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return linkedHashMap;
    }

    public static Map LIZLLL(C1128120fLz c1128120fLz) {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("current_width", String.valueOf(c1128120fLz.LIZIZ.getWidth()));
            linkedHashMap.put("current_height", String.valueOf(c1128120fLz.LIZIZ.getHeight()));
            if (c1128120fLz.LIZIZ.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            linkedHashMap.put("is_visible", String.valueOf(z));
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.ev.pen4", "gflvj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return linkedHashMap;
        }
    }

    public static void LJ(String errorMessage, String errorContent) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorContent, "errorContent");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        jSONObject.put("error_content", errorContent);
        jSONObject.put(Constants.APP_ID, AppContextManager.INSTANCE.getAppId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report2Slardar:");
        sb.append(jSONObject);
        ALog.i("PendantMobHelper", StringBuilderCache.release(sb));
        ApmAgent.monitorEvent("ug_pendant_error", jSONObject, null, null);
        C1158550g94.LIZ("ug_pendant_error", jSONObject, "769", 10);
    }

    public static void LJFF(InterfaceC1128610fMm interfaceC1128610fMm, InterfaceC1129050fNU floatLayerExecutor, int i) {
        Intrinsics.checkNotNullParameter(floatLayerExecutor, "floatLayerExecutor");
        Map mapLIZ = LIZ();
        mapLIZ.putAll(LIZJ(floatLayerExecutor.getConfig()));
        mapLIZ.putAll(LIZIZ(interfaceC1128610fMm));
        mapLIZ.put("hide_type", String.valueOf(i));
        C1121410fBA.LIZ("ug_pendant_hide", mapLIZ);
    }
}
