package X;

import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NEZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NEZ {
    public static final C0NEZ LIZ = new C0NEZ();
    public static final C0NEY LIZIZ = new JsEventSubscriber() { // from class: X.0NEY
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Map<String, Object> map;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            String eventName = jsEvent.getEventName();
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                map = params.toMap();
            } else {
                map = null;
            }
            try {
                C0NEZ c0nez = C0NEZ.LIZ;
                JSONObject jSONObject = new JSONObject(map);
                c0nez.getClass();
                C0NEZ.LIZ(eventName, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sea.SearchMallManager$pitaSingleFeature$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject singleDictFeatureSync;
        if (str == null) {
            return;
        }
        String strOptString = jSONObject.optString("groupName");
        String strOptString2 = jSONObject.optString("featureName");
        InterfaceC594690NEa eCClientAIService = C1027220cjF.LIZIZ().getECClientAIService();
        Map<String, Object> map = null;
        if (eCClientAIService != null) {
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString);
            singleDictFeatureSync = eCClientAIService.getSingleDictFeatureSync(strOptString2, strOptString, jSONObject);
        } else {
            singleDictFeatureSync = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (singleDictFeatureSync != null) {
            map = JsonExtKt.toMap(singleDictFeatureSync);
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.event.postPitayaSingleFeature", "", map, true, false));
    }
}
