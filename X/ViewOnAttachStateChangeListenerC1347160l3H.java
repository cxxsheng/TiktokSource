package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.model.SearchChallengeAdData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0l3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnAttachStateChangeListenerC1347160l3H implements View.OnAttachStateChangeListener, Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public SearchChallengeAdData b;
    public boolean c;
    public boolean d;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c) {
            return;
        }
        if (this.b != null) {
            if (ViewUtils.LJII(this.a)) {
                if (!this.d) {
                    this.d = true;
                }
            } else {
                this.d = false;
            }
        }
        TimonTransmit.android_view_View_postDelayed(this.a, this, 500L);
    }

    public ViewOnAttachStateChangeListenerC1347160l3H(View view) {
        this.a = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.c = true;
        this.d = false;
        run();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.c = false;
        this.d = false;
        TimonTransmit.android_view_View_removeCallbacks(this.a, this);
    }
}
