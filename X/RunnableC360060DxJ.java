package X;

import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0DxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC360060DxJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CartLinkedScrollViewV2 a;

    public RunnableC360060DxJ(CartLinkedScrollViewV2 cartLinkedScrollViewV2) {
        this.a = cartLinkedScrollViewV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.canScrollVertically(-1) && !this.a.p.canScrollVertically(-1)) {
            CartBackToTopBtnManageComponent cartBackToTopBtnManageComponent = this.a.getCartBackToTopBtnManageComponent();
            if (cartBackToTopBtnManageComponent != null) {
                cartBackToTopBtnManageComponent.LJIIL(false);
                return;
            }
            return;
        }
        CartBackToTopBtnManageComponent cartBackToTopBtnManageComponent2 = this.a.getCartBackToTopBtnManageComponent();
        if (cartBackToTopBtnManageComponent2 == null) {
            return;
        }
        cartBackToTopBtnManageComponent2.LJIIL(true);
    }
}
