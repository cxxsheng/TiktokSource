package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0d9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043800d9z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str) throws JSONException {
        LIZIZ(String.valueOf(i), str);
    }

    public static void LIZIZ(String str, String str2) throws JSONException {
        if (str2 == null || str == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "commentAttitude");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("action", str);
        jSONObject2.put("commentID", str2);
        jSONObject.put("extraParams", jSONObject2);
        EventCenter.enqueueEvent(new Event("commentPanelJSBEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
