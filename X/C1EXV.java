package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.utils.VVPLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1EXV, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXV implements Runnable {
    public CallbackRunnable _d_p;
    public int a;
    public final /* synthetic */ VerticalViewPager b;

    @Override // java.lang.Runnable
    public final void run() {
        VerticalViewPager verticalViewPager = this.b;
        if (verticalViewPager.g != this.a) {
            verticalViewPager.H2 = true;
            Iterator it = ((ArrayList) verticalViewPager.g2).iterator();
            while (it.hasNext()) {
                C1EY0 c1ey0 = (C1EY0) it.next();
                if (VerticalViewPager.LJJIFFI(this.b.g, c1ey0)) {
                    c1ey0.onPageSelected(this.b.g);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end scroll runnable item:");
            sb.append(this.b.g);
            VVPLog.LIZIZ("onPageSelected()", StringBuilderCache.release(sb));
            VerticalViewPager verticalViewPager2 = this.b;
            verticalViewPager2.H2 = false;
            this.a = verticalViewPager2.g;
        }
        this.b.setScrollState(0);
        VerticalViewPager verticalViewPager3 = this.b;
        verticalViewPager3.G3 = true;
        verticalViewPager3.LJJIIZI();
        this.b.G3 = false;
    }

    public C1EXV(VerticalViewPager verticalViewPager) {
        this.b = verticalViewPager;
    }
}
