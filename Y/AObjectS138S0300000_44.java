package Y;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C21379518es;
import X.C21635119f0;
import X.InterfaceC1669460tR7;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.BaseEdgeLeftSlideGuideComponent;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlidePizzaRegistry;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideTrigger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardVideoPendantManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AObjectS138S0300000_44 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS138S0300000_44 aObjectS138S0300000_44, Object obj) {
        ((LottieAnimationView) aObjectS138S0300000_44.l0).setVisibility(8);
        ((DuxImageView) aObjectS138S0300000_44.l1).setVisibility(8);
        ((RedPacketDialogPanel) aObjectS138S0300000_44.l2).LIZ.overridePendingTransition(0, R.anim.__res_0x7f010186);
        RedPacketDialogPanel redPacketDialogPanel = (RedPacketDialogPanel) aObjectS138S0300000_44.l2;
        redPacketDialogPanel.LIZJ.x1((C21379518es) obj, redPacketDialogPanel.LIZLLL);
        ALog.i("RedPacketOpenPanel", "detail resp suc");
    }

    public static final void onChanged$2(AObjectS138S0300000_44 aObjectS138S0300000_44, Object obj) {
        if (Intrinsics.areEqual(obj, "feed_recommend")) {
            ((FeedRewardVideoPendantManager) aObjectS138S0300000_44.l0).LIZJ((Function0) aObjectS138S0300000_44.l1);
            return;
        }
        ((FeedRewardVideoPendantManager) aObjectS138S0300000_44.l0).LIZ((ViewGroup) aObjectS138S0300000_44.l2);
        FeedAdRewardLynxPendant feedAdRewardLynxPendant = ((FeedRewardVideoPendantManager) aObjectS138S0300000_44.l0).LIZLLL;
        if (feedAdRewardLynxPendant == null) {
            return;
        }
        feedAdRewardLynxPendant.setVisibility(8);
    }

    public static final void onChanged$1(AObjectS138S0300000_44 aObjectS138S0300000_44, Object obj) {
        IPinchViewModel iPinchViewModel;
        Context context;
        BaseEdgeLeftSlideGuideComponent baseEdgeLeftSlideGuideComponent;
        Fragment fragment;
        FeedItemFragmentVM feedVM;
        QLiveData<Float> qLiveData;
        Float f = (Float) obj;
        if (f != null) {
            f.floatValue();
            if (((BaseEdgeLeftSlideGuideComponent) aObjectS138S0300000_44.l0).LJJZ() && f.floatValue() >= ((BaseEdgeLeftSlideGuideComponent) aObjectS138S0300000_44.l0).l && (iPinchViewModel = (IPinchViewModel) aObjectS138S0300000_44.l1) != null && !iPinchViewModel.Eg1() && !((IPinchViewModel) aObjectS138S0300000_44.l1).Zj() && !((InterfaceC1669460tR7) aObjectS138S0300000_44.l2).LIZ() && (context = ((BaseEdgeLeftSlideGuideComponent) aObjectS138S0300000_44.l0).getContext()) != null && (fragment = (baseEdgeLeftSlideGuideComponent = (BaseEdgeLeftSlideGuideComponent) aObjectS138S0300000_44.l0).getFragment()) != null) {
                PopViewManager.LJIIJ(new EdgeLeftSlidePizzaRegistry(C21635119f0.LIZ(baseEdgeLeftSlideGuideComponent.getEventType())));
                EdgeLeftSlideTrigger edgeLeftSlideTrigger = EdgeLeftSlideTrigger.LIZ;
                edgeLeftSlideTrigger.getClass();
                PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(edgeLeftSlideTrigger)}, new ALambdaS875S0100000_44(baseEdgeLeftSlideGuideComponent, 364));
                baseEdgeLeftSlideGuideComponent.o = true;
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, fragment), edgeLeftSlideTrigger);
                IFeedViewHolder currentViewHolder = baseEdgeLeftSlideGuideComponent.getCurrentViewHolder();
                if (currentViewHolder != null && (feedVM = currentViewHolder.getFeedVM()) != null && (qLiveData = feedVM.u2) != null) {
                    qLiveData.removeObserver(aObjectS138S0300000_44);
                }
            }
        }
    }

    public AObjectS138S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
