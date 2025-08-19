package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979320bTz {
    public static final C979320bTz LIZ = new C979320bTz();

    public static void LIZ(C979330bU0 c979330bU0, JSONObject jSONObject) {
        String taskId;
        C781202ud c781202udLIZ;
        List<C979350bU2> listLIZ;
        AtomicTaskStruct atomicTaskStructLIZIZ;
        if (c979330bU0 != null && (atomicTaskStructLIZIZ = c979330bU0.LIZIZ()) != null) {
            taskId = atomicTaskStructLIZIZ.getTaskId();
        } else {
            taskId = null;
        }
        if (Intrinsics.areEqual(taskId, AtomicTaskProvider.grouponSearchRefreshTask.getTaskId()) && c979330bU0 != null && (c781202udLIZ = c979330bU0.LIZ()) != null && (listLIZ = c781202udLIZ.LIZ()) != null) {
            for (C979350bU2 c979350bU2 : listLIZ) {
                if (TextUtils.equals(c979350bU2.LIZ(), "refresh_search_type") && c979350bU2.LIZLLL() != null) {
                    try {
                        Result.m1866constructorimpl(jSONObject.put(Scene.SCENE_SERVICE, c979350bU2.LIZLLL()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.mob.gro11", "abusp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    public static void LIZIZ(String scene, String str) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.mob.gro11", "mgrea8d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = new JSONObject();
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("data", objCreateFailure), TuplesKt.to(Scene.SCENE_SERVICE, scene));
            LIZ.getClass();
            LIZJ("get_realtime_data", null, mapMapOf);
            return;
        }
        Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene));
        LIZ.getClass();
        LIZJ("get_realtime_data", null, mapMapOf2);
    }

    public static void LIZJ(String str, C979330bU0 c979330bU0, Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            LIZ(c979330bU0, jSONObject);
            jSONObject.put("type", str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put(entry.getKey().toString(), entry.getValue());
                }
            }
            C1002310c54.LIZLLL("life_intelligent_strategy_monitor_event", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.ta.mob.gro11", "senseareftam", "java/lang/Exception", ProfileManager.VERSION);
            String error = String.valueOf(e.getMessage());
            Intrinsics.checkNotNullParameter(error, "error");
            LIZJ("message_native_parse_error", c979330bU0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_msg", error)));
        }
    }
}
