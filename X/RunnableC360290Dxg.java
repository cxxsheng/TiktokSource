package X;

import com.bytedance.android.shopping.new_cart.widgets.ECCartErrorView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Dxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC360290Dxg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECCartErrorView a;

    public RunnableC360290Dxg(ECCartErrorView eCCartErrorView) {
        this.a = eCCartErrorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.a.d;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.setOuterHeight(cartLinkedScrollViewV2.getHeight());
        }
        this.a.setVisibility(8);
    }
}
