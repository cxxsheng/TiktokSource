package X;

import android.os.MessageQueue;

/* renamed from: X.1F6M, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6M implements MessageQueue.IdleHandler {
    public final MessageQueue LIZ;
    public volatile boolean LIZIZ;
    public final /* synthetic */ C1F6L LIZJ;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        this.LIZJ.LJI();
        this.LIZIZ = C1F6L.f;
        return C1F6L.f;
    }

    public C1F6M(C1F6L c1f6l, MessageQueue messageQueue) {
        this.LIZJ = c1f6l;
        this.LIZ = messageQueue;
    }
}
