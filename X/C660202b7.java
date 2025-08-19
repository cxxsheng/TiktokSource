package X;

import com.bytedance.qmi.handler.monitor.IMonitor;

/* renamed from: X.02b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C660202b7 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IMonitor LJ;

    public final boolean LIZ(int i) {
        if ((this.LIZJ & i) == i) {
            return true;
        }
        return false;
    }

    public C660202b7(C660302b8 c660302b8) {
        this.LIZ = c660302b8.LIZ;
        this.LIZIZ = c660302b8.LIZIZ;
        this.LIZJ = c660302b8.LIZJ;
        this.LIZLLL = c660302b8.LIZLLL;
        this.LJ = c660302b8.LJ;
    }
}
