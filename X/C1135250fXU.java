package X;

import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fXU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135250fXU extends AbstractC1130440fPj {
    public View c;
    public LottieAnimationView d;
    public String e;
    public Animator f;
    public Animator g;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) throws Throwable {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d27ae, parentView, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.blu);
        } else {
            lottieAnimationView = null;
        }
        this.d = lottieAnimationView;
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1135250fXU(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
    }
}
