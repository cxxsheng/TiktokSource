package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONObject;

/* renamed from: X.0gQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169290gQO implements IEvent {
    public final String LIZ;
    public final JSONObject LIZIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZIZ;
    }

    public C1169290gQO(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
