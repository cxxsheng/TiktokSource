package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Dy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC360500Dy1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecyclerView a;

    public RunnableC360500Dy1(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if (adapter != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0) {
                RecyclerView recyclerView = this.a;
                numValueOf.intValue();
                recyclerView.scrollToPosition(0);
            }
        }
    }
}
