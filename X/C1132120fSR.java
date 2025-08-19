package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132120fSR extends AbstractC1130440fPj {
    public LottieAnimationView c;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(parentView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, new ViewGroup.LayoutParams(-1, -1));
        this.c = lottieAnimationView;
        return lottieAnimationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132120fSR(ViewGroup container, InterfaceC1136760fZv bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
    }
}
