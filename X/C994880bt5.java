package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONObject;

/* renamed from: X.0bt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994880bt5 implements IEvent {
    public final JSONObject LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "nearbyCommonDialogSwitchStyle";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZ;
    }

    public C994880bt5(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
