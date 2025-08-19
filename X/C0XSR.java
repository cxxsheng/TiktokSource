package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.ss.android.ugc.aweme.sidebar.component.lynxcontainer.BaseSideBarLynxComponent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XSR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XSR implements IEvent {
    public final Object LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "viewAppeared";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZ;
    }

    public C0XSR(BaseSideBarLynxComponent baseSideBarLynxComponent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isViewFirstAppeared", baseSideBarLynxComponent.H);
        this.LIZ = jSONObject;
    }
}
