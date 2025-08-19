package X;

import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC360740DyP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CartFragment a;

    public RunnableC360740DyP(CartFragment cartFragment) {
        this.a = cartFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CartPageCallBackComponent cartPageCallBackComponent;
        C360930Dyi c360930Dyi = null;
        if (this.a.u.get() && ((cartPageCallBackComponent = this.a.getCartPageCallBackComponent()) == null || !cartPageCallBackComponent.LJIIJ)) {
            this.a.getCartVM().bl1("page_back", null, false);
        }
        C360930Dyi c360930Dyi2 = this.a.f;
        if (c360930Dyi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
        } else {
            c360930Dyi = c360930Dyi2;
        }
        Iterator<T> it = c360930Dyi.LIZIZ.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC361020Dyr) it.next()).onResume();
        }
    }
}
