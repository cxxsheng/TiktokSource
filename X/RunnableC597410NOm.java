package X;

import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC597410NOm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WindowTypeSeparatedAdapter a;
    public final /* synthetic */ ECLynxCardEvent b;
    public final /* synthetic */ C0NPE c;

    public RunnableC597410NOm(WindowTypeSeparatedAdapter windowTypeSeparatedAdapter, ECLynxCardEvent eCLynxCardEvent, C0NPE c0npe) {
        this.a = windowTypeSeparatedAdapter;
        this.b = eCLynxCardEvent;
        this.c = c0npe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC597440NOp abstractC597440NOp = this.a.r.get(this.b);
        if (abstractC597440NOp != null) {
            C0NPE c0npe = this.c;
            WindowTypeSeparatedAdapter windowTypeSeparatedAdapter = this.a;
            abstractC597440NOp.LIZ(c0npe, windowTypeSeparatedAdapter.l, windowTypeSeparatedAdapter);
        }
    }
}
