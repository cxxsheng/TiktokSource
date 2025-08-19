package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0vjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757560vjD {
    public static volatile C1757560vjD LJ;
    public HandlerC1757280vil LIZJ;
    public final List<C1757570vjE> LIZ = new ArrayList();
    public int LIZIZ = 0;
    public boolean LIZLLL = false;

    public static C1757560vjD LIZ() {
        if (LJ == null) {
            synchronized (C1757560vjD.class) {
                if (LJ == null) {
                    LJ = new C1757560vjD();
                }
            }
        }
        return LJ;
    }

    public final void LIZIZ(C1757570vjE c1757570vjE) {
        synchronized (this.LIZ) {
            if (!((ArrayList) this.LIZ).contains(c1757570vjE)) {
                ((ArrayList) this.LIZ).add(c1757570vjE);
            }
        }
    }

    public final void LIZJ(C1757570vjE c1757570vjE) {
        synchronized (this.LIZ) {
            if (((ArrayList) this.LIZ).contains(c1757570vjE)) {
                ((ArrayList) this.LIZ).remove(c1757570vjE);
            }
        }
    }

    public final void LIZLLL(int i) {
        this.LIZIZ = i | this.LIZIZ;
        HandlerC1757280vil handlerC1757280vil = this.LIZJ;
        if (handlerC1757280vil != null) {
            if (QmiHandler.hasMessages2(handlerC1757280vil, 1)) {
                QmiHandler.removeMessages2(this.LIZJ, 1);
            }
            sendEmptyMessageDelayed(1, 1000L);
        }
    }
}
