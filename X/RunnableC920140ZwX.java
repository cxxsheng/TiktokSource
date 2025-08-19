package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC920140ZwX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseCommonLiveViewHolder a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ View c;

    public RunnableC920140ZwX(BaseCommonLiveViewHolder baseCommonLiveViewHolder, Runnable runnable, View view) {
        this.a = baseCommonLiveViewHolder;
        this.b = runnable;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C920120ZwV c920120ZwV;
        TransmitHandler transmitHandler;
        if (ViewUtils.LJII(this.a.a)) {
            this.b.run();
            return;
        }
        BaseCommonLiveViewHolder baseCommonLiveViewHolder = this.a;
        View view = this.c;
        Runnable runnable = this.b;
        baseCommonLiveViewHolder.getClass();
        if (ViewUtils.LJII(view) || (c920120ZwV = baseCommonLiveViewHolder.j) == null || (transmitHandler = c920120ZwV.f7904X) == null) {
            return;
        }
        transmitHandler.postDelayed(new RunnableC920140ZwX(baseCommonLiveViewHolder, runnable, view), 200L);
    }
}
