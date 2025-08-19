package X;

import Y.ACListenerS56S0100000_19;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807760Vff extends FeedBottomBasePresenter {
    public String s = "";

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    static {
        new Object() { // from class: X.0Vfg
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "advance_account_page");
        eventMapBuilderNewBuilder.appendParam("function", "academy");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_helpful_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorAcademyPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorAcademyPresenter", "mobShowRealImpl", "()V", "0");
    }

    public final void LJJLIIIJLJLI() {
        int iIntValue;
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        Integer value = feedItemFragmentVM.P4.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        feedItemFragmentVM.P4.setValue(Integer.valueOf(iIntValue + 1));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        getQuery().LJIIJ(R.id.ffd).LJJIJLIJ(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().LJIIJ(R.id.oaq).LJJIJIL(), new ACListenerS56S0100000_19(this, 56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().LJIIJ(R.id.oar).LJJIJIL(), new ACListenerS56S0100000_19(this, 57));
    }
}
