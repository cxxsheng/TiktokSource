package X;

import android.view.View;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Xjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC861280Xjn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ C861260Xjl b;

    public RunnableC861280Xjn(View view, C861260Xjl c861260Xjl) {
        this.a = view;
        this.b = c861260Xjl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a;
        C861260Xjl c861260Xjl = this.b;
        view.removeOnAttachStateChangeListener(c861260Xjl.LJ);
        view.addOnAttachStateChangeListener(c861260Xjl.LJ);
        if (view.isAttachedToWindow()) {
            EventBusWrapper.register(c861260Xjl);
        }
    }
}
