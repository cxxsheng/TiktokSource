package X;

import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NE0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NE0 implements Runnable {
    public static final C0NE0 a = new C0NE0();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        EventBusWrapper.post(new ProductDetailHalfPageCloseEvent("top_mall"));
    }
}
