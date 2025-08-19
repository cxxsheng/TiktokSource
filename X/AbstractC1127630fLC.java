package X;

import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant.config.PendantType;

/* renamed from: X.0fLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1127630fLC extends AbstractC1127610fLA implements InterfaceC1128430fMU {
    public final PendantState LIZIZ = PendantState.COUNT_DOWN;
    public final PendantType LIZJ = PendantType.NONE;

    @Override // X.InterfaceC1128430fMU
    public final void LIZLLL() {
    }

    public PendantType getPendantType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1128430fMU
    public final PendantState getState() {
        return this.LIZIZ;
    }
}
