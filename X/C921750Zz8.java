package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921750Zz8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String eventName, Aweme aweme, JSONObject jSONObject) {
        String str;
        Map<String, String> map;
        Map map2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C921740Zz7 c921740Zz7LIZJ = LivePreviewTraceData.LIZJ(aweme, null, null, 6);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (c921740Zz7LIZJ == null || (str = c921740Zz7LIZJ.LIZ) == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("enter_from_merge", str);
        JSONObject jSONObject2 = new JSONObject();
        if (c921740Zz7LIZJ != null) {
            map = c921740Zz7LIZJ.LIZIZ;
        } else {
            map = null;
        }
        C01Z0.LIZ(map, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        if (c921740Zz7LIZJ != null) {
            map2 = MapsKt__MapsKt.toMap(c921740Zz7LIZJ.LIZJ);
        } else {
            map2 = null;
        }
        C01Z0.LIZ(map2, jSONObject3);
        jSONObject2.put("behavior", jSONObject3);
        LIZ(eventName, jSONObjectPut, null, jSONObject2);
    }

    public static void LIZ(String eventName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("tag", "ttlive_sdk");
            jSONObject4.put("ttlive_sdk_version", String.valueOf(C468020IGv.LIZ));
            if (jSONObject3 != null) {
                jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mon.liv637", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
            C1EWD.LIZJ(6, "LivePreviewSlardarMonitor", e.getMessage());
        }
        ApmAgent.monitorEvent(eventName, jSONObject, jSONObject2, jSONObject4);
    }
}
