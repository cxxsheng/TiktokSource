package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ZG, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19ZG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C19ZE a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.b.u.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L).withEndAction(new Runnable() { // from class: X.19ZI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.a.b.LJJI();
            }
        }).start();
    }

    public C19ZG(C19ZE c19ze) {
        this.a = c19ze;
    }
}
