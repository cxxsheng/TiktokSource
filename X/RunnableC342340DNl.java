package X;

import com.bytedance.android.shopping.inflow.cardui.product.header.ProductCardHeader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0DNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC342340DNl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ProductCardHeader a;

    public RunnableC342340DNl(ProductCardHeader productCardHeader) {
        this.a = productCardHeader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e.LIZIZ();
        this.a.d.setFillCurrent(false);
    }
}
