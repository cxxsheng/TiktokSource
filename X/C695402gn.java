package X;

import android.os.MessageQueue;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.idle.IdleArrayList;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.02gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C695402gn implements MessageQueue.IdleHandler {
    public final boolean LIZ;
    public final IdleArrayList LIZIZ;
    public MessageQueue.IdleHandler[] LIZJ;
    public int LIZLLL;
    public final MessageQueue LJ;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        int i = 0;
        if (this.LIZ) {
            int i2 = this.LIZLLL;
            C667002cD.LIZ().LIZ(i2);
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i3 = 0;
            boolean z = false;
            while (i < i2) {
                MessageQueue.IdleHandler[] idleHandlerArr = this.LIZJ;
                MessageQueue.IdleHandler idleHandler = idleHandlerArr[i];
                idleHandlerArr[i] = null;
                if (i == 0) {
                    LIZ(i, idleHandler);
                } else {
                    if (!z) {
                        if (this.LJ.isIdle()) {
                            LIZ(i, idleHandler);
                        } else {
                            z = true;
                        }
                    }
                    i++;
                }
                i3++;
                i++;
            }
            C667002cD.LIZ().LJ(i2, i3, SystemClock.uptimeMillis() - jUptimeMillis);
            return true;
        }
        int i4 = this.LIZLLL;
        C667002cD.LIZ().LIZ(i4);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        while (i < i4) {
            MessageQueue.IdleHandler[] idleHandlerArr2 = this.LIZJ;
            MessageQueue.IdleHandler idleHandler2 = idleHandlerArr2[i];
            idleHandlerArr2[i] = null;
            LIZ(i, idleHandler2);
            i++;
        }
        C667002cD.LIZ().LJ(i4, i4, SystemClock.uptimeMillis() - jUptimeMillis2);
        return true;
    }

    public final void LIZ(int i, MessageQueue.IdleHandler idleHandler) {
        boolean zQueueIdle;
        C667002cD.LIZ().LJFF();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            zQueueIdle = idleHandler.queueIdle();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.idl1.IdleGroup", "doQueueIdle", "java/lang/Throwable", ProfileManager.VERSION);
            zQueueIdle = false;
        }
        if (!zQueueIdle) {
            synchronized (this.LJ) {
                this.LIZIZ.remove(idleHandler);
            }
        }
        C667002cD.LIZ().LJI(i, idleHandler, SystemClock.uptimeMillis() - jUptimeMillis, zQueueIdle);
    }

    public C695402gn(IdleArrayList idleArrayList, MessageQueue messageQueue, boolean z) {
        this.LIZ = z;
        this.LIZIZ = idleArrayList;
        this.LJ = messageQueue;
    }
}
