package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0CwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC333970CwK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C333930CwG a;

    public RunnableC333970CwK(C333930CwG c333930CwG) {
        this.a = c333930CwG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C333930CwG c333930CwG = this.a;
        c333930CwG.LJ = null;
        for (ViewGroup viewGroup : c333930CwG.LIZ.LIZLLL) {
            if (viewGroup != null && viewGroup.getChildCount() > 0 && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
            }
        }
        this.a.LIZ.LIZ(true);
    }
}
