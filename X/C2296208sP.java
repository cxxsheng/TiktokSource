package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2296208sP extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public boolean v;
    public final ICastService w;
    public final C094F x;
    public boolean y;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        String aid;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        Aweme aweme;
        ICastService iCastService = this.w;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iCastService.LJIIL(aid) && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2296208sP(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ICastService.Companion companion = ICastService.LIZ;
        this.w = companion.getInstance();
        this.x = companion.getInstance().getViewModel();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLJII;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme aweme = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            if (CastUtils.LJFF(qModel)) {
                if (!C1D7C.LIZ()) {
                    return;
                }
            } else {
                ICastService iCastService = this.w;
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null) {
                    aweme = landscapeFeedItem2.getAweme();
                }
                if (!iCastService.LJIIJ(aweme, LLJZ().y1, true)) {
                    return;
                }
            }
            MutableLiveData<LandscapeFeedItem> mutableLiveData = LLJZ().Q4;
            if (mutableLiveData != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), new C2296308sQ(new ALambdaS888S0100000_4(this, 355)));
            }
            LandscapeFeedItem landscapeFeedItem3 = (LandscapeFeedItem) qModel;
            C094F c094f = this.x;
            if (c094f != null && (c2264931DeCLJII = c094f.LJII()) != null) {
                c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C2296308sQ(new ALambdaS477S0200000_4(this, landscapeFeedItem3, 53)));
            }
            C094F c094f2 = this.x;
            if (c094f2 != null && (c20848816bTLIZ = c094f2.LIZ()) != null) {
                c20848816bTLIZ.observe(getQContext().lifecycleOwner(), new C2296308sQ(new ALambdaS888S0100000_4(this, 356)));
            }
        }
    }
}
