package X;

import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.tools.infini.aitext.InfiniAiTextComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Sts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC740130Sts implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InfiniAiTextComponent a;

    public RunnableC740130Sts(InfiniAiTextComponent infiniAiTextComponent) {
        this.a = infiniAiTextComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C740180Stx c740180Stx = this.a.f;
        if (c740180Stx != null) {
            View view = c740180Stx.LIZ;
            if (view != null) {
                view.setVisibility(4);
            }
            LottieAnimationView lottieAnimationView = c740180Stx.LIZJ;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(4);
            }
            TextView textView = c740180Stx.LIZIZ;
            if (textView != null) {
                textView.setVisibility(4);
            }
            LottieAnimationView lottieAnimationView2 = c740180Stx.LIZJ;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.cancelAnimation();
            }
        }
    }
}
