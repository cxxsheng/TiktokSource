package X;

import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1E9I, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E9I implements Animation.AnimationListener {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ Fragment b;
    public final /* synthetic */ C1EA6 c;
    public final /* synthetic */ C567980M9h d;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1E9H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                if (this.a.b.getAnimatingAway() != null) {
                    this.a.b.setAnimatingAway(null);
                    C1E9I c1e9i = this.a;
                    C1EA6 c1ea6 = c1e9i.c;
                    Fragment fragment = c1e9i.b;
                    C567980M9h c567980M9h = c1e9i.d;
                    C1EA5 c1ea5 = (C1EA5) c1ea6;
                    c1ea5.getClass();
                    if (!c567980M9h.LIZIZ()) {
                        c1ea5.LIZ.removeCancellationSignal(fragment, c567980M9h);
                    }
                }
            }
        });
    }

    public C1E9I(ViewGroup viewGroup, Fragment fragment, C1EA5 c1ea5, C567980M9h c567980M9h) {
        this.a = viewGroup;
        this.b = fragment;
        this.c = c1ea5;
        this.d = c567980M9h;
    }
}
