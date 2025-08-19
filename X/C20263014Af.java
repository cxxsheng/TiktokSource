package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20263014Af extends AbstractC21352718aY {
    public final String LIZLLL = "EmptyTransitAnime";

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        return true;
    }

    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIIZZ(final C18Y5 styleContext) {
        AwemeSplashInfo splashInfo;
        ViewModelProvider viewModelProviderLIZ;
        C1572910qvO c1572910qvO;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(styleContext.LIZIZ);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && splashInfo.isPendant && (viewModelProviderLIZ = C951690alQ.LIZ(styleContext.LJ, null, true)) != null && (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) != null && (qArchLiveData = c1572910qvO.B) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        C21388618gL c21388618gL = (C21388618gL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.yqh);
        if (c21388618gL != null) {
            c21388618gL.LIZLLL();
        }
        styleContext.LIZ.animate().alpha(0.0f).setDuration(430L).setListener(new AnimatorListenerAdapter() { // from class: X.14Ag
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C20263014Af c20263014Af = this.a;
                C18Y5 c18y5 = styleContext;
                c20263014Af.getClass();
                AbstractC21352718aY.LJI(c18y5, false);
            }
        }).start();
        return true;
    }
}
