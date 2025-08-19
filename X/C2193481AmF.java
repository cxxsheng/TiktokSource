package X;

import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.StatsView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193481AmF {
    public final InterfaceC2193321Alz LIZ;
    public LottieAnimationView LIZIZ;
    public boolean LIZJ;
    public final C2193581AmP LIZLLL;

    public final void LIZ(C2193331Am0 collectViewData) {
        Intrinsics.checkNotNullParameter(collectViewData, "collectViewData");
        IPlayable iPlayable = collectViewData.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectLottieViewController");
        sb.append('_');
        sb.append(iPlayable.getPlayableId());
        StringBuilderCache.release(sb);
        if (!this.LIZJ) {
            this.LIZJ = true;
            this.LIZ.LIZ(iPlayable);
        }
    }

    public C2193481AmF(StatsView parentView, C2193311Aly mListener) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        this.LIZLLL = new C2193581AmP();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlb);
        this.LIZIZ = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.disableOptInit();
        }
        LottieAnimationView lottieAnimationView2 = this.LIZIZ;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("playing_collect_and_cancel_collect_track_lottie.json");
        }
    }
}
