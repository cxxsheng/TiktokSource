package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0x0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1806920x0p extends ILifecycleObserver {
    public final /* synthetic */ AbstractC1806690x0S a;

    public C1806920x0p(AbstractC1806690x0S abstractC1806690x0S) {
        this.a = abstractC1806690x0S;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
    public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            AbstractC1806690x0S abstractC1806690x0S = this.a;
            abstractC1806690x0S.LJ = true;
            if (abstractC1806690x0S.LJFF && abstractC1806690x0S.LJIILJJIL != null) {
                abstractC1806690x0S.LJFF = false;
                BdpPool.postMain(200L, new Runnable() { // from class: X.0x10
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        AbstractC1806690x0S abstractC1806690x0S2 = this.a.a;
                        abstractC1806690x0S2.LJII(abstractC1806690x0S2.LJIILJJIL, false);
                    }
                });
                return;
            }
            return;
        }
        this.a.LJ = false;
    }
}
