package Y;

import X.C1044620dBJ;
import X.C1045900dDN;
import X.C1049360dIx;
import X.C1050980dLZ;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1053740dQ1;
import X.C1055690dTA;
import X.C1057800dWZ;
import X.C1060130daK;
import X.C1065170diS;
import X.C1066400dkR;
import X.C1066410dkS;
import X.C1083570eC8;
import X.C1091920ePb;
import X.C10W6;
import X.C1289380jY5;
import X.C19339210eZ;
import X.C19512111Fk;
import X.C556160Lkp;
import X.C888750Yn0;
import X.HandlerC1048660dHp;
import X.InterfaceC1091930ePc;
import X.InterfaceC1092580eQf;
import X.ViewOnLongClickListenerC1078020e3B;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataFetcher;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.page.tab.CommentPageTabModule;
import com.ss.android.ugc.aweme.comment.util.VideoCommentHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.socialpanel.adapter.AdFeedbackViewHolder;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ACallableS411S0100000_24 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$21(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        return ((Function0) aCallableS411S0100000_24.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        ((BaseAnimateAnchor) aCallableS411S0100000_24.l0).LJJIII();
        return null;
    }

    public static final Object call$20(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        ((TextView) aCallableS411S0100000_24.l0).setBreakStrategy(0);
        return null;
    }

    public static final Object call$5(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        EmojiServiceProxy.get().LJJI(((CommentFetchModel) aCallableS411S0100000_24.l0).b);
        return null;
    }

    public static final Object call$0(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        InterfaceC1091930ePc awemeApi = C19512111Fk.LIZIZ.getAwemeApi();
        C1091920ePb c1091920ePb = (C1091920ePb) aCallableS411S0100000_24.l0;
        return awemeApi.LIZ(c1091920ePb.b, c1091920ePb.a);
    }

    public static final Object call$10(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        ((C1053740dQ1) aCallableS411S0100000_24.l0).getClass();
        C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "info");
        C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "publish");
        PushService.createIPushApibyMonsterPlugin(false).sendFollowPageEvent("close_comment");
        return null;
    }

    public static final Object call$12(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = (FeedCommonBottomBarPresenter) aCallableS411S0100000_24.l0;
        handlerMain.post(new Runnable() { // from class: X.0uGz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                ArrayList<String> arrayListLIZJ;
                ArrayList<String> arrayListLIZJ2;
                View viewLJJIJIL = feedCommonBottomBarPresenter.getQuery().LJJIJIL();
                FeedCommonBottomBarPresenter feedCommonBottomBarPresenter2 = feedCommonBottomBarPresenter;
                ViewGroup viewGroupLIZ = C2146908Mm.LIZ(feedCommonBottomBarPresenter2.getView());
                if (viewGroupLIZ != null) {
                    if (viewGroupLIZ.getVisibility() == 0) {
                        C1653810t1s c1653810t1sLJIJJLI = feedCommonBottomBarPresenter2.LJJIZ().LJIJJLI();
                        if (c1653810t1sLJIJJLI != null && (arrayListLIZJ2 = c1653810t1sLJIJJLI.LIZJ(QEntry.ENTRY_BOTTOM_BAR)) != null && arrayListLIZJ2.contains("FeedCommonBottomBarModule")) {
                            str = "avoid by other bar";
                        } else if (feedCommonBottomBarPresenter2.getView().getVisibility() == 0) {
                            str = "show successful";
                        } else {
                            str = "show failed";
                        }
                    } else {
                        C1653810t1s c1653810t1sLJIJJLI2 = feedCommonBottomBarPresenter2.LJJIZ().LJIJJLI();
                        if (c1653810t1sLJIJJLI2 != null && (arrayListLIZJ = c1653810t1sLJIJJLI2.LIZJ(QEntry.COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON)) != null && arrayListLIZJ.contains("FeedBottomVideoGroupModule")) {
                            str = "avoid by other btn";
                        } else {
                            str = "error";
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid = ");
                    sb.append(feedCommonBottomBarPresenter2.LJJIZ().getAweme().getAid());
                    sb.append(" selected! status = ");
                    sb.append(str);
                    C1701660uH3.LIZ(StringBuilderCache.release(sb));
                }
                IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL();
                if (iBottomBarProviderLJJLIIIJILLIZJL != null) {
                    VideoItemParams videoItemParamsLJJIZ = feedCommonBottomBarPresenter.LJJIZ();
                    feedCommonBottomBarPresenter.LJJLIIIIJ();
                    if (iBottomBarProviderLJJLIIIJILLIZJL.LJIILIIL(videoItemParamsLJJIZ)) {
                        Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                        final FeedCommonBottomBarPresenter feedCommonBottomBarPresenter3 = feedCommonBottomBarPresenter;
                        handlerLIZIZ.post(new Runnable() { // from class: X.0uH0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                feedCommonBottomBarPresenter3.LJJLIIIJJIZ();
                            }
                        });
                        return;
                    }
                }
                feedCommonBottomBarPresenter.getClass();
                if (viewLJJIJIL == null) {
                    return;
                }
                ViewGroup viewGroupLIZ2 = C2146908Mm.LIZ(viewLJJIJIL);
                if (viewLJJIJIL.getVisibility() != 0) {
                    return;
                }
                if (viewGroupLIZ2 != null && viewGroupLIZ2.getVisibility() != 0) {
                    return;
                }
                Handler handlerLIZIZ2 = QExecutor.INSTANCE.LIZIZ();
                final FeedCommonBottomBarPresenter feedCommonBottomBarPresenter4 = feedCommonBottomBarPresenter;
                handlerLIZIZ2.post(new Runnable() { // from class: X.0uH1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedCommonBottomBarPresenter4.LJJLIIIJJIZ();
                    }
                });
            }
        });
        return null;
    }

    public static final Object call$15(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        String shareUrl = ((C1083570eC8) aCallableS411S0100000_24.l0).LIZ.getShareUrl();
        if (shareUrl != null) {
            return ShareUtilImpl.LJJJLIIL().getShortUrl(shareUrl);
        }
        return null;
    }

    public static final Object call$16(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = (FeedActivityButtonResourcePresenter) aCallableS411S0100000_24.l0;
        handlerMain.post(new Runnable() { // from class: X.0djM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedActivityButtonResourcePresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter2 = feedActivityButtonResourcePresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0cux
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String authorUid;
                            Integer numValueOf;
                            String aid;
                            FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter3 = feedActivityButtonResourcePresenter2;
                            feedActivityButtonResourcePresenter3.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", feedActivityButtonResourcePresenter3.LJJIZ().getEventType());
                            Aweme awemeLJJIJLIJ = feedActivityButtonResourcePresenter3.LJJIJLIJ();
                            String str = "";
                            if (awemeLJJIJLIJ == null || (authorUid = awemeLJJIJLIJ.getAuthorUid()) == null) {
                                authorUid = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                            Aweme awemeLJJIJLIJ2 = feedActivityButtonResourcePresenter3.LJJIJLIJ();
                            if (awemeLJJIJLIJ2 != null && (aid = awemeLJJIJLIJ2.getAid()) != null) {
                                str = aid;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", str);
                            Aweme awemeLJJIJLIJ3 = feedActivityButtonResourcePresenter3.LJJIJLIJ();
                            if (awemeLJJIJLIJ3 != null) {
                                numValueOf = Integer.valueOf(awemeLJJIJLIJ3.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("follow_status", numValueOf);
                            eventMapBuilderNewBuilder.appendParam("activity_id", feedActivityButtonResourcePresenter3.r);
                            eventMapBuilderNewBuilder.appendParam("activity_name", feedActivityButtonResourcePresenter3.s);
                            eventMapBuilderNewBuilder.appendParam("is_change_color", feedActivityButtonResourcePresenter3.M);
                            eventMapBuilderNewBuilder.appendParam("button_pattern", feedActivityButtonResourcePresenter3.H.getMobName());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_redpacket_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter", "mobShowRealImpl", "()V", "0");
                        }
                    });
                }
            }
        });
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$17(Y.ACallableS411S0100000_24 r4) throws java.lang.Exception {
        /*
            java.lang.Object r4 = r4.l0
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = 0
            r3 = r4[r0]
            X.1DgQ r3 = (X.C2266311DgQ) r3
            int r1 = r4.length
            r2 = 0
            r0 = 1
            if (r1 <= r0) goto L1a
            r1 = r4[r0]
            boolean r0 = r1 instanceof com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            if (r0 == 0) goto L1a
            com.ss.android.ugc.quota.IBDNetworkTagContextProvider r1 = (com.ss.android.ugc.quota.IBDNetworkTagContextProvider) r1
        L16:
            com.ss.android.ugc.aweme.feed.api.AwemeStatsApi.LIZJ(r3, r1)
            return r2
        L1a:
            r1 = r2
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS411S0100000_24.call$17(Y.ACallableS411S0100000_24):java.lang.Object");
    }

    public static final Object call$18(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        OptionsDialogV2 optionsDialogV2 = (OptionsDialogV2) aCallableS411S0100000_24.l0;
        InterfaceC1092580eQf interfaceC1092580eQf = optionsDialogV2.mAdFeedbackManager;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (interfaceC1092580eQf == null) {
            return null;
        }
        Aweme aweme = optionsDialogV2.aweme;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        return interfaceC1092580eQf.LLLZL(awemeRawAdLIZIZ, ((OptionsDialogV2) aCallableS411S0100000_24.l0).getMActionsManager().e);
    }

    public static final Object call$19(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        String shareUrl;
        Aweme aweme = ((IMShareAction) aCallableS411S0100000_24.l0).b;
        if (aweme != null && (shareUrl = aweme.getShareUrl()) != null) {
            return ShareUtilImpl.LJJJLIIL().getShortUrl(shareUrl);
        }
        return null;
    }

    public static final Object call$7(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        CommentEmbedDataFetcher commentEmbedDataFetcher = (CommentEmbedDataFetcher) aCallableS411S0100000_24.l0;
        return commentEmbedDataFetcher.LIZIZ.continueWith(new C888750Yn0((Handler) commentEmbedDataFetcher.LJ.getValue(), 1052688));
    }

    public static final Object call$8(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        ((CommentListFragment) aCallableS411S0100000_24.l0).getClass();
        C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "info");
        C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "publish");
        PushService.createIPushApibyMonsterPlugin(false).sendFollowPageEvent("close_comment");
        return null;
    }

    public static final Object call$2(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        QmiHandler.removeMessages2(((CommentListInputBarModule) aCallableS411S0100000_24.l0).r, 124);
        HandlerC1048660dHp handlerC1048660dHp = ((CommentListInputBarModule) aCallableS411S0100000_24.l0).r;
        Message message = new Message();
        CommentListInputBarModule commentListInputBarModule = (CommentListInputBarModule) aCallableS411S0100000_24.l0;
        message.what = 124;
        Bundle bundle = new Bundle();
        commentListInputBarModule.getClass();
        bundle.putBoolean("show_icon_video_wrapper", !VideoCommentHelper.LIZ());
        message.setData(bundle);
        return Boolean.valueOf(handlerC1048660dHp.sendMessage(message));
    }

    public static final Object call$23(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        String str;
        AdFeedbackViewHolder adFeedbackViewHolder = (AdFeedbackViewHolder) aCallableS411S0100000_24.l0;
        InterfaceC1092580eQf interfaceC1092580eQf = adFeedbackViewHolder.d;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (interfaceC1092580eQf == null) {
            return null;
        }
        Aweme aweme = adFeedbackViewHolder.a;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        ActionsManager actionsManager = ((AdFeedbackViewHolder) aCallableS411S0100000_24.l0).b;
        if (actionsManager == null || (str = actionsManager.e) == null) {
            str = "";
        }
        return interfaceC1092580eQf.LLLZL(awemeRawAdLIZIZ, str);
    }

    public static final Object call$3(ACallableS411S0100000_24 aCallableS411S0100000_24) throws Exception {
        C1053070dOw.LIZIZ("CommentReplyTouchPreload ioRealRequest: start");
        Task<CommentItemList> taskLJII = CommentApi.LJII((C1045900dDN) aCallableS411S0100000_24.l0);
        taskLJII.waitForCompletion();
        if (taskLJII.getError() == null) {
            C1053070dOw.LIZIZ("CommentReplyTouchPreload#ioRealRequest: got result");
            return taskLJII.getResult();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentReplyTouchPreload#ioRealRequest: error: ");
        sb.append(taskLJII.getError().getMessage());
        C1053070dOw.LIZ(StringBuilderCache.release(sb));
        throw taskLJII.getError();
    }

    public static final Object call$9(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        CommentListFragment commentListFragment = (CommentListFragment) aCallableS411S0100000_24.l0;
        if (commentListFragment.f9014t) {
            commentListFragment.f9014t = false;
            CommentListFragmentPanel commentListFragmentPanel = commentListFragment.g;
            if (commentListFragmentPanel != null) {
                commentListFragmentPanel.LIZIZ();
            }
        }
        try {
            CommentListFragmentPanel commentListFragmentPanel2 = ((CommentListFragment) aCallableS411S0100000_24.l0).g;
            if (commentListFragmentPanel2 != null) {
                commentListFragmentPanel2.LIZ();
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.CommentListFragment$onVisibleToUser$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJ("onVisibleToUser: e=" + e);
            return null;
        }
    }

    public static final Object call$13(ACallableS411S0100000_24 aCallableS411S0100000_24) throws JSONException {
        ((DPPFollowTitleBarPresenter) aCallableS411S0100000_24.l0).getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", "recommend_page");
            jSONObject.put("previous_page", "recommend_page");
            String strLJIIIIZZ = SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJIIIIZZ(C2Scene.FEED_RECOMMEND_PAGE.getValue());
            if (strLJIIIIZZ != null) {
                jSONObject.put("group_id", strLJIIIIZZ);
            }
            jSONObject.put("btm", "a1128.b820238.c0.d0");
            jSONObject.put("search_entrance_style", "icon");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.DPPFollowTitleBarPresenter", "mpulsea", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("pull_search", jSONObject, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", jSONObject, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter", "mobPullSearch", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS411S0100000_24 aCallableS411S0100000_24) throws Exception {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode() && !C10W6.LJIIIZ()) {
            C1053000dOp.LJI("CommentPreloadHelper realTask start");
            CommentService.LIZ.getClass();
            Task<CommentItemList> taskLJJJLZIJ = CommentServiceImpl.LLLL().LJJJLZIJ((C1049360dIx) aCallableS411S0100000_24.l0, null);
            if (taskLJJJLZIJ != null) {
                String aid = ((C1049360dIx) aCallableS411S0100000_24.l0).LIZ.getAid();
                String str = ((C1049360dIx) aCallableS411S0100000_24.l0).LIZIZ;
                synchronized (C1066410dkS.class) {
                    C1066400dkR c1066400dkR = C1066410dkS.LIZ;
                    if (c1066400dkR != null && TextUtils.equals(c1066400dkR.LIZ, aid) && TextUtils.equals(c1066400dkR.LIZIZ, str)) {
                        c1066400dkR.LIZJ = true;
                    }
                }
                taskLJJJLZIJ.waitForCompletion();
                if (taskLJJJLZIJ.getError() == null) {
                    return taskLJJJLZIJ.getResult();
                }
                throw taskLJJJLZIJ.getError();
            }
        }
        return null;
    }

    public static final Object call$22(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        String uid;
        String secUid;
        User user;
        User user2;
        int i = 0;
        try {
            IUserService iUserService = C556160Lkp.LIZ;
            Comment comment = ((ViewOnLongClickListenerC1078020e3B) aCallableS411S0100000_24.l0).k;
            if (comment != null && (user2 = comment.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            String strValueOf = String.valueOf(uid);
            Comment comment2 = ((ViewOnLongClickListenerC1078020e3B) aCallableS411S0100000_24.l0).k;
            if (comment2 == null || (user = comment2.getUser()) == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            int i2 = 1;
            if (((ViewOnLongClickListenerC1078020e3B) aCallableS411S0100000_24.l0).B == 1) {
                i2 = 0;
            }
            return C1050980dLZ.LIZ(iUserService.LJIILIIL(new C19339210eZ(strValueOf, secUid, i2, i, "message")));
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.me.CommentMergeNegativeHolder$createDoubleCheckDialog$1$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    public static final Object call$4(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        String str;
        User userLIZIZ;
        C1055690dTA c1055690dTA = ((C1060130daK) aCallableS411S0100000_24.l0).g;
        if (c1055690dTA != null) {
            String str2 = c1055690dTA.q;
            CommentRoot<?> commentRoot = c1055690dTA.d;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            String uid = null;
            if (commentRoot != null) {
                str = commentRoot.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            if (commentRoot != null) {
                commentRoot.LIZIZ();
            }
            eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fullpage_text_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobFullPageEditBtnShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS411S0100000_24 aCallableS411S0100000_24) {
        int i;
        CommentPageTabModule commentPageTabModule = (CommentPageTabModule) aCallableS411S0100000_24.l0;
        ArrayList<Integer> tabTypes = commentPageTabModule.u;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentPageTabModule.e.LIZ);
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = tabTypes.iterator();
        while (it.hasNext()) {
            sb.append(C1065170diS.LIZ(it.next().intValue(), awemeLIZIZ));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = StringsKt__StringsKt.removeRange(sb, sb.length() - 1, sb.length()).toString();
        String enterFrom = ((CommentPageTabModule) aCallableS411S0100000_24.l0).e.LIZIZ.getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        String groupId = ((CommentPageTabModule) aCallableS411S0100000_24.l0).e.LIZIZ.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        String authorUid = ((CommentPageTabModule) aCallableS411S0100000_24.l0).e.LIZIZ.getAuthorUid();
        if (authorUid != null) {
            str = authorUid;
        }
        CommentRoot<?> commentRoot = ((CommentPageTabModule) aCallableS411S0100000_24.l0).e.LIZ;
        if (commentRoot != null && commentRoot.LJ()) {
            i = 1;
        } else {
            i = 0;
        }
        C1057800dWZ c1057800dWZ = new C1057800dWZ(enterFrom, groupId, str, i, string);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1057800dWZ.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", c1057800dWZ.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("author_id", c1057800dWZ.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_author", c1057800dWZ.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("tab_name", c1057800dWZ.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_2tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentTabStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentTabStatistics", "mobCommentTabShow", "(Lcom/ss/android/ugc/aweme/comment/ui/page/tab/CommentTabMobShowParams;)V", "0");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$24(Y.ACallableS411S0100000_24 r16) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS411S0100000_24.call$24(Y.ACallableS411S0100000_24):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[Catch: ExecutionException -> 0x013a, PHI: r18
      0x0059: PHI (r18v2 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String) binds: [B:18:0x0050, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ExecutionException -> 0x013a, blocks: (B:5:0x0020, B:7:0x002c, B:8:0x0030, B:10:0x0035, B:15:0x0040, B:22:0x0059, B:23:0x0062, B:25:0x0068, B:30:0x0077, B:31:0x0083, B:33:0x0095, B:34:0x0099, B:36:0x00cf, B:37:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00fa, B:45:0x0100, B:46:0x0117, B:48:0x011b, B:49:0x011d, B:52:0x012d, B:55:0x0136), top: B:62:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS411S0100000_24 r32) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS411S0100000_24.call$6(Y.ACallableS411S0100000_24):java.lang.Object");
    }

    public ACallableS411S0100000_24(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS411S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS411S0100000_24(Object[] objArr, int i) {
        this.$t = i;
        if (6 - i != 0) {
            this.l0 = objArr;
        } else {
            this.l0 = objArr;
        }
    }

    public ACallableS411S0100000_24(CommentListFragment commentListFragment, String str, int i) {
        this.$t = i;
        this.l0 = commentListFragment;
    }
}
