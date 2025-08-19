package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0YBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874220YBd implements AnimationListener {
    public final /* synthetic */ InterfaceC874230YBe a;
    public final /* synthetic */ C874190YBa b;

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(final AnimatedDrawable2 animatedDrawable2) {
        TimonTransmit.android_view_View_postDelayed(this.a.LLLLIIL(), new Runnable() { // from class: X.0YBf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (animatedDrawable2.isRunning()) {
                    this.b.b.getClass();
                }
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    public C874220YBd(C874190YBa c874190YBa, InterfaceC874230YBe interfaceC874230YBe) {
        this.b = c874190YBa;
        this.a = interfaceC874230YBe;
    }
}
