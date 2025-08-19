package X;

import com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EXB, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VerticalViewPager a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setScrollState(0);
        this.a.LJIILJJIL();
    }

    public C1EXB(VerticalViewPager verticalViewPager) {
        this.a = verticalViewPager;
    }
}
