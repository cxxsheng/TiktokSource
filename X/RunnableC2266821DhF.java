package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1DhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2266821DhF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC282640Avj a;
    public final /* synthetic */ C2266681Dh1 b;

    public RunnableC2266821DhF(InterfaceC282640Avj interfaceC282640Avj, C2266681Dh1 c2266681Dh1) {
        this.a = interfaceC282640Avj;
        this.b = c2266681Dh1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC282640Avj realAction;
        Bundle arguments;
        C1161404Zl c1161404Zl;
        Fragment fragment;
        InterfaceC282640Avj interfaceC282640Avj = this.a;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
            C1161304Zk c1161304ZkLJI = this.b.LJI();
            if ((c1161304ZkLJI instanceof C1161404Zl) && (c1161404Zl = (C1161404Zl) c1161304ZkLJI) != null && (fragment = c1161404Zl.LJIJJ) != null) {
                arguments = fragment.getArguments();
            } else {
                arguments = null;
            }
            realAction.G6(arguments, null);
        }
    }
}
