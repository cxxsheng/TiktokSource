package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867170XtI extends StaggerVideoBottomBlock {
    public final LottieAnimationView LJIJI;
    public final TextView LJIJJ;
    public final ViewGroup LJIJJLI;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock
    public final void LJ() {
        this.LJIIIIZZ.setMaxLines(1);
        this.LJIIIIZZ.setMinLines(1);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock
    public final void LIZJ(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2ece);
        viewStub.inflate();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.LIZ(aweme);
        if (MixMultiColumnExperiment.LIZJ) {
            this.LJIIIIZZ.setLineSpacing(0.0f, 1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C867170XtI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_g_res_0x7f0a0cc8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIJI = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._w_res_0x7f0a0691);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIJJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIJJLI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_9_res_0x7f0a0cbd);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XtJ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJIJI.playAnimation();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJIJI.cancelAnimation();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock
    public final void LJFF(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, InterfaceC872790Y5q interfaceC872790Y5q, String eventType, p pVar) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        super.LJFF(aweme, interfaceC868510XvS, interfaceC872790Y5q, eventType, pVar);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && !awemeRawAdLIZIZ.isRealAuthor()) {
            ViewGroup viewGroup = this.LJIJJLI;
            if (viewGroup != null) {
                UiSizeChangeExtKt.LJIILL(viewGroup);
            }
            this.LJIJI.setVisibility(0);
            this.LJIJI.setImageResource(R.drawable.__res_0x7f085321);
        } else {
            this.LJIJI.setVisibility(8);
        }
        this.LJIJJ.requestLayout();
    }
}
