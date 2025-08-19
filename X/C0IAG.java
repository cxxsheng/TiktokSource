package X;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0IAG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAG {
    public final Object LIZ = new Object();
    public volatile boolean LIZIZ = false;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final ThreadLocal<Boolean> LIZLLL = new ThreadLocal<>();
    public volatile boolean LJ = false;
    public volatile boolean LJFF = false;

    public final void LIZ(boolean z) {
        if (z) {
            this.LIZLLL.set(Boolean.valueOf(z));
        } else {
            this.LIZLLL.remove();
        }
    }

    public final void LIZIZ(boolean z) {
        this.LJFF = z;
        if (z) {
            this.LIZLLL.set(Boolean.valueOf(z));
            return;
        }
        this.LIZLLL.remove();
        this.LJ = true;
        C0I9Q.LIZ("tryWaitingForInstallFinishWithOldWay finish because request finished");
    }

    public final void LIZJ(Integer num) {
        if (this.LIZJ.compareAndSet(false, true)) {
            C0I9Q.LIZ("start register install event");
            String strValueOf = String.valueOf(num);
            C466290IAe c466290IAe = C0IAF.LIZ;
            C466190I9u c466190I9uLJI = C466190I9u.LJI(strValueOf);
            c466190I9uLJI.LIZIZ(false, new InterfaceC466540IBd() { // from class: X.0IBD
                @Override // X.InterfaceC466540IBd
                public final void LIZ(C466030I9e c466030I9e) {
                    C0IAG c0iag = this.LIZ;
                    synchronized (c0iag.LIZ) {
                        c0iag.LIZIZ = true;
                        c0iag.LIZ.notifyAll();
                    }
                }
            });
            C466030I9e c466030I9eLJFF = c466190I9uLJI.LJFF();
            if (c466030I9eLJFF != null && !TextUtils.isEmpty(c466030I9eLJFF.a) && !TextUtils.isEmpty(c466030I9eLJFF.b)) {
                synchronized (this.LIZ) {
                    this.LIZIZ = true;
                    this.LIZ.notifyAll();
                }
            }
        }
    }
}
