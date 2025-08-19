package X;

import com.bytedance.android.anniex.container.popup.PopupCloseType;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WFC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WFC implements IEvent {
    public final Object LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "containerShouldClose";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZ;
    }

    public C0WFC(PopupCloseType popupCloseType) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", PopupCloseType.getTag$default(popupCloseType, false, 1, null));
        this.LIZ = jSONObject;
    }
}
