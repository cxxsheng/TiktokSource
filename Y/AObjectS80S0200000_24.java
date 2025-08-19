package Y;

import X.AbstractC1051800dMt;
import X.AbstractC1074670dxm;
import X.AbstractC1078560e43;
import X.C0QX3;
import X.C0Z15;
import X.C0ZHL;
import X.C1020003s3;
import X.C1027790ckA;
import X.C1046450dEG;
import X.C1048280dHD;
import X.C1050560dKt;
import X.C1050920dLT;
import X.C1051540dMT;
import X.C1051560dMV;
import X.C1051640dMd;
import X.C1052020dNF;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1078570e44;
import X.C1658270t94;
import X.C882490Ycu;
import X.C896350YzG;
import X.InterfaceC1055630dT4;
import X.InterfaceC1071160ds7;
import X.ViewOnLongClickListenerC1078020e3B;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.CmtBtnPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BugFixConfig;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.ability.RefreshAnimationComponent;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText.EditTextPresenterV2;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchMultiBarModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchBar;
import com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class AObjectS80S0200000_24 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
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
        }
    }

    public static final void onChanged$1(AObjectS80S0200000_24 aObjectS80S0200000_24, Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            ((AbstractC1074670dxm) aObjectS80S0200000_24.l0).removeObserver(aObjectS80S0200000_24);
            ((AbstractC1078560e43) aObjectS80S0200000_24.l1).detach();
            ((AbstractC1078560e43) aObjectS80S0200000_24.l1).unbind();
        }
    }

    public static final void onChanged$0(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        Lifecycle.Event event = (Lifecycle.Event) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            ((AbstractC1074670dxm) aObjectS80S0200000_24.l0).removeObserver(aObjectS80S0200000_24);
            ((C1078570e44) aObjectS80S0200000_24.l1).aK().clear();
            ((List) ((C1078570e44) aObjectS80S0200000_24.l1).i.getValue()).clear();
        }
        C1078570e44 c1078570e44 = (C1078570e44) aObjectS80S0200000_24.l1;
        c1078570e44.f = event;
        c1078570e44.LIZ();
    }

    public static final void onChanged$10(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        int i;
        CommentListState commentListState = (CommentListState) obj;
        Intrinsics.checkNotNullParameter(commentListState, "commentListState");
        if (Intrinsics.areEqual(commentListState.LIZLLL, ((Aweme) aObjectS80S0200000_24.l0).getAid()) && commentListState.LIZ == 0) {
            FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aObjectS80S0200000_24.l1;
            if (feedSearchBaseBarPresenter.f10045O) {
                int iLJJLJ = feedSearchBaseBarPresenter.LJJLJ() + 1;
                SearchMultiBarModel searchMultiBarModel = feedSearchBaseBarPresenter.D;
                if (searchMultiBarModel != null) {
                    i = searchMultiBarModel.LJ;
                } else {
                    i = 0;
                }
                feedSearchBaseBarPresenter.LJJLIIJ(iLJJLJ, i);
            }
            feedSearchBaseBarPresenter.f10045O = false;
        }
    }

    public static final void onChanged$11(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) throws Throwable {
        String hotSpot;
        HotSearchItem hotSearchItem = (HotSearchItem) obj;
        if (hotSearchItem != null) {
            String word = hotSearchItem.getWord();
            Aweme aweme = (Aweme) aObjectS80S0200000_24.l0;
            if (aweme != null) {
                hotSpot = aweme.getHotSpot();
            } else {
                hotSpot = null;
            }
            if (TextUtils.equals(word, hotSpot)) {
                ((HotSpotDiscussView) aObjectS80S0200000_24.l1).setHotSearchItem(hotSearchItem);
                ((HotSpotDiscussView) aObjectS80S0200000_24.l1).LJFF();
            }
        }
    }

    public static final void onChanged$15(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String aid = ((SearchAiOriginalCommentModule) aObjectS80S0200000_24.l0).e.getAid();
        if (aid != null && aid.length() != 0) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, ((SearchAiOriginalCommentModule) aObjectS80S0200000_24.l0).e);
            ((SearchAiOriginalCommentModule) aObjectS80S0200000_24.l0).L0(awemeCommentCount.LIZIZ, (View) aObjectS80S0200000_24.l1);
        }
    }

    public static final void onChanged$2(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, ((Aweme) aObjectS80S0200000_24.l0).getAid())) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, (Aweme) aObjectS80S0200000_24.l0);
            ((CmtBtnPresenter) aObjectS80S0200000_24.l1).LJJJJIZL(awemeCommentCount.LIZIZ);
        }
    }

    public static final void onChanged$5(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String cid;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LJFF;
        Comment comment = (Comment) aObjectS80S0200000_24.l0;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (TextUtils.equals(str, cid) && awemeCommentCount.LIZLLL == 0) {
            Comment comment2 = (Comment) aObjectS80S0200000_24.l0;
            if (comment2 != null) {
                comment2.setReplyCommentTotal(awemeCommentCount.LIZIZ);
            }
            ((C1048280dHD) aObjectS80S0200000_24.l1).ll1(new ALambdaS908S0100000_24((Comment) aObjectS80S0200000_24.l0, 252));
        }
    }

    public static final void onChanged$9(final AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        View viewViewNullable = ((FeedLongPressLayoutPresenter) aObjectS80S0200000_24.l0).getQuery().viewNullable();
        if (viewViewNullable != null) {
            final LongPressPanelParams longPressPanelParams = (LongPressPanelParams) aObjectS80S0200000_24.l1;
            final FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = (FeedLongPressLayoutPresenter) aObjectS80S0200000_24.l0;
            TimonTransmit.android_view_View_postDelayed(viewViewNullable, new Runnable() { // from class: X.0eOj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QLiveData<String> qLiveData;
                    QLiveData<String> qLiveData2;
                    Lazy lazy = LPPConfigManager.LIZ;
                    LongPressPanelParams fakeParams = longPressPanelParams;
                    Intrinsics.checkNotNullParameter(fakeParams, "fakeParams");
                    LPPConfigManager.LJ(ConfigModuleRepoResult.ResultType.DEFAULT_LOCAL, fakeParams, true);
                    FeedItemFragmentVM feedItemFragmentVM = feedLongPressLayoutPresenter.g;
                    if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
                        qLiveData2.removeObserver(aObjectS80S0200000_24);
                    }
                    FeedItemFragmentVM feedItemFragmentVM2 = feedLongPressLayoutPresenter.g;
                    if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.l) != null) {
                        qLiveData.removeObserver(aObjectS80S0200000_24);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    public static final void onChanged$16(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        FragmentActivity activity;
        Comment comment;
        if (Intrinsics.areEqual(((CommonHorizonPresenter) aObjectS80S0200000_24.l0).j, obj) && (activity = ((Fragment) aObjectS80S0200000_24.l1).getActivity()) != null) {
            Fragment fragment = (Fragment) aObjectS80S0200000_24.l1;
            CommonHorizonPresenter commonHorizonPresenter = (CommonHorizonPresenter) aObjectS80S0200000_24.l0;
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Aweme aweme = commonHorizonPresenter.j;
            Aweme aweme2 = null;
            if (aweme != null) {
                comment = aweme.commentFeedOuterComment;
                aweme2 = aweme.commentFeedOuterAweme;
            } else {
                comment = null;
            }
            String eventType = commonHorizonPresenter.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            commentServiceLLLL.LJJJJLL(activity, fragment, comment, aweme2, eventType, commonHorizonPresenter.videoItemParams.getPageType());
        }
    }

    public static final void onChanged$3(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        Resources resources;
        Boolean bool = (Boolean) obj;
        RefreshAnimationComponent refreshAnimationComponent = (RefreshAnimationComponent) aObjectS80S0200000_24.l0;
        Context context = ((Fragment) aObjectS80S0200000_24.l1).getContext();
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        refreshAnimationComponent.getClass();
        if (context != null && (resources = context.getResources()) != null) {
            if (zBooleanValue) {
                View view = refreshAnimationComponent.c;
                if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f081ec4);
                }
                TextView textView = refreshAnimationComponent.d;
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060621));
                    return;
                }
                return;
            }
            View view2 = refreshAnimationComponent.c;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f081ec6);
            }
            TextView textView2 = refreshAnimationComponent.d;
            if (textView2 == null) {
                return;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060620));
        }
    }

    public static final void onChanged$4(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String uid;
        Aweme awemeLIZIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        CommentRoot<?> commentRootLJIIJJI = ((C1055130dSG) aObjectS80S0200000_24.l0).LJIIJJI();
        if (commentRootLJIIJJI != null) {
            C1055130dSG c1055130dSG = (C1055130dSG) aObjectS80S0200000_24.l0;
            EditTextPresenterV2 editTextPresenterV2 = (EditTextPresenterV2) aObjectS80S0200000_24.l1;
            String userId = followStatus.getUserId();
            User userLIZIZ = commentRootLJIIJJI.LIZIZ();
            CharSequence charSequenceFy0 = null;
            if (userLIZIZ != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(userId, uid)) {
                User userLIZIZ2 = commentRootLJIIJJI.LIZIZ();
                if (userLIZIZ2 != null) {
                    userLIZIZ2.setFollowStatus(followStatus.getFollowStatus());
                }
                CommentRoot<?> commentRootLJIIJJI2 = c1055130dSG.LJIIJJI();
                if (commentRootLJIIJJI2 != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI2);
                } else {
                    awemeLIZIZ = null;
                }
                if (CommentControlUtil.LIZJ(awemeLIZIZ) != 0) {
                    InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG.A;
                    if (interfaceC1055630dT4 != null) {
                        charSequenceFy0 = interfaceC1055630dT4.fy0(false);
                    }
                    editTextPresenterV2.DY(charSequenceFy0);
                }
            }
        }
    }

    public static final void onChanged$6(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String str;
        C1027790ckA c1027790ckA = (C1027790ckA) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged: ");
        TabLandGuideMobEvent tabLandGuideMobEvent = TabLandGuideMobEvent.Click;
        sb.append(tabLandGuideMobEvent.getValue());
        StringBuilderCache.release(sb);
        if (c1027790ckA != null) {
            str = c1027790ckA.LIZJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "homepage_mall")) {
            Lazy lazy = BusinessTabLandGuide.LIZ;
            BusinessTabLandGuide.LIZLLL(((Fragment) aObjectS80S0200000_24.l1).getView(), ((ECCommerceComponent) aObjectS80S0200000_24.l0).getCurrentAweme(), "homepage_hot", tabLandGuideMobEvent.getValue());
        }
    }

    public static final void onChanged$7(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String str;
        C1027790ckA c1027790ckA = (C1027790ckA) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged: ");
        TabLandGuideMobEvent tabLandGuideMobEvent = TabLandGuideMobEvent.Show;
        sb.append(tabLandGuideMobEvent.getValue());
        StringBuilderCache.release(sb);
        if (c1027790ckA != null) {
            str = c1027790ckA.LIZJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "homepage_mall")) {
            Lazy lazy = BusinessTabLandGuide.LIZ;
            BusinessTabLandGuide.LIZLLL(((Fragment) aObjectS80S0200000_24.l1).getView(), ((ECCommerceComponent) aObjectS80S0200000_24.l0).getCurrentAweme(), "homepage_hot", tabLandGuideMobEvent.getValue());
        }
    }

    public static final void onChanged$8(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String strLIZIZ;
        InterfaceC1071160ds7 interfaceC1071160ds7;
        C0Z15 c0z15 = (C0Z15) obj;
        if (c0z15.LIZ == RequestType.REFRESH) {
            int i = C882490Ycu.LIZ[c0z15.LIZJ.ordinal()];
            if (i != 1) {
                if (i == 2 && (interfaceC1071160ds7 = ((AbstractCommentBottomBarModule) aObjectS80S0200000_24.l1).i) != null) {
                    interfaceC1071160ds7.LIZIZ(null);
                    return;
                }
                return;
            }
            CommentService.LIZ.getClass();
            C1055180dSL c1055180dSLLJLL = CommentServiceImpl.LLLL().LJLL(((C0ZHL) aObjectS80S0200000_24.l0).LIZJ, ContentModelTAG.DEFAULT);
            if (c1055180dSLLJLL != null) {
                C896350YzG c896350YzG = ((AbstractCommentBottomBarModule) aObjectS80S0200000_24.l1).j;
                if (c896350YzG != null) {
                    strLIZIZ = c896350YzG.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                c1055180dSLLJLL.Zk1(strLIZIZ, null);
            }
            AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) aObjectS80S0200000_24.l1;
            abstractCommentBottomBarModule.k = null;
            if (!(true ^ (abstractCommentBottomBarModule instanceof DiscussCommentBottomBarModule))) {
                return;
            }
            abstractCommentBottomBarModule.j = null;
            InterfaceC1071160ds7 interfaceC1071160ds72 = abstractCommentBottomBarModule.i;
            if (interfaceC1071160ds72 == null) {
                return;
            }
            interfaceC1071160ds72.LIZIZ(null);
        }
    }

    public static final void onChanged$12(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String uid;
        User user;
        User user2;
        User user3;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        String str = c1050920dLT.LIZ;
        Comment comment = ((ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0).k;
        if (comment != null && (user3 = comment.getUser()) != null) {
            uid = user3.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(str, uid)) {
            int i = c1050920dLT.LIZJ;
            if (i == 1) {
                ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0;
                ImageView imageView = viewOnLongClickListenerC1078020e3B.v;
                if (imageView != null) {
                    Context context = ((View) aObjectS80S0200000_24.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView.setImageDrawable(viewOnLongClickListenerC1078020e3B.j2(R.drawable.__res_0x7f082f92, context));
                }
                DmtTextView dmtTextView = ((ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0).w;
                if (dmtTextView != null) {
                    dmtTextView.setText(R.string.__res_0x7f110b04);
                }
                ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B2 = (ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0;
                viewOnLongClickListenerC1078020e3B2.B = 1;
                Comment comment2 = viewOnLongClickListenerC1078020e3B2.k;
                if (comment2 != null && (user2 = comment2.getUser()) != null) {
                    user2.isBlock = true;
                    return;
                }
                return;
            }
            if (i != 0) {
                return;
            }
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B3 = (ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0;
            ImageView imageView2 = viewOnLongClickListenerC1078020e3B3.v;
            if (imageView2 != null) {
                Context context2 = ((View) aObjectS80S0200000_24.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                imageView2.setImageDrawable(viewOnLongClickListenerC1078020e3B3.j2(R.drawable.__res_0x7f082f94, context2));
            }
            DmtTextView dmtTextView2 = ((ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0).w;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f110b03);
            }
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B4 = (ViewOnLongClickListenerC1078020e3B) aObjectS80S0200000_24.l0;
            viewOnLongClickListenerC1078020e3B4.B = 0;
            Comment comment3 = viewOnLongClickListenerC1078020e3B4.k;
            if (comment3 == null || (user = comment3.getUser()) == null) {
                return;
            }
            user.isBlock = false;
        }
    }

    public static final void onChanged$13(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String aid;
        Pair pair = (Pair) obj;
        if (PinchVideoBottomBarSettings.LIZ() && ((VideoPinchBar) aObjectS80S0200000_24.l0).getPlayPauseViewVisibility() != 0) {
            return;
        }
        String str = (String) pair.getFirst();
        Aweme mAweme = ((VideoPinchBar) aObjectS80S0200000_24.l0).getMAweme();
        String strRu = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        if (!C1020003s3.LIZ(str, aid) || ((VideoPinchBar) aObjectS80S0200000_24.l0).getVisibility() != 0) {
            return;
        }
        if (((Boolean) pair.getSecond()).booleanValue()) {
            IPinchViewModel iPinchViewModel = ((VideoPinchBar) aObjectS80S0200000_24.l0).j;
            if (iPinchViewModel != null) {
                strRu = iPinchViewModel.Ru();
            }
            if (C1020003s3.LIZ(strRu, "click")) {
                ((VideoPinchBar) aObjectS80S0200000_24.l0).LIZ(false);
                return;
            }
        }
        if (!((Boolean) pair.getSecond()).booleanValue() && !((VideoPinchBar) aObjectS80S0200000_24.l0).getMIsPlaying()) {
            ((VideoPinchBar) aObjectS80S0200000_24.l0).LIZ(true);
        } else {
            if (!BugFixConfig.LIZ() || !C0QX3.LIZ((Context) aObjectS80S0200000_24.l1) || !((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            ((VideoPinchBar) aObjectS80S0200000_24.l0).LIZ(false);
        }
    }

    public static final void onChanged$17(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        C1050560dKt c1050560dKt;
        C1051640dMd c1051640dMd;
        final List<AbstractC1051800dMt> list;
        C1051560dMV c1051560dMV;
        C1046450dEG c1046450dEG;
        C1051640dMd c1051640dMd2;
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if ((!t2.isEmpty()) && (c1051640dMd = (c1050560dKt = (C1050560dKt) aObjectS80S0200000_24.l0).a) != null && (list = c1051640dMd.LIZ) != null) {
            C1051540dMT c1051540dMT = (C1051540dMT) aObjectS80S0200000_24.l1;
            final CommentListAdapter commentListAdapter = c1051540dMT.f2858m;
            if (commentListAdapter != null) {
                if (((ArrayList) commentListAdapter.d).isEmpty()) {
                    ((ArrayList) commentListAdapter.d).addAll(list);
                    PostCommentManager postCommentManager = commentListAdapter.h;
                    if (postCommentManager != null && (c1046450dEG = postCommentManager.b) != null && (c1051640dMd2 = c1046450dEG.a) != null) {
                        c1051640dMd2.LIZ = commentListAdapter.d;
                    }
                    TimonTransmit.android_view_View_post(commentListAdapter.c, new Runnable() { // from class: X.0dMa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            commentListAdapter.notifyDataSetChanged();
                        }
                    });
                } else if (!list.isEmpty()) {
                    final int basicItemCount = commentListAdapter.getBasicItemCount();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    ((ArrayList) commentListAdapter.d).clear();
                    ((ArrayList) commentListAdapter.d).addAll(arrayList);
                    TimonTransmit.android_view_View_post(commentListAdapter.c, new Runnable() { // from class: X.0dMX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            commentListAdapter.notifyItemRangeInserted(basicItemCount, list.size() - basicItemCount);
                        }
                    });
                }
            }
            if (c1050560dKt.f == 1) {
                c1051540dMT.vV(false);
                return;
            }
            CommentListAdapter commentListAdapter2 = c1051540dMT.f2858m;
            if (commentListAdapter2 == null || (c1051560dMV = commentListAdapter2.e) == null) {
                return;
            }
            c1051560dMV.b.reset();
        }
    }

    public static final void onChanged$18(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        CommentListAdapter commentListAdapter;
        C1051560dMV c1051560dMV;
        CommentListAdapter commentListAdapter2;
        C1051560dMV c1051560dMV2;
        C1051560dMV c1051560dMV3;
        Pair t2 = (Pair) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (((C1050560dKt) aObjectS80S0200000_24.l0).f == 2) {
            if (!((Boolean) t2.getFirst()).booleanValue()) {
                CommentListAdapter commentListAdapter3 = ((C1051540dMT) aObjectS80S0200000_24.l1).f2858m;
                if (commentListAdapter3 != null && (c1051560dMV3 = commentListAdapter3.e) != null) {
                    c1051560dMV3.h2();
                    return;
                }
                return;
            }
            if (((Number) t2.getSecond()).intValue() > 0 || (commentListAdapter2 = ((C1051540dMT) aObjectS80S0200000_24.l1).f2858m) == null || (c1051560dMV2 = commentListAdapter2.e) == null) {
                return;
            }
            c1051560dMV2.b.reset();
            TextView tvErrorView = c1051560dMV2.c;
            Intrinsics.checkNotNullExpressionValue(tvErrorView, "tvErrorView");
            tvErrorView.setVisibility(0);
            c1051560dMV2.c.setText(c1051560dMV2.a.getContext().getString(R.string.__res_0x7f111821));
            return;
        }
        View view = null;
        if (((Number) t2.getSecond()).intValue() <= 0) {
            View view2 = ((C1051540dMT) aObjectS80S0200000_24.l1).e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noCommentDataView");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = ((C1051540dMT) aObjectS80S0200000_24.l1).e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noCommentDataView");
        } else {
            view = view3;
        }
        view.setVisibility(8);
        if (((Boolean) t2.getFirst()).booleanValue() || (commentListAdapter = ((C1051540dMT) aObjectS80S0200000_24.l1).f2858m) == null || (c1051560dMV = commentListAdapter.e) == null) {
            return;
        }
        c1051560dMV.h2();
    }

    public static final void onChanged$14(AObjectS80S0200000_24 aObjectS80S0200000_24, Object obj) {
        String aid;
        String str;
        String aid2;
        boolean z;
        String str2;
        User author;
        String uid;
        Pair pair = (Pair) obj;
        String str3 = (String) pair.getFirst();
        Aweme aweme = ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).getAweme();
        String strRu = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(str3, aid) && ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).getVisibility() == 0) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                IPinchViewModel iPinchViewModel = ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).g;
                if (iPinchViewModel != null) {
                    strRu = iPinchViewModel.Ru();
                }
                if (C1020003s3.LIZ(strRu, "click")) {
                    ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).LIZ(false);
                    return;
                }
            }
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                VideoPlayPinchBar videoPlayPinchBar = (VideoPlayPinchBar) aObjectS80S0200000_24.l0;
                if (!videoPlayPinchBar.e) {
                    videoPlayPinchBar.LIZ(true);
                    IPinchViewModel iPinchViewModel2 = ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).g;
                    if (iPinchViewModel2 == null || !iPinchViewModel2.Sf0()) {
                        return;
                    }
                    VideoPlayPinchBar videoPlayPinchBar2 = (VideoPlayPinchBar) aObjectS80S0200000_24.l0;
                    videoPlayPinchBar2.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    C1658270t94 pinchParams = videoPlayPinchBar2.getPinchParams();
                    String str4 = "";
                    if (pinchParams == null || (str = pinchParams.LJ) == null) {
                        str = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    Aweme aweme2 = videoPlayPinchBar2.getAweme();
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                    Aweme aweme3 = videoPlayPinchBar2.getAweme();
                    if (aweme3 != null && (author = aweme3.getAuthor()) != null && (uid = author.getUid()) != null) {
                        str4 = uid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str4);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_screen");
                    IPinchViewModel iPinchViewModel3 = videoPlayPinchBar2.g;
                    if (iPinchViewModel3 != null && iPinchViewModel3.Sf0()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str5 = ProfileManager.VERSION;
                    if (!z) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("pure_zoom", str2);
                    IPinchViewModel iPinchViewModel4 = videoPlayPinchBar2.g;
                    if (iPinchViewModel4 == null || !iPinchViewModel4.Eg1()) {
                        str5 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("pinch_zoom", str5);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_screen_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar", "com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar", "mobVideoPlayEvent", "(Ljava/lang/String;)V", "0");
                    return;
                }
            }
            if (!BugFixConfig.LIZ() || !C0QX3.LIZ((Context) aObjectS80S0200000_24.l1) || !((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            ((VideoPlayPinchBar) aObjectS80S0200000_24.l0).LIZ(false);
        }
    }

    public AObjectS80S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
