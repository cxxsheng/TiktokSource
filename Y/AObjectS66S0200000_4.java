package Y;

import X.AnonymousClass0941;
import X.C08NJ;
import X.C09CE;
import X.C09DR;
import X.C1231970i3U;
import X.C1303030ju6;
import X.C1330030kbe;
import X.C1689490txQ;
import X.C1D74;
import X.C2031607qp;
import X.C2262708n0;
import X.C2266308na;
import X.C2299708sy;
import X.C2299808sz;
import X.C2311108uo;
import X.C2313208v9;
import X.C2340008zT;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import X.InterfaceC2311808uv;
import Y.ARunnableS77S0300000_4;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutComponentExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.desc.DescPresenter;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.api.SimilarChallengeSearchApi;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeFilterBlock;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.FilterWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.RedesignNormalTitleWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.SimilarChallengeExposedWidget;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeBillboard;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeFunctionPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.LandscapeAboveControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeInvalidFeedModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.LandscapeTouchFrameLayout;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class AObjectS66S0200000_4 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$1(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ((QPlayVM) aObjectS66S0200000_4.l0).c.removeObserver(aObjectS66S0200000_4);
        ((HangoutComponentExtension) aObjectS66S0200000_4.l1).mobRenderFirstFrame(0);
    }

    public static final void onChanged$15(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ((LandscapeFragmentBasePresenter) aObjectS66S0200000_4.l0).LLJLLL().o.removeObserver(aObjectS66S0200000_4);
        ((LandscapeFragmentBasePresenter) aObjectS66S0200000_4.l0).LLJLIL((LandscapeFeedItem) ((QModel) aObjectS66S0200000_4.l1));
    }

    public static final void onChanged$20(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MediatorLiveData) aObjectS66S0200000_4.l0).removeObserver(aObjectS66S0200000_4);
            ((ValueAnimator) aObjectS66S0200000_4.l1).start();
        }
    }

    public static final void onChanged$21(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ((Observer) aObjectS66S0200000_4.l0).onChanged(obj);
        Job job = (Job) ((Ref.ObjectRef) aObjectS66S0200000_4.l1).element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static final void onChanged$22(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ((Observer) aObjectS66S0200000_4.l0).onChanged(obj);
        Job job = (Job) ((Ref.ObjectRef) aObjectS66S0200000_4.l1).element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static final void onChanged$23(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ((LandscapeTouchFrameLayout) aObjectS66S0200000_4.l1).setCanTouch(!((C2299708sy) aObjectS66S0200000_4.l0).LLJZ().Bl1());
    }

    public static final void onChanged$6(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        if (obj != null) {
            ((Function1) aObjectS66S0200000_4.l0).invoke(obj);
        } else {
            ((Function0) aObjectS66S0200000_4.l1).invoke();
        }
    }

    public static final void onChanged$7(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        if (obj != null) {
            ((Function1) aObjectS66S0200000_4.l0).invoke(obj);
        } else {
            ((Function0) aObjectS66S0200000_4.l1).invoke();
        }
    }

    public static final void onChanged$8(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Continuation continuation = (Continuation) aObjectS66S0200000_4.l0;
        if (obj == null) {
            obj = CollectionsKt__CollectionsKt.emptyList();
        }
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
        QArchLiveData qArchLiveData = (QArchLiveData) aObjectS66S0200000_4.l1;
        if (qArchLiveData != null) {
            qArchLiveData.removeObserver(aObjectS66S0200000_4);
        }
    }

    public static final void onChanged$9(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        QPlayVM qPlayVM = ((C1231970i3U) aObjectS66S0200000_4.l1).mQPlayVM;
        if (qPlayVM != null) {
            qPlayVM.c.removeObserver(aObjectS66S0200000_4);
            ((C1231970i3U) aObjectS66S0200000_4.l1).LLLLLLL((List) aObjectS66S0200000_4.l0, false);
        }
    }

    public static final void onChanged$10(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) obj;
        Intrinsics.checkNotNull(landscapeFeedItem);
        CastSourceUIManager.INSTANCE.forceReplay(new AnonymousClass0941(landscapeFeedItem, ((Fragment) aObjectS66S0200000_4.l0).getActivity(), ((OLandscapeCastIconPresenter) aObjectS66S0200000_4.l1).LLJZIJLIL(), ((OLandscapeCastIconPresenter) aObjectS66S0200000_4.l1).LLJZ(), ((OLandscapeCastIconPresenter) aObjectS66S0200000_4.l1).LLJLLL(), new ALambdaS835S0100000_4((OLandscapeCastIconPresenter) aObjectS66S0200000_4.l1, 365)));
    }

    public static final void onChanged$13(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Boolean bool = (Boolean) obj;
        C2299808sz c2299808sz = (C2299808sz) aObjectS66S0200000_4.l0;
        if (c2299808sz.b && !c2299808sz.LLJZIJLIL().H && bool.booleanValue()) {
            C09CE.LJJIFFI(((LandscapeFeedItem) aObjectS66S0200000_4.l1).getAweme(), ((C2299808sz) aObjectS66S0200000_4.l0).LLJZ().g1);
            ((C2299808sz) aObjectS66S0200000_4.l0).LLJZIJLIL().H = true;
        }
    }

    public static final void onChanged$14(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Boolean bool = (Boolean) obj;
        ViewPager2 viewPager2 = (ViewPager2) aObjectS66S0200000_4.l0;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(!bool.booleanValue());
        }
        if (bool.booleanValue()) {
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) aObjectS66S0200000_4.l1;
            smartRefreshLayout.f8325J = false;
            smartRefreshLayout.LIZIZ(false);
            ((SmartRefreshLayout) aObjectS66S0200000_4.l1).setEnableRefresh(false);
            return;
        }
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) aObjectS66S0200000_4.l1;
        smartRefreshLayout2.f8325J = true;
        smartRefreshLayout2.LIZIZ(true);
        ((SmartRefreshLayout) aObjectS66S0200000_4.l1).setEnableRefresh(true);
    }

    public static final void onChanged$18(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2340008zT) aObjectS66S0200000_4.l0).getQuery().gone();
            return;
        }
        C2340008zT c2340008zT = (C2340008zT) aObjectS66S0200000_4.l0;
        if (c2340008zT.u) {
            return;
        }
        c2340008zT.getQuery().visibility(LandscapeDanmakuModuleKt.LIZ((QModel) aObjectS66S0200000_4.l1));
    }

    public static final void onChanged$2(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Aweme aweme;
        List<TextExtraStruct> textExtra;
        if (!((DescPresenter) aObjectS66S0200000_4.l0).f8621m) {
            if (((TextView) aObjectS66S0200000_4.l1).getLocalVisibleRect(new Rect())) {
                DescPresenter descPresenter = (DescPresenter) aObjectS66S0200000_4.l0;
                descPresenter.f8621m = true;
                SearchCardParams searchCardParams = descPresenter.h;
                if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (textExtra = aweme.getTextExtra()) != null && textExtra.size() > 0) {
                    Task.call(new ACallableS104S0200000_4(textExtra, descPresenter, 0), MobClickHelper.getExecutorService());
                }
            }
        }
    }

    public static final void onChanged$24(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        String aid;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        Aweme aweme = (Aweme) aObjectS66S0200000_4.l0;
        C2031607qp c2031607qp = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, awemeCommentCount.LIZ)) {
            Long l = (Long) aObjectS66S0200000_4.l1;
            long j = awemeCommentCount.LIZIZ;
            if (l == null || l.longValue() != j) {
                String str = awemeCommentCount.LIZ;
                if (str != null) {
                    c2031607qp = new C2031607qp(str, awemeCommentCount.LIZIZ);
                }
                EventBusWrapper.post(c2031607qp);
            }
        }
    }

    public static final void onChanged$0(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        C2262708n0 c2262708n0LIZJ;
        List<DitoActionModel> actions;
        Integer value = ((DitoLoadMoreModel) aObjectS66S0200000_4.l0).LJIIIIZZ.getValue();
        if ((value == null || value.intValue() != 0) && (c2262708n0LIZJ = ((DitoLoadMoreModel) aObjectS66S0200000_4.l0).LIZJ()) != null && c2262708n0LIZJ.LIZJ()) {
            ((DitoLoadMoreModel) aObjectS66S0200000_4.l0).LJIIIIZZ.setValue(0);
            DitoViewModel ditoViewModel = (DitoViewModel) aObjectS66S0200000_4.l1;
            DitoNode ditoNode = ((DitoLoadMoreModel) aObjectS66S0200000_4.l0).LIZIZ.LIZ;
            if (ditoNode != null) {
                actions = ditoNode.getActions("loadMore");
            } else {
                actions = null;
            }
            DitoViewModel.LIZJ(ditoViewModel, actions, null, null, null, null, 30);
        }
    }

    public static final void onChanged$11(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        String aid;
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aObjectS66S0200000_4.l0;
        Intrinsics.checkNotNull(landscapeFeedItem, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, obj) && ((OLandscapeFunctionPresenter) aObjectS66S0200000_4.l1).LLJZ().sl1(landscapeFeedItem)) {
            ((OLandscapeFunctionPresenter) aObjectS66S0200000_4.l1).getQContext().getUiManager().setVisibility(LandscapeAboveControlModule.class, 0);
            ((OLandscapeFunctionPresenter) aObjectS66S0200000_4.l1).getQContext().getUiManager().setVisibility(LandscapeInvalidFeedModule.class, 0);
        }
    }

    public static final void onChanged$12(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        String aid;
        FragmentActivity activity;
        QModel qModel = (QModel) aObjectS66S0200000_4.l0;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        Aweme aweme = landscapeFeedItem.getAweme();
        FragmentActivity activity2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, obj) && ((C2266308na) aObjectS66S0200000_4.l1).LLJZ().sl1(landscapeFeedItem)) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Fragment fragment = ((C2266308na) aObjectS66S0200000_4.l1).getQContext().getFragment();
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            if (commentServiceLLLL.LLJZ(activity)) {
                CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                Fragment fragment2 = ((C2266308na) aObjectS66S0200000_4.l1).getQContext().getFragment();
                if (fragment2 != null) {
                    activity2 = fragment2.getActivity();
                }
                commentServiceLLLL2.LJJLL(activity2);
            }
        }
    }

    public static final void onChanged$16(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        String aid;
        Dialog dialog;
        Dialog dialog2;
        QModel qModel = (QModel) aObjectS66S0200000_4.l0;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, obj) && ((C2313208v9) aObjectS66S0200000_4.l1).LLJZ().sl1(landscapeFeedItem) && (dialog = ((C2313208v9) aObjectS66S0200000_4.l1).u) != null && dialog.isShowing() && (dialog2 = ((C2313208v9) aObjectS66S0200000_4.l1).u) != null) {
            dialog2.dismiss();
        }
    }

    public static final void onChanged$19(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        ArrayList arrayList;
        String[] strArr;
        C08NJ c08nj = ((C1D74) aObjectS66S0200000_4.l0).c;
        if (c08nj != null && (strArr = c08nj.LIZJ) != null) {
            arrayList = new ArrayList();
            for (String str : strArr) {
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                if (awemeById != null) {
                    arrayList.add(awemeById);
                }
            }
        } else {
            arrayList = null;
        }
        HashMap map = new HashMap();
        map.put("enter_method", "click_avatar_share_button");
        map.put("enter_from", "others_homepage");
        map.put("user_id", AccountProxyService.get().userService().getCurUserId());
        ShareUtilImpl.LJJJLIIL().LJJJJI(ViewUtils.getActivity((C1D74) aObjectS66S0200000_4.l0), ((C1D74) aObjectS66S0200000_4.l0).b, arrayList, map);
        ((MutableLiveData) aObjectS66S0200000_4.l1).removeObserver(aObjectS66S0200000_4);
    }

    public static final void onChanged$3(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FilterWidget) aObjectS66S0200000_4.l0).b.setVisibility(0);
            FilterWidget filterWidget = (FilterWidget) aObjectS66S0200000_4.l0;
            if (filterWidget.l == null) {
                ChallengeFilterBlock challengeFilterBlock = new ChallengeFilterBlock((View) aObjectS66S0200000_4.l1);
                View view = challengeFilterBlock.LIZIZ;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(challengeFilterBlock, 165));
                }
                filterWidget.l = challengeFilterBlock;
            }
            FilterWidget filterWidget2 = (FilterWidget) aObjectS66S0200000_4.l0;
            ChallengeFilterBlock challengeFilterBlock2 = filterWidget2.l;
            if (challengeFilterBlock2 != null) {
                ChallengeDetailParam detailParam = filterWidget2.LJIJI().b;
                Intrinsics.checkNotNullParameter(detailParam, "detailParam");
                challengeFilterBlock2.LJII = detailParam;
            }
        } else {
            ((FilterWidget) aObjectS66S0200000_4.l0).b.setVisibility(8);
        }
        ((FilterWidget) aObjectS66S0200000_4.l0).f8872m.setValue(Unit.INSTANCE);
    }

    public static final void onChanged$4(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        boolean z;
        int i;
        final Challenge challenge = (Challenge) obj;
        Object parent = ((DmtTextView) aObjectS66S0200000_4.l0).getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        if (((View) parent).getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        DmtTextView dmtTextView = (DmtTextView) aObjectS66S0200000_4.l0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        dmtTextView.setGravity(i);
        ((DmtTextView) aObjectS66S0200000_4.l0).setMaxLines(1);
        DmtTextView dmtTextView2 = (DmtTextView) aObjectS66S0200000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(challenge.getChallengeName());
        dmtTextView2.setText(StringBuilderCache.release(sb));
        final DmtTextView dmtTextView3 = (DmtTextView) aObjectS66S0200000_4.l0;
        final RedesignNormalTitleWidget redesignNormalTitleWidget = (RedesignNormalTitleWidget) aObjectS66S0200000_4.l1;
        TimonTransmit.android_view_View_post(dmtTextView3, new Runnable() { // from class: X.08f6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iMeasureText;
                TextPaint paint;
                int size;
                DmtTextView textView = dmtTextView3;
                Challenge challenge2 = challenge;
                Intrinsics.checkNotNull(challenge2);
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(challenge2, "challenge");
                ChallengeBillboard challengeBillboard = challenge2.challengeBillboard;
                int verticalType = challenge2.getVerticalType();
                int billBoardRank = challenge2.getBillBoardRank();
                String challengeName = challenge2.getChallengeName();
                Context context = textView.getContext();
                boolean z2 = true;
                if (context != null && challengeName != null && challengeName.length() != 0 && (paint = textView.getPaint()) != null) {
                    if (verticalType == 2 && billBoardRank > 0) {
                        size = new C2213308f2(context, billBoardRank).getSize(paint, challengeName, challengeName.length() - 1, challengeName.length(), paint.getFontMetricsInt());
                    } else if (challengeBillboard != null) {
                        size = new C2268608nx(challengeBillboard.getRank(), context.getResources().getString(R.string.__res_0x7f1110ce)).getSize(paint, challengeName, challengeName.length() - 1, challengeName.length(), paint.getFontMetricsInt());
                    } else if (challenge2.isTrending()) {
                        size = 164;
                    } else {
                        size = 0;
                    }
                    iMeasureText = (int) (paint.measureText(challengeName) + size);
                } else {
                    iMeasureText = 0;
                }
                if (iMeasureText < textView.getMeasuredWidth()) {
                    z2 = false;
                    DmtTextView dmtTextView4 = dmtTextView3;
                    TimonTransmit.android_view_View_post(dmtTextView4, new ARunnableS77S0300000_4(dmtTextView4, challenge, redesignNormalTitleWidget.LJIJI().b, 0));
                }
                redesignNormalTitleWidget.LJIJI().z.setValue(Boolean.valueOf(z2));
            }
        });
    }

    public static final void onChanged$5(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Challenge challenge = (Challenge) obj;
        ChallengeDetailParam challengeDetailParam = ((SimilarChallengeExposedWidget) aObjectS66S0200000_4.l0).LJIJI().b;
        if (C1330030kbe.LIZJ(challenge, challengeDetailParam) && C1330030kbe.LIZ(challenge, challengeDetailParam) == 1 && ABManager.getInstance().getBooleanValue(true, "challenge_detail_layout_v2_show_similar_section", 31744, false)) {
            ((SimilarChallengeExposedWidget) aObjectS66S0200000_4.l0).b.setVisibility(4);
            SimilarChallengeSearchApi.RealApi realApi = SimilarChallengeSearchApi.LIZ;
            String challengeName = challenge.getChallengeName();
            if (challengeName == null) {
                challengeName = "";
            }
            SimilarChallengeSearchApi.LIZ(0L, challengeName, "").subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS227S0300000_4((View) aObjectS66S0200000_4.l1, challenge, (SimilarChallengeExposedWidget) aObjectS66S0200000_4.l0, 12), 9), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((SimilarChallengeExposedWidget) aObjectS66S0200000_4.l0, 151), 9));
            return;
        }
        ((SimilarChallengeExposedWidget) aObjectS66S0200000_4.l0).b.setVisibility(8);
    }

    public static final void onChanged$17(AObjectS66S0200000_4 aObjectS66S0200000_4, Object obj) {
        Aweme aweme;
        Video video;
        Integer numValueOf;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        C1689490txQ playInfo;
        String aid;
        DPlayerState playerState;
        boolean z;
        C09DR player2;
        Aweme aweme2;
        MutableLiveData<Boolean> mutableLiveData;
        Integer num = (Integer) obj;
        TipsPresenter tipsPresenter = (TipsPresenter) aObjectS66S0200000_4.l0;
        if (tipsPresenter.b && tipsPresenter.LLJZ().al1(((TipsPresenter) aObjectS66S0200000_4.l0).l)) {
            LandscapeFeedItem landscapeFeedItem = ((TipsPresenter) aObjectS66S0200000_4.l0).l;
            String string = null;
            if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && numValueOf.intValue() > 0 && num.intValue() > 0) {
                int iIntValue = numValueOf.intValue() - (num.intValue() % numValueOf.intValue());
                if (!((TipsPresenter) aObjectS66S0200000_4.l0).LLJZ().hasNext() && !((TipsPresenter) aObjectS66S0200000_4.l0).LLLIILIL()) {
                    return;
                }
                if (iIntValue < 5000 && iIntValue >= 0) {
                    IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                    InterfaceC2311808uv interfaceC2311808uvI0 = iDanmakuServiceLIZ.i0(((TipsPresenter) aObjectS66S0200000_4.l0).getQContext().activity());
                    Integer value = ((TipsPresenter) aObjectS66S0200000_4.l0).LLJLLL().c.getValue();
                    if (value != null && value.intValue() == 0) {
                        Boolean value2 = ((TipsPresenter) aObjectS66S0200000_4.l0).LLJZIJLIL().i.getValue();
                        Boolean bool = Boolean.TRUE;
                        if (!Intrinsics.areEqual(value2, bool) && !((TipsPresenter) aObjectS66S0200000_4.l0).LLJZ().Bl1() && !Intrinsics.areEqual(((TipsPresenter) aObjectS66S0200000_4.l0).LLJZ().C.getValue(), bool) && !((TipsPresenter) aObjectS66S0200000_4.l0).LLJZIJLIL().Yk1() && ((!C1303030ju6.LIZ || ((mutableLiveData = ((TipsPresenter) aObjectS66S0200000_4.l0).LLJZIJLIL().I) != null && Intrinsics.areEqual(mutableLiveData.getValue(), bool))) && (interfaceC1684230tow = ((TipsPresenter) aObjectS66S0200000_4.l0).h) != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null && playInfo.LJJLIIIJILLIZJL() > 5000 && !interfaceC2311808uvI0.OK())) {
                            ICastService companion = ICastService.LIZ.getInstance();
                            LandscapeFeedItem landscapeFeedItem2 = ((TipsPresenter) aObjectS66S0200000_4.l0).l;
                            if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            if (!companion.LJIIL(aid)) {
                                int i = (iIntValue / 1000) + 1;
                                TipsPresenter tipsPresenter2 = (TipsPresenter) aObjectS66S0200000_4.l0;
                                if (i == tipsPresenter2.w) {
                                    return;
                                }
                                tipsPresenter2.w = i;
                                InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(tipsPresenter2.getQContext());
                                if (interfaceC1684230towLIZ != null && (player2 = interfaceC1684230towLIZ.getPlayer()) != null) {
                                    playerState = player2.getPlayerState();
                                } else {
                                    playerState = null;
                                }
                                if (playerState == DPlayerState.STATE_PAUSED) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (((TipsPresenter) aObjectS66S0200000_4.l0).LLLIILIL()) {
                                    Fragment fragment = ((TipsPresenter) aObjectS66S0200000_4.l0).getQContext().getFragment();
                                    if (fragment != null) {
                                        string = fragment.getString(R.string.__res_0x7f115556, Integer.valueOf(i));
                                    }
                                    TipsPresenter tipsPresenter3 = (TipsPresenter) aObjectS66S0200000_4.l0;
                                    tipsPresenter3.A = new C2311108uo("取消", new ALambdaS888S0100000_4(tipsPresenter3, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                                    TipsPresenter tipsPresenter4 = (TipsPresenter) aObjectS66S0200000_4.l0;
                                    TipsPresenter.LLLILZ(tipsPresenter4, string, 10, !z, tipsPresenter4.A, R.drawable.__res_0x7f081f6b, false, 32);
                                    if (((Ref.BooleanRef) aObjectS66S0200000_4.l1).element) {
                                        ((TipsPresenter) aObjectS66S0200000_4.l0).LLJZIJLIL().G.postValue(bool);
                                    }
                                } else {
                                    TipsPresenter tipsPresenter5 = (TipsPresenter) aObjectS66S0200000_4.l0;
                                    boolean z2 = !z;
                                    if (tipsPresenter5.LLJZ().xl1()) {
                                        Fragment fragment2 = tipsPresenter5.getQContext().getFragment();
                                        if (fragment2 != null) {
                                            string = fragment2.getString(R.string.__res_0x7f115556, Integer.valueOf(i));
                                        }
                                        TipsPresenter.LLLILZ(tipsPresenter5, string, 10, z2, null, R.drawable.__res_0x7f081f6b, false, 40);
                                    } else {
                                        Fragment fragment3 = tipsPresenter5.getQContext().getFragment();
                                        if (fragment3 != null) {
                                            string = fragment3.getString(R.string.__res_0x7f115555, Integer.valueOf(i));
                                        }
                                        TipsPresenter.LLLILZ(tipsPresenter5, string, 10, z2, null, 0, false, 56);
                                    }
                                }
                                ((Ref.BooleanRef) aObjectS66S0200000_4.l1).element = false;
                                return;
                            }
                        }
                    }
                    ((TipsPresenter) aObjectS66S0200000_4.l0).LLLIL();
                    return;
                }
                TipsPresenter tipsPresenter6 = (TipsPresenter) aObjectS66S0200000_4.l0;
                if (tipsPresenter6.w < tipsPresenter6.x) {
                    tipsPresenter6.LLLIL();
                }
                ((Ref.BooleanRef) aObjectS66S0200000_4.l1).element = true;
            }
        }
    }

    public AObjectS66S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
