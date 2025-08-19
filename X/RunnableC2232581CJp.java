package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2232581CJp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2232531CJk a;

    @Override // java.lang.Runnable
    public final void run() {
        C1CJ0 c1cj0 = this.a.c;
        if (c1cj0 != null && ViewCompat.isAttachedToWindow(c1cj0) && this.a.c.getCount() > this.a.c.getChildCount()) {
            int childCount = this.a.c.getChildCount();
            C2232531CJk c2232531CJk = this.a;
            if (childCount <= c2232531CJk.f4632m) {
                c2232531CJk.y.setInputMethodMode(2);
                this.a.show();
            }
        }
    }

    public RunnableC2232581CJp(C2232531CJk c2232531CJk) {
        this.a = c2232531CJk;
    }
}
