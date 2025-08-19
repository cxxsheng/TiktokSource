package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588810rL2 implements InterfaceC1589230rLi {
    public static final C1588810rL2 LIZ = new C1588810rL2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1589230rLi
    public final void LIZ(AbstractC1587520rIx<?> msg, InterfaceC1588880rL9 config) {
        C1588430rKQ c1588430rKQ;
        AbstractC1588420rKP abstractC1588420rKP;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(config, "config");
        if ((msg instanceof C1588430rKQ) && (c1588430rKQ = (C1588430rKQ) msg) != null && (abstractC1588420rKP = c1588430rKQ.LJJIJIIJI) != null) {
            if (abstractC1588420rKP instanceof AbstractC1586930rI0) {
                AbstractC1586930rI0 abstractC1586930rI0 = (AbstractC1586930rI0) abstractC1588420rKP;
                abstractC1586930rI0.LJIIJJI().LIZ.LIZIZ = C1588470rKU.LIZJ(config, abstractC1586930rI0);
                InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL7LLJJIII = config.LLJJIII();
                if (interfaceC1588860rL7LLJJIII != 0) {
                    interfaceC1588860rL7LLJJIII.LIZLLL(abstractC1588420rKP);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7LLJJIJI = config.LLJJIJI();
        if (interfaceC1588860rL7LLJJIJI == null) {
            return;
        }
        interfaceC1588860rL7LLJJIJI.LIZLLL(msg);
    }
}
