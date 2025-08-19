package X;

import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0BPV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BPV implements Runnable {
    public CallbackRunnable _d_p;
    public long a;
    public final /* synthetic */ ProductCardAbilityComment b;

    @Override // java.lang.Runnable
    public final void run() {
        ProductCardAbilityComment productCardAbilityComment = this.b;
        long j = this.a;
        productCardAbilityComment.getClass();
        String strLIZJ = ProductCardAbilityComment.LIZJ(j);
        if (strLIZJ != null) {
            productCardAbilityComment.b.setText(strLIZJ);
        }
    }

    public C0BPV(ProductCardAbilityComment productCardAbilityComment) {
        this.b = productCardAbilityComment;
    }
}
