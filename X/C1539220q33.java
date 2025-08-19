package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539220q33 implements IEvent {
    public final /* synthetic */ boolean LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "H5_visibilityChange";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", this.LIZ);
        return jSONObject;
    }

    public C1539220q33(boolean z) {
        this.LIZ = z;
    }
}
