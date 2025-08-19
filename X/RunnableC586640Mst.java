package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Mst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC586640Mst implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECMallFeed a;
    public final /* synthetic */ ECHybridListVO b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;

    public RunnableC586640Mst(ECMallFeed eCMallFeed, ECHybridListVO eCHybridListVO, int i, boolean z, boolean z2, String str, boolean z3) {
        this.a = eCMallFeed;
        this.b = eCHybridListVO;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ECMallFeed eCMallFeed = this.a;
        if (eCMallFeed.LJJIJIL) {
            eCMallFeed.LJJJLL(this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }
}
