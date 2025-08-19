package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.0cia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1026810cia implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1026800ciZ a;
    public final /* synthetic */ C1026620ciH b;

    public RunnableC1026810cia(AbstractC1026800ciZ abstractC1026800ciZ, C1026620ciH c1026620ciH) {
        this.a = abstractC1026800ciZ;
        this.b = c1026620ciH;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        Lazy lazy = TabLandGuideStrategy.LIZ;
        Aweme aweme = this.a.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TabLandGuideStrategy.LJIILJJIL(aid)) {
            C1026070chO c1026070chO = AbstractC1026800ciZ.LJFF;
            C1026620ciH c1026620ciH = this.b;
            c1026070chO.getClass();
            AbstractC1026800ciZ.LJI = c1026620ciH;
        }
        this.a.LIZ(this.b);
    }
}
