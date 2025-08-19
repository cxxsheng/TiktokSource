package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTGradientLayerModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0taT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675260taT extends QPresenter implements QIMust {
    public final /* synthetic */ ACTGradientLayerModule a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
    }

    public C1675260taT(ACTGradientLayerModule aCTGradientLayerModule) {
        this.a = aCTGradientLayerModule;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        C1675270taU c1675270taU;
        VideoItemParams videoItemParams;
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory = this.a.c.LIZIZ;
        if (absAlienCardTemplateHolderFactory != null && (c1675270taU = (C1675270taU) absAlienCardTemplateHolderFactory.LJ.getValue()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.b, R.id.aji);
            Aweme aweme = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (!c1675270taU.LIZ) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.height = c1675270taU.LIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.b, R.id.ai6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                if (!c1675270taU.LIZIZ) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    layoutParams2.height = c1675270taU.LIZLLL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            C1675280taV c1675280taV = this.a.c;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                return;
            }
            c1675280taV.getClass();
            c1675280taV.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            c1675280taV.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Function2<Aweme, C1675280taV, Unit> function2 = c1675270taU.LJ;
            if (function2 != null) {
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                    aweme = videoItemParams.getAweme();
                }
                function2.invoke(aweme, this.a.c);
            }
        }
    }
}
