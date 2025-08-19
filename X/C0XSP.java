package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.ss.android.ugc.aweme.sidebar.component.lynxcontainer.BaseSideBarLynxComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XSP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XSP implements IEvent {
    public final /* synthetic */ BaseSideBarLynxComponent LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "updateSideBarCommonData";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.LIZ.B;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        jSONObject.put("sidebar_common_lynx_data", new JSONObject(map));
        return jSONObject;
    }

    public C0XSP(BaseSideBarLynxComponent baseSideBarLynxComponent) {
        this.LIZ = baseSideBarLynxComponent;
    }
}
