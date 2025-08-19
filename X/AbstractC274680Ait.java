package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ait, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC274680Ait extends C0BC0<C1161304Zk, C274040Ahr> {
    public final C271890AeO LJI;
    public final FragmentManager LJII;
    public String LJIIIIZZ;

    public final InterfaceC275220Ajl LJII() {
        InterfaceC275220Ajl interfaceC275220Ajl = LJ().LIZJ;
        if (interfaceC275220Ajl != null) {
            return interfaceC275220Ajl.getRealAction();
        }
        return null;
    }

    public final Fragment LJIIIIZZ() {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        C274040Ahr c274040AhrLJ = LJ();
        if (c274040AhrLJ != null && (interfaceC275220Ajl = c274040AhrLJ.LIZJ) != null && (realAction = interfaceC275220Ajl.getRealAction()) != null) {
            return realAction.getFragment();
        }
        return null;
    }

    public final void LJIIIZ(Lifecycle.State state) {
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(state, "state");
        Fragment fragmentLJIIIIZZ = LJIIIIZZ();
        if (fragmentLJIIIIZZ != null && (fragmentManager = this.LJII) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentLJIIIIZZ, state);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    public AbstractC274680Ait(C271890AeO c271890AeO, FragmentManager fragmentManager) {
        this.LJI = c271890AeO;
        this.LJII = fragmentManager;
    }
}
