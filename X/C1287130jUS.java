package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jUS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287130jUS {
    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i, boolean z) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (C1285970jSa.LIZLLL(serviceName)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("status_tea", i);
            LIZ(jSONObject4, jSONObject);
            LIZ(jSONObject4, jSONObject2);
            LIZ(jSONObject4, jSONObject3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(serviceName, jSONObject4, "com.ss.android.ugc.aweme.common.SampledMobClickHelper", "com.ss.android.ugc.aweme.common.SampledMobClickHelper", "report", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;ZI)V", ProfileManager.VERSION);
            if (z) {
                C1285320jRX c1285320jRX = new C1285320jRX();
                c1285320jRX.LIZ = serviceName;
                c1285320jRX.LIZJ = jSONObject;
                c1285320jRX.LIZLLL = jSONObject2;
                c1285320jRX.LJ = jSONObject3;
                c1285320jRX.LIZIZ = i;
                ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
            }
        }
    }
}
