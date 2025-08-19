package X;

import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Mya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC590170Mya implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECHybridRecyclerView a;
    public final /* synthetic */ BaseViewHolder b;

    public RunnableC590170Mya(ECHybridRecyclerView eCHybridRecyclerView, BaseViewHolder baseViewHolder) {
        this.a = eCHybridRecyclerView;
        this.b = baseViewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJJJJJ(this.b);
    }
}
