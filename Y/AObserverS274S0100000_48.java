package Y;

import X.AbstractC1856390yIc;
import X.AbstractC21633419ej;
import X.C1014610cOu;
import X.C1016980cSj;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C1103450eiC;
import X.C1118880f75;
import X.C1355760lH9;
import X.C19512111Fk;
import X.C1BTA;
import X.C1D01;
import X.C1D0S;
import X.C1D0T;
import X.C1D10;
import X.C1D1J;
import X.C1D92;
import X.C1D9C;
import X.C21643019gH;
import X.C2251991CyQ;
import X.C2253121D0p;
import X.C2253271D1e;
import X.C788780Uq9;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.tab.framework.api.SocialTabVisibleState;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.familiar.tab.framework.factory.SocialTabStatusViewProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.homepage.antiburn.MPFAntiBurnComponent;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFGestureExclusionComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pineapple.RPFeedBtnPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2;
import com.ss.android.ugc.aweme.storytab.logic.SocialStoryTabComponent;
import com.ss.android.ugc.aweme.storytab.logic.my.SocialStoryTabMySelfComponent;
import com.ss.android.ugc.aweme.storytab.logic.my.StoryProfileLogicPanda;
import com.ss.android.ugc.aweme.storytab.ui.StoryListFloatSectionTitleView;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class AObserverS274S0100000_48 implements Observer {
    public final int $t;
    public Object l0;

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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
        }
    }

    public static final void onChanged$28(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        ((PublishDialogFragmentV2) aObserverS274S0100000_48.l0).xV();
    }

    public static final void onChanged$29(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        ((PublishDialogFragment) aObserverS274S0100000_48.l0).refershImage();
    }

    public AObserverS274S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$9(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        ((Number) obj).intValue();
        ((MPFHomeBubbleComponent) aObserverS274S0100000_48.l0).LLI("MainRootPageSelected");
    }

    public static final void onChanged$10(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        int i;
        Music music = (Music) obj;
        MutableLiveData<Integer> mutableLiveData = ((C2251991CyQ) aObserverS274S0100000_48.l0).LJ;
        if (music != null && music.getId() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
    }

    public static final void onChanged$11(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).tryMobFeedButtonShow(true);
        if (!zBooleanValue) {
            ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).onLeavePage();
        } else {
            ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).onEnterPage();
        }
    }

    public static final void onChanged$30(AObserverS274S0100000_48 aObserverS274S0100000_48, Object it) {
        StoryListFloatSectionTitleView storyListFloatSectionTitleView;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == SocialTabStatus.NORMAL && (storyListFloatSectionTitleView = ((SocialStoryTabComponent) aObserverS274S0100000_48.l0).b) != null) {
            storyListFloatSectionTitleView.setVisibility(8);
        }
    }

    public static final void onChanged$7(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MFGestureExclusionComponent mFGestureExclusionComponent = (MFGestureExclusionComponent) aObserverS274S0100000_48.l0;
        boolean z = true;
        if (iIntValue == 1) {
            z = false;
        }
        mFGestureExclusionComponent.h = z;
        mFGestureExclusionComponent.LLIIIZ();
    }

    public static final void onChanged$8(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        if (((Number) obj).intValue() == 1) {
            ((MPFHomeBubbleComponent) aObserverS274S0100000_48.l0).LLI("PageScrollStateChanged#Draging");
        }
    }

    public static final void onChanged$0(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        if (obj != null) {
            DialogFragment dialogFragment = (DialogFragment) aObserverS274S0100000_48.l0;
            if (dialogFragment.mShowsDialog) {
                View viewRequireView = dialogFragment.requireView();
                if (viewRequireView.getParent() == null) {
                    if (((DialogFragment) aObserverS274S0100000_48.l0).mDialog != null) {
                        FragmentManager.isLoggingEnabled(3);
                        ((DialogFragment) aObserverS274S0100000_48.l0).mDialog.setContentView(viewRequireView);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
    }

    public static final void onChanged$15(AObserverS274S0100000_48 aObserverS274S0100000_48, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(it, aid)) {
            FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS274S0100000_48.l0;
            VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
            MobTriggerMode mobTriggerMode = MobTriggerMode.PLAYCOMPLETE;
            if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue())) {
                ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).prepareShow("playComplete", mobTriggerMode);
            }
        }
    }

    public static final void onChanged$18(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZ(PlayEvent.DIGG) && it.LIZIZ && Intrinsics.areEqual(it.LIZ, ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZIZ.getAweme().getAid())) {
            ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZJ.invoke("digg", MobTriggerMode.DIGG);
        }
    }

    public static final void onChanged$19(AObserverS274S0100000_48 aObserverS274S0100000_48, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZ(PlayEvent.PLAYCOMPLETE) && Intrinsics.areEqual(it, ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZIZ.getAweme().getAid())) {
            ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZJ.invoke("playComplete", MobTriggerMode.PLAYCOMPLETE);
        }
    }

    public static final void onChanged$24(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        FeedBrandExposeVM feedBrandExposeVM = (FeedBrandExposeVM) aObserverS274S0100000_48.l0;
        if (feedBrandExposeVM.e) {
            boolean zBooleanValue = true;
            if (iIntValue == feedBrandExposeVM.h) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = (Boolean) ((LinkedHashMap) feedBrandExposeVM.b).get("STATE_TOP_TAB_CHANGE");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue != z) {
                ((FeedBrandExposeVM) aObserverS274S0100000_48.l0).b.put("STATE_TOP_TAB_CHANGE", Boolean.valueOf(z));
                ((FeedBrandExposeVM) aObserverS274S0100000_48.l0).al1();
            }
        }
    }

    public static final void onChanged$25(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        RPFeedBtnPresenter rPFeedBtnPresenter = (RPFeedBtnPresenter) aObserverS274S0100000_48.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelectedLiveData ");
        sb.append(zBooleanValue);
        rPFeedBtnPresenter.V(StringBuilderCache.release(sb));
        ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).Y(zBooleanValue);
        ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).o = zBooleanValue;
    }

    public static final void onChanged$33(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        SocialTabVisibleState it = (SocialTabVisibleState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialTabVisibleState.VisibleChangeType visibleChangeType = it.LIZIZ;
        if (visibleChangeType == SocialTabVisibleState.VisibleChangeType.TAB_SWITCH_CHANGE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVisibleChange ");
            sb.append(it.LIZ);
            sb.append(", ");
            sb.append(visibleChangeType);
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            if (it.LIZ) {
                ((C1D0S) aObserverS274S0100000_48.l0).LLI("tab_change", true);
            }
        }
    }

    public static final void onChanged$5(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        ((Number) obj).intValue();
        String currentPagerName = ((AbstractC21633419ej) ((MPFAntiBurnComponent) aObserverS274S0100000_48.l0).b.getValue()).getCurrentPagerName();
        if (Intrinsics.areEqual(currentPagerName, "page_side_bar")) {
            ((MPFAntiBurnComponent) aObserverS274S0100000_48.l0).LLIIIZ("onEnterSideBar");
        } else {
            if (!Intrinsics.areEqual(currentPagerName, "page_feed")) {
                return;
            }
            ((MPFAntiBurnComponent) aObserverS274S0100000_48.l0).LLIIII("onEnterPageFeed");
        }
    }

    public static final void onChanged$6(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        String tabId;
        int iIntValue = ((Number) obj).intValue();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (tabId = topTabAbility.getTabId(iIntValue)) != null) {
            boolean z = false;
            HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
            MFGestureExclusionComponent mFGestureExclusionComponent = (MFGestureExclusionComponent) aObserverS274S0100000_48.l0;
            if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.isSlideToProfileEnable(tabId) && !C1BTA.LIZIZ.LJIILLIIL(tabId)) {
                z = true;
            }
            mFGestureExclusionComponent.g = z;
            ((MFGestureExclusionComponent) aObserverS274S0100000_48.l0).LLIIIZ();
        }
    }

    public static final void onChanged$12(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getAid(), ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme().getAid())) {
            Set<String> set = C1118880f75.LIZ;
            C1118880f75.LIZ(((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme().getAid(), ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).isIncentiveBtnShowing());
            C1118880f75.LIZIZ = ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).isIncentiveBtnShowing();
        }
    }

    public static final void onChanged$13(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getAid(), ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme().getAid())) {
            Set<String> set = C1118880f75.LIZ;
            C1118880f75.LIZ(((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme().getAid(), ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).isIncentiveBtnShowing());
            C1118880f75.LIZIZ = ((BaseFeedImShareGuidePresenter) aObserverS274S0100000_48.l0).isIncentiveBtnShowing();
        }
    }

    public static final void onChanged$14(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        String aid;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            String str = it.LIZ;
            Aweme aweme = ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS274S0100000_48.l0;
                VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
                MobTriggerMode mobTriggerMode = MobTriggerMode.DIGG;
                if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue())) {
                    ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).prepareShow("digg", mobTriggerMode);
                }
            }
        }
    }

    public static final void onChanged$16(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        String aid;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresent photosPlayCompleted,aid=");
        sb.append(it);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(it, ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme().getAid())) {
            FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS274S0100000_48.l0;
            VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
            MobTriggerMode mobTriggerMode = MobTriggerMode.PLAYCOMPLETE;
            if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue())) {
                ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).prepareShow("playComplete-photos", mobTriggerMode);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedImShareGuidePresentphotosPlayCompleted, aid not equal,videoItemParams.aid=");
        Aweme aweme = ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb2));
    }

    public static final void onChanged$17(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        C1076240e0J c1076240e0J;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Aweme aweme = ((FeedImShareGuidePresenter) aObserverS274S0100000_48.l0).videoItemParams.getAweme();
            Object obj2 = it.LIZIZ;
            String aid = null;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS274S0100000_48.l0;
                String str = c1076240e0J.LIZJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
                    MobTriggerMode mobTriggerMode = MobTriggerMode.PLAYCOMPLETE;
                    if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue()) && c1076240e0J.LIZIZ == 100.0f) {
                        feedImShareGuidePresenter.prepareShow("playComplete-story", mobTriggerMode);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        List<T> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observerAdapterData , isNullOrEmpty: ");
        sb.append(it.isEmpty());
        ALog.i("SocialTabCommonComponent", StringBuilderCache.release(sb));
        C1D1J c1d1j = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).f;
        if (c1d1j != null) {
            List listEmptyList = c1d1j.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c1d1j.mItems = it;
            final ALambdaS122S0400000_48 aLambdaS122S0400000_48 = new ALambdaS122S0400000_48((List) it, (List<? extends Object>) listEmptyList, (List<? extends Object>) c1d1j, (C1D1J) aObserverS274S0100000_48.l0, (SocialTabCommonComponent) 1);
            C2253121D0p c2253121D0p = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).a;
            C1D10 c1d10 = c2253121D0p.LJFF.LJIIIIZZ;
            if (c1d10 != 0) {
                c1d10.LIZ(c2253121D0p, listEmptyList, it, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent$initAdapterDataObserver$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        aLambdaS122S0400000_48.invoke(Boolean.valueOf(bool.booleanValue()));
                        return Unit.INSTANCE;
                    }
                });
            } else {
                aLambdaS122S0400000_48.invoke(Boolean.TRUE);
            }
        }
    }

    public static final void onChanged$20(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZ(PlayEvent.PLAYCOMPLETE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("photosPlayCompleted,aid=");
            sb.append(it);
            IMLog.LIZIZ("FeedImShareGuidePresent", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(it, ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZIZ.getAweme().getAid())) {
                ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZJ.invoke("playComplete-photos", MobTriggerMode.PLAYCOMPLETE);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("photosPlayCompleted, aid not equal,videoItemParams.aid=");
            sb2.append(((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZIZ.getAweme().getAid());
            IMLog.LIZIZ("FeedImShareGuidePresent", StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$21(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        C1076240e0J c1076240e0J;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZ(PlayEvent.PLAYCOMPLETE) && Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Aweme aweme = ((FeedImShareGuideObserver) aObserverS274S0100000_48.l0).LIZIZ.getAweme();
            Object obj2 = it.LIZIZ;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                FeedImShareGuideObserver feedImShareGuideObserver = (FeedImShareGuideObserver) aObserverS274S0100000_48.l0;
                if (Intrinsics.areEqual(c1076240e0J.LIZJ, aweme.getAid()) && c1076240e0J.LIZIZ == 100.0f) {
                    feedImShareGuideObserver.LIZJ.invoke("playComplete-story", MobTriggerMode.PLAYCOMPLETE);
                }
            }
        }
    }

    public static final void onChanged$22(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            FeedGuideShareBtnBizPresenter feedGuideShareBtnBizPresenter = (FeedGuideShareBtnBizPresenter) aObserverS274S0100000_48.l0;
            AbstractC1856390yIc abstractC1856390yIc = feedGuideShareBtnBizPresenter.f;
            if (abstractC1856390yIc != null) {
                abstractC1856390yIc.LIZ();
            }
            View view = feedGuideShareBtnBizPresenter.c;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, feedGuideShareBtnBizPresenter.i);
            }
            feedGuideShareBtnBizPresenter.U(AFLambdaS407S0000000_48.get$arr$(63));
            return;
        }
        FeedGuideShareBtnBizPresenter feedGuideShareBtnBizPresenter2 = (FeedGuideShareBtnBizPresenter) aObserverS274S0100000_48.l0;
        feedGuideShareBtnBizPresenter2.getClass();
        Set<String> set = C1118880f75.LIZ;
        C1118880f75.LIZ(feedGuideShareBtnBizPresenter2.videoItemParams.getAweme().getAid(), false);
        feedGuideShareBtnBizPresenter2.U(AFLambdaS407S0000000_48.get$arr$(62));
    }

    public static final void onChanged$23(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean zBooleanValue;
        int iIntValue = ((Number) obj).intValue();
        FeedBrandExposeVM feedBrandExposeVM = (FeedBrandExposeVM) aObserverS274S0100000_48.l0;
        if (feedBrandExposeVM.e) {
            Boolean bool = (Boolean) ((LinkedHashMap) feedBrandExposeVM.b).get("STATE_PAGER_CHANGE");
            boolean z = true;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (iIntValue != ((FeedBrandExposeVM) aObserverS274S0100000_48.l0).i) {
                z = false;
            }
            if (zBooleanValue != z) {
                ((FeedBrandExposeVM) aObserverS274S0100000_48.l0).b.put("STATE_PAGER_CHANGE", Boolean.valueOf(z));
                ((FeedBrandExposeVM) aObserverS274S0100000_48.l0).al1();
            }
        }
    }

    public static final void onChanged$26(AObserverS274S0100000_48 aObserverS274S0100000_48, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).U()) {
            ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).V("onHandlePauseP");
            ((C1D92) ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).g.getValue()).LIZ();
            ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).getClass();
            Disposable disposable = ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).h;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).p = Boolean.FALSE;
    }

    public static final void onChanged$27(AObserverS274S0100000_48 aObserverS274S0100000_48, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).U()) {
            boolean zAreEqual = Intrinsics.areEqual(((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).p, Boolean.FALSE);
            RPFeedBtnPresenter rPFeedBtnPresenter = (RPFeedBtnPresenter) aObserverS274S0100000_48.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHandleResumeP, alreadyPause: ");
            sb.append(zAreEqual);
            rPFeedBtnPresenter.V(StringBuilderCache.release(sb));
            RoundCornerFrameLayout roundCornerFrameLayoutT = ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).T();
            if (roundCornerFrameLayoutT != null && roundCornerFrameLayoutT.getVisibility() == 8 && zAreEqual) {
                ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).Z(true);
            }
        }
        ((RPFeedBtnPresenter) aObserverS274S0100000_48.l0).p = Boolean.TRUE;
    }

    public static final void onChanged$3(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        SocialTabStatus status = (SocialTabStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        SocialTabStatusViewProxy socialTabStatusViewProxy = (SocialTabStatusViewProxy) ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).d.getValue();
        socialTabStatusViewProxy.getClass();
        if (status == SocialTabStatus.NORMAL) {
            ViewExtensionsKt.makeGone((View) socialTabStatusViewProxy.LIZLLL.getValue());
            socialTabStatusViewProxy.LIZJ.invoke(Boolean.TRUE);
        } else {
            ViewExtensionsKt.LJIIIIZZ((View) socialTabStatusViewProxy.LIZLLL.getValue());
            socialTabStatusViewProxy.LIZIZ.LIZ(status, socialTabStatusViewProxy.LIZ);
            socialTabStatusViewProxy.LIZJ.invoke(Boolean.FALSE);
        }
    }

    public static final void onChanged$31(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean z;
        SocialTabVisibleState it = (SocialTabVisibleState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialStoryTabMySelfComponent socialStoryTabMySelfComponent = (SocialStoryTabMySelfComponent) aObserverS274S0100000_48.l0;
        boolean z2 = it.LIZ;
        SocialTabVisibleState.VisibleChangeType visibleChangeType = it.LIZIZ;
        Object objInvoke = socialStoryTabMySelfComponent.d.LJI.invoke(C1D0T.class);
        SocialTabStatus socialTabStatusLJJJI = null;
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (visibleChangeType == SocialTabVisibleState.VisibleChangeType.TAB_SWITCH_CHANGE) {
            if (z2) {
                C2253271D1e.LJ((String) socialStoryTabMySelfComponent.c.getValue(), "select story tab");
            }
            if (socialStoryTabMySelfComponent.f) {
                if (z2) {
                    if (c1d0t != null) {
                        socialTabStatusLJJJI = c1d0t.LJJJI();
                    }
                    if (socialTabStatusLJJJI == SocialTabStatus.EMPTY) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1014610cOu.LIZ("show", z);
                } else {
                    return;
                }
            } else if (!z2) {
                return;
            }
            if (socialStoryTabMySelfComponent.getFragment().getView() != null) {
                socialStoryTabMySelfComponent.LLFZ();
            }
        }
    }

    public static final void onChanged$32(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        String str;
        User user;
        C1016980cSj node = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(node, "node");
        if (Intrinsics.areEqual(node.LIZIZ, "USER") && (str = node.LIZ) != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeNodeSwitch :");
            sb.append(node.LIZ);
            sb.append(" -> ");
            sb.append(node.LIZIZ);
            sb.append(", ");
            sb.append(((StoryProfileLogicPanda) aObserverS274S0100000_48.l0).LIZJ);
            C2253271D1e.LJ("tab_landing", StringBuilderCache.release(sb));
            StoryProfileLogicPanda storyProfileLogicPanda = (StoryProfileLogicPanda) aObserverS274S0100000_48.l0;
            if (storyProfileLogicPanda.LIZJ > 0 && (user = storyProfileLogicPanda.LIZ) != null && C1D01.LIZIZ(user, "profile_tab_select")) {
                C2253271D1e.LJ("tab_landing", "refresh show tab by user");
                User user2 = storyProfileLogicPanda.LIZ;
                if (user2 != null) {
                    C19512111Fk.LIZIZ.notifyUserTabChange(user2);
                }
            }
            ((StoryProfileLogicPanda) aObserverS274S0100000_48.l0).LIZJ++;
        }
    }

    public static final void onChanged$34(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        boolean z;
        C1355760lH9 data = (C1355760lH9) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C1D9C c1d9c = (C1D9C) aObserverS274S0100000_48.l0;
        c1d9c.getClass();
        if (data.LIZIZ == 1 && data.LIZJ == 0 && Intrinsics.areEqual(c1d9c.LIZJ, data.LIZ)) {
            c1d9c.LIZLLL();
            return;
        }
        if (data.LIZIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && data.LIZJ == 0 && Intrinsics.areEqual(c1d9c.LIZJ, data.LIZ)) {
            throw null;
        }
        if (data.LIZJ != 2 && data.LIZJ != 3) {
            return;
        }
        c1d9c.LIZIZ();
        throw null;
    }

    public static final void onChanged$4(AObserverS274S0100000_48 aObserverS274S0100000_48, Object obj) {
        SocialTabLoadMoreStatus status = (SocialTabLoadMoreStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        C1D1J c1d1j = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).f;
        if (c1d1j != null) {
            c1d1j.resetLoadMoreState();
        }
        int i = C1103450eiC.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    C1D1J c1d1j2 = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).f;
                    if (c1d1j2 != null) {
                        c1d1j2.LLLLLLLLLL();
                        return;
                    }
                    return;
                }
            }
            C1D1J c1d1j3 = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).f;
            if (c1d1j3 != null) {
                c1d1j3.LLLLLLZZ();
                return;
            }
            return;
        }
        C1D1J c1d1j4 = ((SocialTabCommonComponent) aObserverS274S0100000_48.l0).f;
        if (c1d1j4 != null) {
            c1d1j4.showLoadMoreLoading();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObserverS274S0100000_48 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS274S0100000_48.onChanged$1(Y.AObserverS274S0100000_48, java.lang.Object):void");
    }
}
