package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0x5R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1809780x5R extends ILifecycleObserver {
    public final /* synthetic */ AppbrandLiveWindow a;

    public C1809780x5R(AppbrandLiveWindow appbrandLiveWindow) {
        this.a = appbrandLiveWindow;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
    public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        long j;
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.a.LJ();
            return;
        }
        if (event != Lifecycle.Event.ON_PAUSE && event != Lifecycle.Event.ON_STOP) {
            if (event != Lifecycle.Event.ON_RESUME) {
                return;
            }
            if (this.a.LJJIJIIJI) {
                j = 500;
            } else {
                j = 0;
            }
            BdpPool.postMain(j, new Runnable() { // from class: X.0x5W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.LIZJ();
                }
            });
            return;
        }
        this.a.LJIIJ();
    }
}
