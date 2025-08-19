package X;

import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20648415kF {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static void LJFF(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZ.put(eventName, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZIZ(int i, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorCode", i);
        ApmAgent.monitorEvent("aweme_qrcode_image_token_recognition", jSONObject2, jSONObject, null);
        Lazy lazy = DebugToastUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前上报的事件是 ");
        sb.append("aweme_qrcode_image_token_recognition");
        sb.append(",状态 ");
        sb.append(i);
        DebugToastUtils.LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LJ(String eventName, JSONObject jSONObject) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            Map<String, Long> map = LIZ;
            Long l = (Long) ((LinkedHashMap) map).get(eventName);
            if (l != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            } else {
                jCurrentTimeMillis = 0;
            }
            map.remove(eventName);
            LIZ(eventName, jCurrentTimeMillis, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha13.mon.sha50", "scrend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String str, long j, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status", 0);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("time_cost", j);
        ApmAgent.monitorEvent(str, jSONObject2, jSONObject3, jSONObject);
        Lazy lazy = DebugToastUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前上报的事件是 ");
        sb.append(str);
        sb.append(",状态 ");
        sb.append(0);
        sb.append(", 耗时");
        sb.append(j);
        sb.append(" ms");
        DebugToastUtils.LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(int i, long j, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str2);
        jSONObject.put("time", j);
        jSONObject.put("scheme_type", i);
        jSONObject.put("share_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_success_rate", jSONObject.put("status", -1), "com.ss.android.ugc.aweme.shareplatform.monitor.ShareMonitor", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareMonitor", "monitorShareFail", "(Ljava/lang/String;Ljava/lang/String;JI)V", "0");
    }

    public static void LIZLLL(int i, long j, String str, String errorCode) throws JSONException {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put("time", j);
        jSONObject.put("scheme_type", i);
        jSONObject.put("share_msg", errorCode);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_success_rate", jSONObject.put("status", 0), "com.ss.android.ugc.aweme.shareplatform.monitor.ShareMonitor", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareMonitor", "monitorShareSuccess", "(Ljava/lang/String;JILjava/lang/String;)V", "0");
    }
}
