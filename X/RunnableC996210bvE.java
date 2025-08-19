package X;

import android.widget.FrameLayout;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0bvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC996210bvE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TempoComponentView a;
    public final /* synthetic */ boolean b;

    public RunnableC996210bvE(TempoComponentView tempoComponentView, boolean z) {
        this.a = tempoComponentView;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b) {
            TempoComponentView tempoComponentView = this.a;
            tempoComponentView.L |= 2;
            tempoComponentView.LJJIL();
            final TempoComponentView tempoComponentView2 = this.a;
            if (tempoComponentView2.D) {
                tempoComponentView2.E = true;
                FrameLayout frameLayout = tempoComponentView2.H;
                if (frameLayout != null) {
                    TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0bvQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TempoComponentView tempoComponentView3 = tempoComponentView2;
                            if (tempoComponentView3.E) {
                                tempoComponentView3.LJJJIL();
                            }
                        }
                    });
                }
                this.a.D = false;
            }
        }
    }
}
