package X;

import com.bytedance.im.core.model.Message;

/* renamed from: X.0yZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866820yZR extends AbstractC1866800yZP {
    @Override // X.AbstractC1866800yZP
    public final int LIZIZ() {
        return 1;
    }

    @Override // X.AbstractC1866800yZP
    public final Integer LIZ() {
        return 248;
    }

    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        if (message == null || message.getContent() == null) {
            return false;
        }
        return true;
    }
}
