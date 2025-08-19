package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1056, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1056 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecyclerView.Adapter a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.notifyDataSetChanged();
    }

    public AnonymousClass1056(RecyclerView.Adapter adapter) {
        this.a = adapter;
    }
}
