package X;

import Y.AObjectS66S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.pay.PayViewModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2340008zT extends LandscapeFragmentBasePresenter {
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2340008zT(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        C094F viewModel;
        C2264931DeC c2264931DeCLJII;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme aweme2 = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            if (C1693080u3D.LJIIJ(aweme) && !C1693090u3E.LIZLLL(aweme)) {
                getQuery().gone();
                this.u = true;
            } else {
                getQuery().visibility(LandscapeDanmakuModuleKt.LIZ(qModel));
                this.u = false;
            }
        }
        LLJZ().q4.observe(getQContext().lifecycleOwner(), new C1172704ba(new ALambdaS477S0200000_4(this, qModel, 76)));
        PayViewModel payViewModelLIZLLL = IRelatedVideoService.Companion.get().LIZLLL(getFragment());
        if (payViewModelLIZLLL != null) {
            payViewModelLIZLLL.Lb1(new AObjectS66S0200000_4(this, qModel, 18));
        }
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null) {
            aweme2 = landscapeFeedItem2.getAweme();
        }
        if (companion2.LJIIJ(aweme2, LLJZ().y1, true) && (viewModel = companion.getInstance().getViewModel()) != null && (c2264931DeCLJII = viewModel.LJII()) != null) {
            c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C1172704ba(new ALambdaS477S0200000_4(this, qModel, 77)));
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        iDanmakuServiceLIZ.d0();
    }
}
