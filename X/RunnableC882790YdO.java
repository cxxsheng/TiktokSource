package X;

import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0YdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC882790YdO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Consumer c;
    public final /* synthetic */ C882720YdH d;

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.d.L.f.findViewHolderForAdapterPosition(this.a);
        if (viewHolderFindViewHolderForAdapterPosition == null) {
            int i = this.b;
            if (i < 10) {
                C882720YdH c882720YdH = this.d;
                TimonTransmit.android_view_View_postDelayed(c882720YdH.L.f, new RunnableC882790YdO(c882720YdH, this.a, i + 1, this.c), r4 * 10);
                return;
            }
            return;
        }
        this.c.accept(viewHolderFindViewHolderForAdapterPosition);
    }

    public RunnableC882790YdO(C882720YdH c882720YdH, int i, int i2, Consumer consumer) {
        this.d = c882720YdH;
        this.a = i;
        this.b = i2;
        this.c = consumer;
    }
}
