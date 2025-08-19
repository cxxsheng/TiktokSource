package X;

import android.os.MessageQueue;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.0ioL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261020ioL implements MessageQueue.IdleHandler {
    public final MessageQueue.IdleHandler LIZ;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        HashSet<InterfaceC1261030ioM> hashSet = C1260990ioI.LIZIZ;
        if (!hashSet.isEmpty()) {
            Iterator<InterfaceC1261030ioM> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().onIdleHandlerStart();
            }
        }
        boolean zQueueIdle = this.LIZ.queueIdle();
        MessageQueue.IdleHandler idleHandler = this.LIZ;
        HashSet<InterfaceC1261030ioM> hashSet2 = C1260990ioI.LIZIZ;
        if (!hashSet2.isEmpty()) {
            Iterator<InterfaceC1261030ioM> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                it2.next().onIdleHandlerEnd(idleHandler);
            }
        }
        return zQueueIdle;
    }

    public C1261020ioL(MessageQueue.IdleHandler idleHandler) {
        this.LIZ = idleHandler;
    }
}
