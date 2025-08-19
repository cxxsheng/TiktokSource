package X;

import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.VerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EX4, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EX4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VerticalViewPager a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setScrollState(0);
        this.a.LJIILJJIL();
    }

    public C1EX4(VerticalViewPager verticalViewPager) {
        this.a = verticalViewPager;
    }
}
