package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONObject;

/* renamed from: X.0kNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321390kNi implements IEvent {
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

    public C1321390kNi(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
