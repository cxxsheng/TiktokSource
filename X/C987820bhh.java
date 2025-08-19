package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bhh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987820bhh implements IEvent {
    public final JSONObject LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "onSkylightShowChanged";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZ;
    }

    public C987820bhh(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show", z);
        this.LIZ = jSONObject;
    }
}
