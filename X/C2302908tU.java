package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2302908tU extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public final ICastService v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2302908tU(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = ICastService.LIZ.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem2 = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            if (CastInnerEnableExperiment.LIZ() && CastUtils.LJFF(qModel)) {
                LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
                if (landscapeActivityVMLLJZ != null) {
                    str = landscapeActivityVMLLJZ.g1;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "related_video_page")) {
                    ICastInnerService.Companion companion = ICastInnerService.LIZ;
                    companion.getInstance().LJIIJ();
                    companion.getInstance().LJIIJJI("enter_related_video_page");
                }
            }
            if (CastUtils.LJFF(qModel)) {
                if (C1D7C.LIZ()) {
                    ICastService iCastService = this.v;
                    LandscapeFeedItem landscapeFeedItem3 = this.u;
                    if (landscapeFeedItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem3 = null;
                    }
                    if (!iCastService.LJIIJ(landscapeFeedItem3.getAweme(), "castLongVideo", true)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                ICastService iCastService2 = this.v;
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem4 = null;
                }
                if (!iCastService2.LJIIJ(landscapeFeedItem4.getAweme(), LLJZ().y1, true)) {
                    return;
                }
            }
            FragmentActivity activity = getFragment().getActivity();
            if (activity == null) {
                return;
            }
            ICastService iCastService3 = this.v;
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem5;
            }
            if (iCastService3.LJIIIIZZ(landscapeFeedItem2.getAweme())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p6__res_0x7f0a6b48);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p6__res_0x7f0a6b48);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.34f);
                }
            }
            C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(((LandscapeFeedItem) qModel).getAweme(), new ALambdaS122S0400000_48(getFragment(), activity, this, qModel, 7));
            LLJZIJLIL().f1301Y.observe(getQContext().lifecycleOwner(), new C1171704bQ(new ALambdaS888S0100000_4(c2264901De9LIZ, 322)));
            this.v.LJIJJ(c2264901De9LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(this, c2264901De9LIZ, 215));
            C0HHR.LIZ(view, "鲜时光");
        }
    }
}
