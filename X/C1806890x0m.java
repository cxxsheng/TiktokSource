package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0x0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1806890x0m extends ILifecycleObserver {
    public final /* synthetic */ ApiShareBaseCtrl a;

    public C1806890x0m(C1806670x0Q c1806670x0Q) {
        this.a = c1806670x0Q;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
    public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            ApiShareBaseCtrl apiShareBaseCtrl = this.a;
            apiShareBaseCtrl.LJ = true;
            if (apiShareBaseCtrl.LJFF && apiShareBaseCtrl.LJIILJJIL != null) {
                apiShareBaseCtrl.LJFF = false;
                BdpPool.postMain(200L, new Runnable() { // from class: X.0x0y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        ApiShareBaseCtrl apiShareBaseCtrl2 = this.a.a;
                        apiShareBaseCtrl2.LJI(apiShareBaseCtrl2.LJIILJJIL, false);
                    }
                });
                return;
            }
            return;
        }
        this.a.LJ = false;
    }
}
