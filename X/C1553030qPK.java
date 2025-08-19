package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;

/* renamed from: X.0qPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553030qPK implements IEvent {
    public final Object LIZ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return "WebViewLynxButtonDataUpdate";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZ;
    }

    public C1553030qPK(Object obj) {
        this.LIZ = obj;
    }
}
