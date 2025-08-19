package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS204S0100000_19;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module.ClickDescFeedLayerMaskRootModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0i0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230350i0s extends AbstractC1230380i0v {
    public final Fragment q;
    public final FloatViewVideoPlayer r;
    public ViewPager2 s;

    /* renamed from: t, reason: collision with root package name */
    public DuxImageView f3092t;

    @Override // X.AbstractC1230380i0v
    public final void LJJIJLIJ() throws JSONException {
        C1223510hpq c1223510hpq;
        ViewPager2 viewPager2 = this.s;
        RecyclerView.Adapter adapter = null;
        if (viewPager2 != null) {
            adapter = viewPager2.getAdapter();
        }
        if ((adapter instanceof C1223510hpq) && (c1223510hpq = (C1223510hpq) adapter) != null) {
            c1223510hpq.b.unbind(ClickDescFeedLayerMaskRootModule.class);
        }
    }

    public final void LJJIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS204S0100000_19(this, 6));
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, K>.a aVar2;
        MutableLiveData<Boolean> mutableLiveData;
        BaseDataFlowViewModel<T, K>.a aVar3;
        NextLiveData<Boolean> nextLiveData2;
        List<Aweme> listNl1;
        Aweme aweme;
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" presenter class ");
            sb.append(C1230350i0s.class);
            CrashlyticsWrapper.log(3, "ClickDescFeedLayerRoot", StringBuilderCache.release(sb));
            return;
        }
        this.s = (ViewPager2) getQuery().LJIIJ(R.id.znt).LJJIJL();
        this.f3092t = (DuxImageView) getQuery().LJIIJ(R.id.dw__res_0x7f0a1d7d).LJJIJL();
        final ViewPager2 viewPager2 = this.s;
        if (viewPager2 != null) {
            C1223510hpq c1223510hpq = new C1223510hpq(new C1223520hpr(this.i, this.r, this.q, LJJIJIIJIL()));
            viewPager2.setOffscreenPageLimit(1);
            c1223510hpq.notifyItemChanged(0);
            DetailPagePanelFlow detailPagePanelFlow = this.j;
            if (detailPagePanelFlow != null && (listNl1 = detailPagePanelFlow.nl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, 0)) != null) {
                c1223510hpq.c = aweme;
                c1223510hpq.notifyItemInserted(1);
            }
            DetailPagePanelFlow detailPagePanelFlow2 = this.j;
            if (detailPagePanelFlow2 != null && (aVar3 = detailPagePanelFlow2.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
                nextLiveData2.observe(this.q, new C1418905aC(new ALambdaS499S0200000_26(this, c1223510hpq, 30)));
            }
            viewPager2.setAdapter(c1223510hpq);
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0i0u
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i) {
                    String aid;
                    QLiveData<VideoItemParams> qLiveData;
                    VideoItemParams value;
                    Aweme aweme2;
                    super.onPageScrollStateChanged(i);
                    if (viewPager2.getCurrentItem() == 1 && i == 0) {
                        C1230350i0s c1230350i0s = this;
                        View viewLJJIJL = c1230350i0s.getQuery().LJIIJ(R.id.sr_).LJJIJL();
                        if (viewLJJIJL != null) {
                            UtilsKt.LIZLLL(viewLJJIJL, new ALambdaS910S0100000_26(c1230350i0s, 184));
                        }
                        C1230350i0s c1230350i0s2 = this;
                        Fragment fragment = c1230350i0s2.q;
                        Aweme aweme3 = c1230350i0s2.h;
                        C1229530hzY c1229530hzY = c1230350i0s2.l;
                        if (c1229530hzY == null || (qLiveData = c1229530hzY.a) == null || (value = qLiveData.getValue()) == null || (aweme2 = value.getAweme()) == null || (aid = aweme2.getAid()) == null) {
                            aid = "";
                        }
                        UtilsKt.LIZIZ(fragment, aweme3, "recommend_page", aid);
                    }
                }
            });
        }
        DuxImageView duxImageView = this.f3092t;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2094));
        }
        DetailPagePanelFlow detailPagePanelFlow3 = this.j;
        if (detailPagePanelFlow3 != null && (aVar2 = detailPagePanelFlow3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.g) != null) {
            mutableLiveData.observe(this.q, new C1418905aC(new ALambdaS910S0100000_26(this, 181)));
        }
        DetailPagePanelFlow detailPagePanelFlow4 = this.j;
        if (detailPagePanelFlow4 != null && (aVar = detailPagePanelFlow4.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.i) != null) {
            nextLiveData.observe(this.q, new C1418905aC(new ALambdaS910S0100000_26(this, 182)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230350i0s(Fragment fragment, FloatViewVideoPlayer floatViewVideoPlayer) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = floatViewVideoPlayer;
    }
}
