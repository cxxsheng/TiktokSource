package X;

import com.bytedance.android.ec.core.apt.APTNodeType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ceh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323040Ceh extends C0CSK {
    public C323040Ceh() {
        this("", null);
    }

    public C323040Ceh(String eventName, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        APTNodeType.EVENT.getValue();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event_name", eventName);
        jSONObject2.put("event_params", jSONObject);
    }
}
