package X;

import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.indicator.MixedProductCardProgressIndicator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0DNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC342430DNu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MixedProductCardProgressIndicator a;

    public RunnableC342430DNu(MixedProductCardProgressIndicator mixedProductCardProgressIndicator) {
        this.a = mixedProductCardProgressIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZ();
        this.a.b.setFillCurrent(false);
    }
}
