package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1447105ek extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;

    public C1447105ek(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) getQuery().viewNullable();
        if (abstractC2228708hW != null) {
            if (LandscapeLayoutStrategyExp.LIZ() && !C2315108vS.LJ(qModel)) {
                z = true;
            } else {
                z = false;
            }
            abstractC2228708hW.setItemViewNewStyle(z);
            if (abstractC2228708hW.getItemViewNewStyle()) {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f08443c, "\u3000举报\u3000");
            } else {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f083012, "\u3000举报\u3000");
            }
        }
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.b = (LandscapeFeedItem) qModel;
        View view = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 756));
        C0HHR.LIZ(getView(), "举报");
    }
}
