package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309601FLv {
    public static final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();

    public static void LIZ(String sceneId, String triggerFrom, C1FME trigger, Map customData) throws JSONException {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(customData, "customData");
        JSONObject jSONObject = new JSONObject(customData);
        jSONObject.put("scene_id", sceneId);
        jSONObject.put("trigger", trigger.getName());
        jSONObject.put("trigger_from", triggerFrom);
        ApmAgent.monitorStatusAndEvent("hpe_happen_error", 0, jSONObject, null, null);
    }

    public static void LIZIZ(String stage, String sceneId, String triggerFrom, C1FME trigger, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (Intrinsics.areEqual(stage, "checkError")) {
            ConcurrentHashSet<String> concurrentHashSet = LIZ;
            if (concurrentHashSet.contains(sceneId)) {
                return;
            } else {
                concurrentHashSet.add(sceneId);
            }
        }
        if (Intrinsics.areEqual(stage, "doRecover")) {
            ConcurrentHashSet<String> concurrentHashSet2 = LIZIZ;
            if (concurrentHashSet2.contains(sceneId)) {
                return;
            } else {
                concurrentHashSet2.add(sceneId);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_id", sceneId);
        jSONObject.put("stage", stage);
        jSONObject.put("trigger", trigger.getName());
        jSONObject.put("trigger_from", triggerFrom);
        jSONObject.put("main_thread", Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cost_time", j);
        ApmAgent.monitorStatusAndEvent("hpe_error_cost_monitor", 0, jSONObject, jSONObject2, null);
    }
}
