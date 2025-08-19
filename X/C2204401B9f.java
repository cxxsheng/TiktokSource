package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2204401B9f extends C2RecommendHolder {
    public final View w;
    public final LottieAnimationView x;

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final long l2(Aweme aweme) {
        Room roomLIZ;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            return roomLIZ.diggCount;
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        View view = this.w;
        if (view != null && ViewExtensionsKt.isVisibile(view) && (lottieAnimationView = this.x) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        View view = this.w;
        if (view != null && ViewExtensionsKt.isVisibile(view) && (lottieAnimationView = this.x) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204401B9f(View itemView, IC2DisplayListener mDisplayListener, C2204931BBg c2CardConfiguration, InterfaceC2205021BBp c2Context) {
        super(itemView, mDisplayListener, c2CardConfiguration, c2Context);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cyq);
        this.x = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_p_res_0x7f0a6603);
    }
}
