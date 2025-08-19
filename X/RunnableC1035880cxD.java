package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0cxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1035880cxD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1035870cxC a;
    public final /* synthetic */ int b;

    public RunnableC1035880cxD(AbstractC1035870cxC abstractC1035870cxC, int i) {
        this.a = abstractC1035870cxC;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getQContext().getUiManager().setVisibility(this.a.U(), this.b);
    }
}
