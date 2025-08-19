package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ZB, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19ZB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ C19Z4 b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.u.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).withEndAction(new C19ZE(this)).start();
    }

    public C19ZB(C19Z4 c19z4, int i) {
        this.b = c19z4;
        this.a = i;
    }
}
