package X;

import X.AbstractC1614720s0p;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1614940s1B<INTENT, STATE extends AbstractC1614720s0p> implements InterfaceC1615150s1W<INTENT, STATE> {
    public InterfaceC1615120s1T<? extends C1627510sLS> LIZ;
    public DataCenter LIZIZ;
    public InterfaceC1615110s1S<INTENT, STATE> LIZJ;

    public final void LIZIZ(AbstractC1614710s0o state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC1615110s1S<INTENT, STATE> interfaceC1615110s1S = this.LIZJ;
        if (interfaceC1615110s1S != null) {
            interfaceC1615110s1S.LIZ(state);
        }
    }
}
