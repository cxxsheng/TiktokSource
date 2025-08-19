package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0lai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1367890lai implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1367870lag a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.0lak
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.setVisibility(8);
            }
        }).setDuration(300L).start();
    }

    public RunnableC1367890lai(C1367870lag c1367870lag) {
        this.a = c1367870lag;
    }
}
