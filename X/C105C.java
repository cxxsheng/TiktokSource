package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.105C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105C implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ int b;

    public C105C(RecyclerView recyclerView, int i) {
        this.a = recyclerView;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.scrollToPosition(this.b);
    }
}
