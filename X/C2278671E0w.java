package X;

import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278671E0w implements C1E23 {
    public final View LIZ;
    public final boolean LIZIZ;
    public final Function0<InterfaceC1662260tFV> LIZJ;
    public final TextView LIZLLL;
    public final C2278681E0x LJ;
    public final C2278681E0x LJFF;

    @Override // X.C1E23
    public final C1E26 LIZ() {
        return this.LJ;
    }

    @Override // X.C1E23
    public final C1E26 LJ() {
        return this.LJFF;
    }

    @Override // X.C1E23
    public final C1E26 LIZIZ() {
        TextView openingChatText = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(openingChatText, "openingChatText");
        return new C2278681E0x(openingChatText);
    }

    @Override // X.C1E23
    public final void LJFF() {
        this.LJ.setAlpha(1.0f);
        this.LJ.setScaleX(1.0f);
        this.LJ.setScaleY(1.0f);
        this.LJ.setVisibility(0);
        this.LJFF.setAlpha(1.0f);
        this.LJFF.setVisibility(0);
    }

    @Override // X.C1E23
    public final void LIZJ() {
        View view;
        if (this.LIZ.getVisibility() != 0 && (view = this.LIZ) != null) {
            view.setVisibility(0);
        }
        if (this.LIZIZ) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.5f);
            valueAnimatorOfFloat.setDuration(480L);
            valueAnimatorOfFloat.setStartDelay(0L);
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.76f, 0.0f, 0.24f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 0));
            valueAnimatorOfFloat.start();
        }
    }

    @Override // X.C1E23
    public final void LJI(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZLLL.setText(content);
    }

    @Override // X.C1E23
    public final void setVisible(final boolean z) {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0lIJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    View view = this.LIZ;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = this.LIZ;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        });
    }

    @Override // X.C1E23
    public final void LIZLLL(float f) {
        InterfaceC1664750tJW configSetter;
        InterfaceC1662260tFV interfaceC1662260tFVInvoke = this.LIZJ.invoke();
        if (interfaceC1662260tFVInvoke != null && (configSetter = interfaceC1662260tFVInvoke.getConfigSetter()) != null) {
            configSetter.setVolume(f, f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2278671E0w(View openingChatContainer, boolean z, Function0<? extends InterfaceC1662260tFV> playerProvider) {
        Intrinsics.checkNotNullParameter(openingChatContainer, "openingChatContainer");
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        this.LIZ = openingChatContainer;
        this.LIZIZ = z;
        this.LIZJ = playerProvider;
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(openingChatContainer, R.id.dfb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(openingChatContainer, R.id.a_t_res_0x7f0a0cad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = new C2278681E0x(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(openingChatContainer, R.id._w_res_0x7f0a0691);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = new C2278681E0x(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }
}
