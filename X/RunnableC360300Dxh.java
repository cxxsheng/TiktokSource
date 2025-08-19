package X;

import android.view.View;
import android.view.ViewStub;
import com.bytedance.android.shopping.new_cart.widgets.ECCartErrorView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Dxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC360300Dxh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C360270Dxe a;

    public RunnableC360300Dxh(C360270Dxe c360270Dxe) {
        this.a = c360270Dxe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewInflate;
        C360270Dxe c360270Dxe = this.a;
        ViewStub viewStub = c360270Dxe.LIZIZ;
        ECCartErrorView eCCartErrorView = null;
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        if (viewInflate instanceof ECCartErrorView) {
            eCCartErrorView = (ECCartErrorView) viewInflate;
        }
        c360270Dxe.LIZJ = eCCartErrorView;
    }
}
