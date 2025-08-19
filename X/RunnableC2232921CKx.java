package X;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2232921CKx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ActionBarOverlayLayout a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIJ();
        ActionBarOverlayLayout actionBarOverlayLayout = this.a;
        actionBarOverlayLayout.w = actionBarOverlayLayout.d.animate().translationY(-this.a.d.getHeight()).setListener(this.a.x);
    }

    public RunnableC2232921CKx(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.a = actionBarOverlayLayout;
    }
}
