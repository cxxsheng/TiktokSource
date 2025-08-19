package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332540kfh {
    public final RecyclerView LIZ;
    public final C1332570kfk LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = this.LIZ.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, i));
            if (childViewHolder.getItemViewType() == 0) {
                InterfaceC1332560kfj interfaceC1332560kfj = (InterfaceC1332560kfj) childViewHolder;
                interfaceC1332560kfj.setUserVisibleHint(false);
                interfaceC1332560kfj.LJJLJ();
            }
        }
    }

    public C1332540kfh(RecyclerView recyclerView, C1332570kfk c1332570kfk) {
        this.LIZIZ = c1332570kfk;
        this.LIZ = recyclerView;
    }

    public final void LIZ(final boolean z, boolean z2) {
        int i;
        Runnable runnable = new Runnable() { // from class: X.0kfi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1332540kfh c1332540kfh = this.b;
                if (c1332540kfh.LIZIZ != null && c1332540kfh.LIZ != null) {
                    if (z && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                        return;
                    }
                    C1332540kfh c1332540kfh2 = this.b;
                    c1332540kfh2.LIZIZ.LLJJJIL(c1332540kfh2.LIZ, z);
                }
            }
        };
        if (z2) {
            i = 100;
        } else {
            i = 0;
        }
        Worker.postMain(runnable, i);
    }
}
