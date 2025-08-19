package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0sJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1626110sJC implements InterfaceC1626180sJJ {
    public final DataCenter LIZ;
    public final List<InterfaceC1626220sJN> LIZIZ = new ArrayList();
    public InterfaceC1626270sJS LIZJ;

    public final void LIZJ() {
        for (InterfaceC1626220sJN interfaceC1626220sJN : LIZIZ()) {
            interfaceC1626220sJN.LIZIZ(this);
            interfaceC1626220sJN.startObserve();
        }
    }

    @Override // X.InterfaceC1626180sJJ
    public final void reset() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1626220sJN) it.next()).reset();
        }
    }

    @Override // X.InterfaceC1626180sJJ
    public final void LIZ(Integer num) {
        InterfaceC1626270sJS interfaceC1626270sJS = this.LIZJ;
        if (interfaceC1626270sJS != null) {
            interfaceC1626270sJS.LIZ(num);
        }
    }

    public AbstractC1626110sJC(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }
}
