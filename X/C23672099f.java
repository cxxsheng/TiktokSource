package X;

import Y.ACListenerS3S0400000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23672099f extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public final AObjectS144S0100000_4 c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
        if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
            mutableLiveData.removeObserver(this.c);
        }
    }

    public C23672099f(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new AObjectS144S0100000_4(this, 119);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
            AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) view;
            IKeepBgPlayService iKeepBgPlayServiceLJFF = KeepBgPlayServiceImpl.LJFF();
            abstractC2228708hW.LIZ(iKeepBgPlayServiceLJFF.LIZJ());
            View view2 = getQuery().view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS3S0400000_4(view2, iKeepBgPlayServiceLJFF, this, abstractC2228708hW, 10));
            C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
            if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
                mutableLiveData.observe(this.a, this.c);
            }
        }
    }
}
