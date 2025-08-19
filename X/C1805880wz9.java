package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0wz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805880wz9 extends ILifecycleObserver {
    public final /* synthetic */ AbstractC1805820wz3 a;

    public C1805880wz9(C1805830wz4 c1805830wz4) {
        this.a = c1805830wz4;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
    public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            AbstractC1805820wz3 abstractC1805820wz3 = this.a;
            abstractC1805820wz3.LJ = true;
            if (abstractC1805820wz3.LJFF && abstractC1805820wz3.LJIILJJIL != null) {
                abstractC1805820wz3.LJFF = false;
                BdpPool.postMain(200L, new Runnable() { // from class: X.0wzS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        AbstractC1805820wz3 abstractC1805820wz32 = this.a.a;
                        abstractC1805820wz32.LJIIIIZZ(abstractC1805820wz32.LJIILJJIL);
                    }
                });
                return;
            }
            return;
        }
        this.a.LJ = false;
    }
}
