package X;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2232931CKy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ActionBarOverlayLayout a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIJ();
        ActionBarOverlayLayout actionBarOverlayLayout = this.a;
        actionBarOverlayLayout.w = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(this.a.x);
    }

    public RunnableC2232931CKy(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.a = actionBarOverlayLayout;
    }
}
