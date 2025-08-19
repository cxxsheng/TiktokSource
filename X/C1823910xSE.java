package X;

import com.bytedance.android.xr.business.manager.xr.StateMachine;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0xSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823910xSE {
    public StateMachine LIZ = StateMachine.START;
    public final Set<InterfaceC1824210xSi> LIZIZ = new LinkedHashSet();

    public final void LIZ() {
        int i = C1823940xSH.LIZ[this.LIZ.ordinal()];
        if (i != 3) {
            if (i == 4) {
                LIZJ(StateMachine.ONLY_VIDEO);
                return;
            }
            return;
        }
        LIZJ(StateMachine.IDLE);
    }

    public final void LIZIZ() {
        int i = C1823940xSH.LIZ[this.LIZ.ordinal()];
        if (i != 2) {
            if (i == 4) {
                LIZJ(StateMachine.ONLY_AUDIO);
                return;
            }
            return;
        }
        LIZJ(StateMachine.IDLE);
    }

    public final void LIZJ(StateMachine stateMachine) {
        Iterator<InterfaceC1824210xSi> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this.LIZ, stateMachine);
        }
        this.LIZ = stateMachine;
    }
}
