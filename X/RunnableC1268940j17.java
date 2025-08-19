package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0j17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1268940j17 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ VerticalViewPager f;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        this.f.LJJIJLIJ(this.a, this.c, this.b, this.d, this.e);
    }

    public RunnableC1268940j17(VerticalViewPager verticalViewPager, int i, boolean z, int i2, boolean z2, boolean z3) {
        this.f = verticalViewPager;
        this.a = i;
        this.b = z;
        this.c = i2;
        this.d = z2;
        this.e = z3;
    }
}
