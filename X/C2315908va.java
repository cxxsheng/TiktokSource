package X;

import Y.AObjectS144S0100000_4;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2315908va extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public View v;
    public final AObjectS144S0100000_4 w;
    public final AObjectS144S0100000_4 x;

    public final void LLLIILIL() {
        String groupId;
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        if (!TextUtils.isEmpty(groupId) && Intrinsics.areEqual(LLJZ().m4.getValue(), groupId)) {
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem2 = null;
            }
            XiGuaLandscapeVideoCastSourceUIDependImpl xiGuaLandscapeVideoCastSourceUIDependImpl = new XiGuaLandscapeVideoCastSourceUIDependImpl(landscapeFeedItem2, getFragment().getActivity(), LLJZIJLIL(), LLJZ());
            if (this.v == null) {
                View castLandscapeControlView = CastSourceUIManager.INSTANCE.getCastLandscapeControlView(getQContext().context(), xiGuaLandscapeVideoCastSourceUIDependImpl);
                this.v = castLandscapeControlView;
                if (castLandscapeControlView != null) {
                    castLandscapeControlView.setClickable(true);
                    View view = getView();
                    if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                        viewGroup2.addView(castLandscapeControlView);
                    }
                }
            }
            AhaUtil.Companion.getClass();
            C1865690yXc.LIZJ(getView(), 0);
            return;
        }
        View view2 = this.v;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.v);
        }
        this.v = null;
        AhaUtil.Companion.getClass();
        C1865690yXc.LIZJ(getView(), 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315908va(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = new AObjectS144S0100000_4(this, 95);
        this.x = new AObjectS144S0100000_4(this, 94);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!CastUtils.LJFF(qModel) && !SVCastIconShowExperiment.LIZ()) {
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
            this.u = (LandscapeFeedItem) qModel;
            LLJZ().m4.observe(getQContext().lifecycleOwner(), this.x, false);
            LLJZ().p4.removeObserver(this.w);
            LLJZ().p4.observe(getQContext().lifecycleOwner(), this.w);
            CastUtils.LJI(LLJZ(), false);
            LLLIILIL();
        }
    }
}
