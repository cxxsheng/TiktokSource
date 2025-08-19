package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847230y3q {
    public final C1847210y3o LIZ;
    public View LIZIZ;
    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq LIZJ;
    public boolean LIZLLL;

    public C1847230y3q(C1847210y3o params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(params.LIZ.getContext()), R.layout.__res_0x7f0d1c3c, params.LIZ, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_b_res_0x7f0ac416);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context = params.LIZJ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = new ViewTreeObserverOnGlobalLayoutListenerC2283031EHq(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.j = new InterfaceC2269361DlL() { // from class: X.0y3p
                @Override // X.InterfaceC2269361DlL
                public final void onClosed() {
                    C1847230y3q c1847230y3q = this.LIZ;
                    c1847230y3q.LIZLLL = false;
                    View view = c1847230y3q.LIZIZ;
                    if (view != null) {
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), 0);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(c1847230y3q, 214));
                        valueAnimatorOfInt.setDuration(100L);
                        valueAnimatorOfInt.start();
                    }
                    InterfaceC1847240y3r interfaceC1847240y3r = c1847230y3q.LIZ.LIZLLL;
                    if (interfaceC1847240y3r != null) {
                        interfaceC1847240y3r.LIZ(0, false);
                    }
                }

                @Override // X.InterfaceC2269361DlL
                public final void onOpened(int i) {
                    ViewGroup.LayoutParams layoutParams;
                    if (i > 0) {
                        C1847230y3q c1847230y3q = this.LIZ;
                        c1847230y3q.LIZLLL = true;
                        InterfaceC1847240y3r interfaceC1847240y3r = c1847230y3q.LIZ.LIZLLL;
                        if (interfaceC1847240y3r != null) {
                            interfaceC1847240y3r.LIZ(i, true);
                        }
                        View view = c1847230y3q.LIZIZ;
                        FrameLayout.LayoutParams layoutParams2 = null;
                        if (view != null) {
                            layoutParams = view.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                            layoutParams2.height = i;
                        }
                        View view2 = c1847230y3q.LIZIZ;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                        }
                    }
                }
            };
            this.LIZJ = viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZJ();
        }
    }
}
