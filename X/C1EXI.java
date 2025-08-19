package X;

import com.bytedance.android.livelite.LiveVerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EXI, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveVerticalViewPager a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setScrollState(0);
        this.a.LJIILJJIL();
    }

    public C1EXI(LiveVerticalViewPager liveVerticalViewPager) {
        this.a = liveVerticalViewPager;
    }
}
