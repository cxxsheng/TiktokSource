package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395160FUp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", str);
        jSONObject2.put("params", jSONObject);
        EventCenter.enqueueEvent(new Event("mainArch.commonSubscribeNotification", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject2)));
    }

    public static void LIZIZ(Integer num, String str, String exitMethod) throws JSONException {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pop_id", str);
        jSONObject.put("pop_type", num);
        jSONObject.put("exit_method", exitMethod);
        LIZ("subscribe_pop_close", jSONObject);
    }
}
