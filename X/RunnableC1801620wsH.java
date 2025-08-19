package X;

import android.widget.Button;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1801620wsH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Button a;
    public final /* synthetic */ C1801440wrz b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setStateListAnimator(null);
        C1801430wry.LIZIZ(this.a, this.b);
        this.a.setText(this.b.a);
        this.a.setAllCaps(false);
    }

    public RunnableC1801620wsH(Button button, C1801440wrz c1801440wrz) {
        this.a = button;
        this.b = c1801440wrz;
    }
}
