package X;

import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396890mLU extends MomentSyncPresenter {
    public C1396890mLU() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Z(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, NitaOptAB.OPEN_ALL));
        }
    }

    public final void Z(VideoItemParams videoItemParams) {
        View videoView;
        int screenWidth;
        int screenHeight;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        VerticalViewPager verticalViewPagerLJFF = videoItemParams.mFeedContext.feedViewPagerContext().LJFF();
        BaseFeedPlayerView feedPlayerView = videoItemParams.getFeedPlayerAbility().getFeedPlayerView();
        View videoView2 = null;
        if (feedPlayerView != null) {
            videoView = feedPlayerView.getVideoView();
        } else {
            videoView = null;
        }
        InterfaceC1400690mRc interfaceC1400690mRcYk1 = this.a.LJI;
        if (interfaceC1400690mRcYk1 == null) {
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            C1400610mRU c1400610mRU = this.a;
            c1400610mRU.getClass();
            C1402880mV9 c1402880mV9 = c1400610mRU.LIZ;
            if (c1402880mV9 != null) {
                interfaceC1400690mRcYk1 = c1402880mV9.Yk1(aweme);
            } else {
                interfaceC1400690mRcYk1 = null;
            }
        }
        MomentResizeUtil.LJFF(videoView, verticalViewPagerLJFF, interfaceC1400690mRcYk1);
        BaseFeedPlayerView feedPlayerView2 = videoItemParams.getFeedPlayerAbility().getFeedPlayerView();
        if (feedPlayerView2 != null) {
            videoView2 = feedPlayerView2.getVideoView();
        }
        final float fLJII = MomentUtilsInnerKt.LJII();
        if (videoView2 != null) {
            videoView2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08J8
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fLJII);
                    }
                }
            });
            videoView2.setClipToOutline(true);
        }
        if (verticalViewPagerLJFF != null) {
            InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
            if (verticalViewPagerLJFF.getContext() != null) {
                if (verticalViewPagerLJFF.getWidth() > 0) {
                    screenWidth = verticalViewPagerLJFF.getWidth();
                } else {
                    screenWidth = ScreenUtils.getScreenWidth(verticalViewPagerLJFF.getContext());
                }
                if (verticalViewPagerLJFF.getHeight() > 0) {
                    screenHeight = verticalViewPagerLJFF.getHeight();
                } else {
                    screenHeight = ScreenUtils.getScreenHeight(verticalViewPagerLJFF.getContext());
                }
                verticalViewPagerLJFF.getContext();
                Pair pairLIZ = MomentResizeUtil.LIZ(interfaceC1400690mRc, screenWidth, screenHeight);
                if (pairLIZ != null) {
                    ((Number) pairLIZ.getFirst()).intValue();
                    int iIntValue = ((Number) pairLIZ.getSecond()).intValue();
                    int height = verticalViewPagerLJFF.getHeight();
                    int iDp2px = UnitUtils.dp2px(11.0d);
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context = verticalViewPagerLJFF.getContext();
                    c14he.getClass();
                    int iDp2px2 = iDp2px + (UnitUtils.dp2px(C14HE.LJIIJ(context)) - C14HE.LJIJ);
                    if (height > iIntValue + iDp2px2) {
                        View view = this.f;
                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dyb)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(0, 0, 0, iDp2px2);
                        }
                        View view2 = this.f;
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pr2)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, 0, 0, iDp2px2);
                            return;
                        }
                        return;
                    }
                    View view3 = this.f;
                    if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.dyb)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                    }
                    View view4 = this.f;
                    if (view4 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pr2)) == null) {
                        return;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            Z(videoItemParams);
        }
    }
}
