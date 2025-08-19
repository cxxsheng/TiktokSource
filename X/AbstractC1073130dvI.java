package X;

import X.AbstractC1023460cdB;
import Y.ACListenerS104S0300000_21;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentShowAB;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.feed.controller.CommerceController;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.flowfeed.utils.FlowFeedInteractUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.e0;
import com.ss.android.ugc.aweme.flowfeed.utils.k;
import com.ss.android.ugc.aweme.flowfeed.view.c;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.SearchResultDisableVideoPreload;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1073130dvI<M extends AbstractC1023460cdB, V extends c> extends C2244551CmQ<M, V> implements InterfaceC868600Xvb, InterfaceC2238708j8<C21629419e5>, InterfaceC1068720doB, InterfaceC1050370dKa, InterfaceC1049990dJy, InterfaceC1969707gq, InterfaceC1073240dvT, C0Z3I, InterfaceC1052840dOZ {
    public C1093670eSQ a;
    public CommerceController b;
    public ItemDeletePresenter c;
    public InterfaceC887950Yli d;
    public InterfaceC1052130dNQ e;
    public ICommentInputManager f;
    public Aweme g;
    public boolean h;
    public boolean i;
    public Exception j;
    public String k;
    public C21629419e5 l;

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void FD() {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void J61(Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJL(Aweme aweme, Comment comment, String str, Map map, View view) {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void RN0() {
    }

    @Override // X.InterfaceC1049990dJy
    public final void Sl0(Map<String, Boolean> map, String str, CommentDeleteData commentDeleteData, Boolean bool) {
    }

    public abstract String getEventType();

    public abstract Fragment getFragment();

    @Override // X.InterfaceC1052840dOZ
    public final void h() {
    }

    @Override // X.InterfaceC1049990dJy
    public final void p90(Exception exc) {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void seek(float f) {
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB LJJIJIIJIL() {
        return getModel();
    }

    @Override // X.C2244551CmQ, X.InterfaceC868510XvS
    public /* bridge */ /* synthetic */ AbstractC1023460cdB getModel() {
        return (AbstractC1023460cdB) super.getModel();
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLIL() {
        K k = this.mView;
        if (k != 0 && ((c) k).LJI()) {
            return true;
        }
        return false;
    }

    @Override // X.C2244551CmQ
    public final void unBindModel() {
        super.unBindModel();
        T t2 = this.mModel;
        if (t2 instanceof C0Z3G) {
            ((C0Z3G) t2).LJIILL(null);
        }
    }

    public final Activity LJJJJLL() {
        if (getFragment() != null) {
            return getFragment().getActivity();
        }
        return null;
    }

    public final void LJJJJZI() {
        if (this.f == null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Fragment fragment = getFragment();
            hashCode();
            CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dvM
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return this.LIZ;
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return this.LIZ.g;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return this.LIZ.getEventType();
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    int i;
                    if (this.LIZ.h) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    return Integer.valueOf(i);
                }
            }, null, null);
            this.f = commentInputManagerLLJLLIL;
            commentInputManagerLLJLLIL.LJIILJJIL();
            commentInputManagerLLJLLIL.build();
            commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dvJ
                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    this.LIZ.getClass();
                    return null;
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam publishMobParam) {
                    String str;
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    abstractC1073130dvI.getClass();
                    C1073210dvQ c1073210dvQ = (C1073210dvQ) abstractC1073130dvI;
                    FollowStatisticsServiceImpl.LJJI().LJIIL(abstractC1073130dvI.g, c1073210dvQ.f2906m.s, "");
                    publishMobParam.LJ = abstractC1073130dvI.g;
                    publishMobParam.LJI = null;
                    publishMobParam.LJIIJJI = c1073210dvQ.f2906m.s;
                    if (publishMobParam.LJIIIZ != 3) {
                        str = "click_comment_box";
                    } else {
                        str = "repost_comment";
                    }
                    publishMobParam.LJJLIIIJ = str;
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    ICommentInputManager iCommentInputManager = abstractC1073130dvI.f;
                    if (iCommentInputManager != null) {
                        iCommentInputManager.LJ();
                        abstractC1073130dvI.f.K7(null);
                    }
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJIIZ(((c) abstractC1073130dvI.mView).getContext(), commentResponse);
                    c cVar = (c) abstractC1073130dvI.mView;
                    String aid = abstractC1073130dvI.g.getAid();
                    cVar.d.LLLZLL(commentResponse.comment, aid);
                    abstractC1073130dvI.i = true;
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    int i2;
                    String str;
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    abstractC1073130dvI.getClass();
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    Context context = ((c) abstractC1073130dvI.mView).getContext();
                    if (i == 3) {
                        i2 = R.string.__res_0x7f113306;
                    } else {
                        i2 = R.string.__res_0x7f111649;
                    }
                    boolean z = false;
                    commentServiceLLLL2.LJIIZILJ(context, exc, i2, false);
                    if (comment == null || TextUtils.isEmpty(comment.getText())) {
                        z = true;
                    }
                    if (i == 3) {
                        InterfaceC1067380dm1 interfaceC1067380dm1LJFF = C1093580eSH.LIZIZ.LJFF();
                        String str2 = ((C1073210dvQ) abstractC1073130dvI).f2906m.s;
                        Aweme aweme = abstractC1073130dvI.g;
                        if (abstractC1073130dvI.h) {
                            str = "click_repost_button";
                        } else {
                            str = "click_comment";
                        }
                        interfaceC1067380dm1LJFF.LJIIIZ(str2, aweme, "list", str, false, z);
                    }
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dvK
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZJ(String str) {
                    String aid;
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    Aweme aweme = abstractC1073130dvI.g;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    String str2 = ((C1073210dvQ) abstractC1073130dvI).f2906m.s;
                    String authorUid = "";
                    if (aweme == null) {
                        aid = "";
                    } else {
                        aid = aweme.getAid();
                        authorUid = aweme.getAuthorUid();
                    }
                    commentServiceLLLL2.LJJJLIIL(str, str2, aid, authorUid);
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    if (bool.booleanValue()) {
                        abstractC1073130dvI.h = false;
                        ((c) abstractC1073130dvI.mView).LJIIIZ(null, false);
                    } else {
                        abstractC1073130dvI.getClass();
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZIZ(int i, String str) {
                    String aid;
                    AbstractC1073130dvI abstractC1073130dvI = this.LIZ;
                    Aweme aweme = abstractC1073130dvI.g;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    String str2 = ((C1073210dvQ) abstractC1073130dvI).f2906m.s;
                    String authorUid = "";
                    if (aweme == null) {
                        aid = "";
                    } else {
                        aid = aweme.getAid();
                        authorUid = aweme.getAuthorUid();
                    }
                    commentServiceLLLL2.LJJIZ(i, str, str2, aid, authorUid);
                }
            });
        }
        this.f.LJII(null, null, null);
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        K k;
        if (this.mModel != 0 && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 4) {
                    if (listQueryType == 6) {
                        ((c) this.mView).LJIIJJI(2);
                        return;
                    }
                    return;
                }
                ((c) this.mView).LJIIJ(2);
                return;
            }
            ((c) this.mView).LJIIJJI(2);
        }
    }

    @Override // X.InterfaceC1073240dvT
    public final void Nx(Exception exc) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
    }

    @Override // X.C2244551CmQ
    /* renamed from: NP0, reason: merged with bridge method [inline-methods] */
    public final void bindModel(M m2) {
        super.bindModel(m2);
        T t2 = this.mModel;
        if (t2 instanceof C0Z3G) {
            ((C0Z3G) t2).LJIILL(this);
        }
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean B(C1053950dQM c1053950dQM) {
        K k = this.mView;
        if (k != 0 && ((c) k).LJI()) {
            T t2 = ((c) this.mView).d;
            if (t2 != 0) {
                t2.LLZ();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = ((c) k).d) != 0) {
            a0 a0Var = t2.B;
            if (a0Var != null) {
                a0Var.LJIJ();
            }
            t2.R = false;
            return true;
        }
        return true;
    }

    @Override // X.C0Z3I
    public final void LLILZIL(String str) {
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid()) {
            ((c) this.mView).LIZJ(str);
        }
    }

    @Subscribe
    public void onDeleteItemEvent(C1073200dvP c1073200dvP) {
        K k = this.mView;
        if (k == 0 || !((c) k).isViewValid() || ((c) this.mView).d == 0) {
        } else {
            throw null;
        }
    }

    @Subscribe
    public void onUnFollowUserEvent(C0Z1V c0z1v) {
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid()) {
        }
    }

    @Override // X.InterfaceC1050370dKa
    public final void yz(CommentDiggResponse commentDiggResponse) {
        ((c) this.mView).LIZLLL(-1, this.g.getAid(), null, commentDiggResponse.getCid());
        LJJJJZ(commentDiggResponse.getCid(), true);
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void LJJ(V v) {
        super.LJJ(v);
        C1093670eSQ c1093670eSQ = this.a;
        if (c1093670eSQ != null) {
            c1093670eSQ.LJFF();
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJIZL(getFragment(), new AObjectS159S0100000_21(this, 380));
    }

    public final JSONObject LJJJJLI(Aweme aweme) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", C1IUN.LIZJ.getSearchId("general_search"));
            jSONObject.put("search_result_id", aweme.getAid());
            jSONObject.put("search_method", "video_anchor");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.pre.flo15", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Subscribe
    public void onPrivateModelEvent(C1672530tW4 c1672530tW4) {
        K k;
        if (c1672530tW4.LIZIZ != null && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            T t2 = ((c) this.mView).d;
            t2.getClass();
            Object objLLLZL = t2.LLLZL(c1672530tW4.LIZIZ);
            if (objLLLZL != null && (objLLLZL instanceof InterfaceC887930Ylg)) {
                InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objLLLZL;
                interfaceC887930Ylg.p1(c1672530tW4.LIZIZ.getStatus(), c1672530tW4.LIZ.LJJLIIIJLJLI(), c1672530tW4.LJ, c1672530tW4.LJFF);
                interfaceC887930Ylg.LLLLIILLL();
            }
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIFFI(Aweme aweme) {
        String aid;
        if (!AccountProxyService.userService().isLogin()) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String eventType = getEventType();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(currentActivity, eventType, "click_repost_button", c0vss.LIZ);
            return;
        }
        this.g = aweme;
        this.h = true;
        LJJJJZI();
        ((c) this.mView).LJIIIZ(aweme, true);
        C1093580eSH.LIZIZ.LJFF().LJIIJJI(this.g, ((C1073210dvQ) this).f2906m.s);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIZI(Aweme aweme) {
        String aid;
        if (!AccountProxyService.userService().isLogin()) {
            String string = LJJJJLL().getString(R.string.__res_0x7f111618);
            Activity activityLJJJJLL = LJJJJLL();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(activityLJJJJLL, "homepage_hot", "click_comment_emotion", c0vss.LIZ);
            return;
        }
        this.g = aweme;
        LJJJJZI();
        ((c) this.mView).LJIIIZ(aweme, true);
    }

    @Override // X.InterfaceC1073240dvT
    @Subscribe
    public void onEvent(C1073220dvR c1073220dvR) {
        String str;
        if (c1073220dvR == null) {
            return;
        }
        int i = c1073220dvR.LIZIZ;
        if (i == 1) {
            if (hashCode() == 0 && getFragment().isVisible() && getFragment().isResumed()) {
                InterfaceC1067380dm1 interfaceC1067380dm1LJFF = C1093580eSH.LIZIZ.LJFF();
                String str2 = ((C1073210dvQ) this).f2906m.s;
                if (this.h) {
                    str = "click_repost_button";
                } else {
                    str = "click_comment";
                }
                interfaceC1067380dm1LJFF.LJIIIZ(str2, null, "list", str, true, false);
            }
            ICommentInputManager iCommentInputManager = this.f;
            if (iCommentInputManager != null) {
                iCommentInputManager.K7(null);
            }
            ((c) this.mView).LJ(c1073220dvR.LIZ);
        } else if (i == 2) {
            ((c) this.mView).LIZJ(c1073220dvR.LIZ);
        }
        this.i = true;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        K k;
        super.onFailed(exc);
        if (this.mModel != 0 && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            InterfaceC1017880cUB interfaceC1017880cUB = ((c) this.mView).a;
            if (interfaceC1017880cUB != null) {
                interfaceC1017880cUB.setRefreshing(false);
            }
            this.j = exc;
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType == 4) {
                    ((c) this.mView).LJIIJ(1);
                }
            } else {
                ((c) this.mView).LJIIJJI(1);
            }
            this.j = null;
        }
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid()) {
            int i = c21629419e5.LIZ;
            if (i != 13) {
                if (i == 21) {
                    Object obj = c21629419e5.LIZIZ;
                    if (obj instanceof Aweme) {
                        Aweme aweme = (Aweme) obj;
                        if (c21629419e5.LJIIJ) {
                            ((c) this.mView).LJIIIIZZ(c21629419e5.LIZLLL, aweme);
                        }
                        ((c) this.mView).LJIIL(c21629419e5.LJFF, aweme, c21629419e5.LIZLLL, !c21629419e5.LJIIIZ);
                        return;
                    }
                    return;
                }
                return;
            }
            ((c) this.mView).LIZ((String) c21629419e5.LIZIZ);
        }
    }

    @Subscribe
    public void onCommentEvent(C1051100dLl c1051100dLl) {
        Object[] objArr;
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid() && (objArr = (Object[]) c1051100dLl.LIZIZ) != null && objArr.length >= 2) {
            try {
                int i = c1051100dLl.LIZ;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 12) {
                                c cVar = (c) this.mView;
                                String str = (String) objArr[0];
                                String str2 = (String) objArr[1];
                                T t2 = cVar.d;
                                int iLLLZI = t2.LLLZI(str);
                                if (iLLLZI >= 0) {
                                    int iLIZJ = k.LIZJ(t2.LLLZIL(iLLLZI), str2);
                                    Object objFindViewHolderForAdapterPosition = t2.I.findViewHolderForAdapterPosition(iLLLZI);
                                    if (iLIZJ >= 0 && (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg)) {
                                        InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objFindViewHolderForAdapterPosition;
                                        interfaceC887930Ylg.Q(iLIZJ);
                                        interfaceC887930Ylg.N0();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ((c) this.mView).LIZIZ((String) objArr[0], (String) objArr[1]);
                        return;
                    }
                    c cVar2 = (c) this.mView;
                    String str3 = (String) objArr[0];
                    Comment comment = (Comment) objArr[1];
                    T t3 = cVar2.d;
                    int iLLLZI2 = t3.LLLZI(str3);
                    if (iLLLZI2 >= 0) {
                        k.LIZ(t3.LLLZIL(iLLLZI2), comment);
                        Object objFindViewHolderForAdapterPosition2 = t3.I.findViewHolderForAdapterPosition(iLLLZI2);
                        if (objFindViewHolderForAdapterPosition2 instanceof InterfaceC887930Ylg) {
                            ((InterfaceC887930Ylg) objFindViewHolderForAdapterPosition2).T1();
                            return;
                        }
                        return;
                    }
                    return;
                }
                CommentEventDiggParam commentEventDiggParam = (CommentEventDiggParam) objArr[1];
                if (commentEventDiggParam != null) {
                    ((c) this.mView).LIZLLL(commentEventDiggParam.getDiggCount(), (String) objArr[0], Boolean.valueOf(commentEventDiggParam.isUserDigged()), commentEventDiggParam.getCid());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.pre.flo15", "ocom1e", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        K k;
        Aweme awemeLIZJ;
        if (this.mModel != 0 && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            int i = c21629419e5.LIZ;
            if (i != 1) {
                C0LNP c0lnpLIZLLL = null;
                if (i != 2) {
                    if (i == 28) {
                        ((c) this.mView).LJIIIZ(null, false);
                        return;
                    }
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNegativeToast(((c) this.mView).getContext(), R.string.network_unavailable).show();
                    return;
                }
                Object obj = c21629419e5.LIZIZ;
                if (obj instanceof DeleteItemParam) {
                    DeleteItemParam deleteItemParam = (DeleteItemParam) obj;
                    awemeLIZJ = deleteItemParam.LIZJ();
                    c0lnpLIZLLL = deleteItemParam.LIZLLL();
                    if (TextUtils.isEmpty(awemeLIZJ.getAid())) {
                        return;
                    }
                } else if (!(obj instanceof Aweme) || (awemeLIZJ = (Aweme) obj) == null || TextUtils.isEmpty(awemeLIZJ.getAid())) {
                    return;
                }
                if (awemeLIZJ.getAwemeType() == 13) {
                    if (this.d == null) {
                        this.d = C1093580eSH.LIZIZ.LJI(this);
                    }
                    this.d.deleteForward(awemeLIZJ.getAid());
                    return;
                }
                if (this.c == null) {
                    ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
                    this.c = itemDeletePresenter;
                    itemDeletePresenter.bindModel(new C1068580dnx());
                    this.c.LJJ(this);
                }
                this.l = c21629419e5;
                this.c.sendRequest(awemeLIZJ.getAid(), c0lnpLIZLLL);
                return;
            }
            if (!NetworkStateManager.getInstance().LIZ()) {
                if (((c) this.mView).getContext() != null) {
                    DmtToast.makeNegativeToast(((c) this.mView).getContext(), R.string.network_unavailable).show();
                }
            } else {
                Aweme aweme = (Aweme) c21629419e5.LIZIZ;
                if (aweme == null || aweme.getAuthor() == null || this.a == null) {
                    return;
                }
                C0Z1W.LIZ().showReportDialog(aweme, LJJJJLL(), this.a.c);
            }
        }
    }

    @Subscribe
    public void onPreloadEvent(C0Y16 c0y16) {
        K k;
        if (!FlowFeedPlayOptPreloadExperiment.LIZ() && !SearchResultDisableVideoPreload.getDisable() && c0y16.LIZ != null && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            T t2 = ((c) this.mView).d;
            int i = 0;
            if (t2 != 0 && t2.getBasicItemCount() != 0) {
                Aweme forwardItem = c0y16.LIZ;
                if (forwardItem.getAwemeType() == 13) {
                    forwardItem = forwardItem.getForwardItem();
                }
                T t3 = ((c) this.mView).d;
                if (t3 == 0 || CollectionUtils.isEmpty(t3.mItems) || forwardItem == null) {
                    return;
                }
                while (i < t3.mItems.size()) {
                    BaseFlowFeed baseFlowFeed = (BaseFlowFeed) t3.mItems.get(i);
                    if (baseFlowFeed.getAweme() != null && C0YVO.LLLZIIL(baseFlowFeed.getAweme()) == 16 && TextUtils.equals(baseFlowFeed.getAweme().getAid(), forwardItem.getAid())) {
                        if (i == -1) {
                            return;
                        }
                        while (true) {
                            i++;
                            if (i >= t3.mItems.size()) {
                                return;
                            }
                            BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) t3.mItems.get(i);
                            if (baseFlowFeed2.getAweme() != null && C0YVO.LLLZIIL(baseFlowFeed2.getAweme()) == 16) {
                                Aweme aweme = baseFlowFeed2.getAweme();
                                if (aweme == null) {
                                    return;
                                }
                                C13J7.LIZ().cancelAll();
                                Video video = aweme.getVideo();
                                if (video == null || video.getProperPlayAddr() == null) {
                                    return;
                                }
                                video.setRationAndSourceId(aweme.getAid());
                                C13S7.LJIIJJI(aweme);
                                return;
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1050370dKa
    public final void p6(Exception exc, String str) {
        LJJJJZ(str, false);
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
        TwiceVerifyManager.LIZIZ().LIZ(LJJJJLL(), exc, new SingleObserver<String>() { // from class: X.0dvL
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str) {
                AbstractC1073130dvI abstractC1073130dvI = this.a;
                C21629419e5 c21629419e5 = abstractC1073130dvI.l;
                if (c21629419e5 != null) {
                    abstractC1073130dvI.onInternalEvent(c21629419e5);
                }
                this.a.l = null;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                if (this.a.LJJJJLL() != null) {
                    DmtToast.makeNeutralToast(this.a.LJJJJLL(), R.string.__res_0x7f11232c).show();
                }
            }
        });
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
        if (c0lnp != null) {
            c0lnp.LIZ(LJJJJLL());
        }
        EventBusWrapper.post(new C21629419e5(2, str));
        ((c) this.mView).LIZJ(str);
    }

    @Override // X.InterfaceC1049990dJy
    public final void GI(String str, CommentGuideInfo commentGuideInfo) {
        this.i = true;
        ((c) this.mView).LIZIZ(this.g.getAid(), str);
        if (this.g != null) {
            HashMap map = new HashMap();
            map.put("cid", str);
            EventBusWrapper.post(new C889680YoV(this.g.getAid(), "comment_delete", ((C1073210dvQ) this).f2906m.s, new JSONObject(map)));
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZIZ(Aweme aweme, List<String> list) {
        if (aweme != null && !CollectionUtils.isEmpty(list)) {
            AlertDialogHelper alertDialogHelper = new AlertDialogHelper(LJJJJLL());
            alertDialogHelper.setItems((CharSequence[]) list.toArray(new String[list.size()]), new ACListenerS104S0300000_21(this, aweme, list, 1));
            alertDialogHelper.show();
            C843103Ba.LIZ(aweme, ((C1073210dvQ) this).f2906m.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJJJI(String str, String str2) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((c) this.mView).getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", ((C1073210dvQ) this).f2906m.s);
        smartRouteBuildRoute.withParam("uid", str);
        smartRouteBuildRoute.withParam("sec_userid", str2);
        smartRouteBuildRoute.open();
    }

    public final void LJJJJZ(String str, boolean z) {
        String str2;
        if (this.g != null) {
            int i = 1;
            boolean zEquals = TextUtils.equals(String.valueOf(1), this.k);
            if (zEquals) {
                str2 = "comment_digg";
            } else {
                str2 = "comment_digg_cancel";
            }
            if (zEquals != z) {
                i = 0;
            }
            HashMap map = new HashMap();
            map.put("cid", str);
            map.put("is_digged", Integer.valueOf(i));
            EventBusWrapper.post(new C889680YoV(this.g.getAid(), str2, ((C1073210dvQ) this).f2906m.s, new JSONObject(map)));
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIJ(Aweme aweme, View view) throws JSONException {
        if (aweme != null && aweme.getPromotion() != null && aweme.getAuthor() != null) {
            ((c) this.mView).LJIIIZ(aweme, true);
            if (this.b != null) {
                new C21629419e5(24, aweme);
                C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
                String str = c1073210dvQ.f2906m.s;
                JSONObject jSONObject = new JSONObject();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (TextUtils.equals(str, "general_search")) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObjectLJJJJLI = LJJJJLI(aweme);
                        jSONObject2.put("carrier_source", "general_search");
                        jSONObject2.put("source_method", "video_cart_tag");
                        jSONObject2.put("product_activity_type", "nonactivity");
                        jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        jSONObject2.put("search_method", "video_anchor");
                        jSONObject2.put("search_id", C1IUN.LIZJ.getSearchId("general_search"));
                        str = "search_ecommerce";
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        jSONObject.put("search_params", jSONObjectLJJJJLI);
                        e0.LIZ(view, jSONObjectLJJJJLI);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.pre.flo15", "osho9iccl", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C1027220cjF.LIZIZ().onFeedAnchorClick(LJJJJLL(), aweme, aweme.getPromotion(), true, str, "click_shopping_cart", "video_cart_tag", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "feed_tag", jSONObject, null, null, null, null, -1, "", null, Boolean.FALSE, null, null);
                FollowStatisticsServiceImpl.LJJI().LJIJ(aweme, c1073210dvQ.f2906m.s);
            }
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIIL(Aweme aweme, View view, View view2) {
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid() && this.a != null && aweme != null) {
            C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
            String str = c1073210dvQ.f2906m.s;
            ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
            clickMoreButtonEvent.LJJJJZ = aweme.getAuthorUid();
            clickMoreButtonEvent.LIZJ = c1073210dvQ.f2906m.s;
            clickMoreButtonEvent.LJJLIIIJILLIZJL = str;
            clickMoreButtonEvent.LJJJJIZL(aweme);
            clickMoreButtonEvent.LJJJJZI = "list";
            clickMoreButtonEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "click_more_button", str));
            clickMoreButtonEvent.post();
            C1093680eSR c1093680eSR = new C1068920doV().LIZ;
            c1093680eSR.LJIIIIZZ = "time_line";
            this.a.LJIIJ(LJJJJLL(), aweme, c1093680eSR);
            ((c) this.mView).LJIIIZ(aweme, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    @Override // X.InterfaceC868600Xvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r11, android.view.View r12, android.view.View r13) {
        /*
            r10 = this;
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r11 == 0) goto L8e
            int r1 = r11.getAwemeType()
            r0 = 13
            if (r1 != r0) goto L91
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r11.getForwardItem()
            if (r5 == 0) goto L8e
        L1d:
            com.ss.android.ugc.aweme.music.model.Music r0 = r5.getMusic()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Class<com.ss.android.ugc.aweme.music.service.IMusicService> r0 = com.ss.android.ugc.aweme.music.service.IMusicService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r4 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.music.service.IMusicService r4 = (com.ss.android.ugc.aweme.music.service.IMusicService) r4
            r3 = 1
            if (r4 == 0) goto L8f
            com.ss.android.ugc.aweme.music.model.Music r0 = r5.getMusic()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.model.MusicModel r1 = r0.convertToMusicModel()
            android.content.Context r0 = r12.getContext()
            boolean r0 = r4.LIZ(r1, r0, r3)
            if (r0 != 0) goto L8f
            r0 = 1
        L51:
            java.lang.String r1 = ""
            if (r0 == 0) goto L93
            java.lang.String r3 = "enter_music_detail_failed"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.music.model.Music r0 = r5.getMusic()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getMid()
            java.lang.String r0 = "music_id"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video_at"
            r2.appendParam(r1, r0)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.flowfeed.utils.FlowFeedInteractUtils"
            java.lang.String r6 = "com.ss.android.ugc.aweme.flowfeed.utils.FlowFeedInteractUtils"
            java.lang.String r7 = "onMusicClick"
            java.lang.String r8 = "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)Z"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
        L8e:
            return
        L8f:
            r0 = 0
            goto L51
        L91:
            r5 = r11
            goto L1d
        L93:
            android.content.Context r4 = r12.getContext()
            X.0dxp r0 = com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityData.Companion
            X.0kpd r3 = X.C1332440kfX.LIZ(r0)
            if (r2 != 0) goto Le0
            r0 = r1
        La0:
            r3.LJIILJJIL(r0)
            java.lang.String r0 = r5.getAid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb1
            java.lang.String r1 = r5.getAid()
        Lb1:
            r3.LIZ(r1)
            java.lang.String r1 = "aweme://music/detail/"
            com.ss.android.ugc.aweme.music.model.Music r0 = r5.getMusic()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getMid()
            java.lang.String r0 = O.O.C(r1, r0)
            com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r4, r0)
            android.os.Bundle r0 = r3.LIZ
            r1.withParam(r0)
            r1.open()
            com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService r1 = com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl.LJJI()
            r0 = r10
            X.0dvQ r0 = (X.C1073210dvQ) r0
            X.0dw0 r0 = r0.f2906m
            java.lang.String r0 = r0.s
            r1.LJ(r11, r0, r2)
            return
        Le0:
            r0 = r2
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1073130dvI.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View, android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJZLJL(Aweme aweme, Comment comment, int i) {
        boolean z;
        if (!NetworkUtils.isNetworkAvailable(((c) this.mView).getContext())) {
            DmtToast.makeNegativeToast(((c) this.mView).getContext(), R.string.network_unavailable).show();
            return;
        }
        if (aweme != null && comment != null) {
            this.g = aweme;
            if (comment.getUserDigged() == 0) {
                z = true;
                this.k = String.valueOf(1);
            } else {
                z = false;
                this.k = String.valueOf(2);
            }
            if (comment.getUser() != null) {
                comment.getUser().getUid();
            }
            if (this.e == null) {
                CommentService.LIZ.getClass();
                CommentDiggPresenter commentDiggPresenterLLLILZLLLI = CommentServiceImpl.LLLL().LLLILZLLLI();
                this.e = commentDiggPresenterLLLILZLLLI;
                commentDiggPresenterLLLILZLLLI.LJJ(this);
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.e;
            C1041440d6B c1041440d6B = new C1041440d6B();
            c1041440d6B.LIZIZ = comment.getCid();
            c1041440d6B.LIZLLL = comment.getAwemeId();
            c1041440d6B.LJFF = this.k;
            c1041440d6B.LIZ = getEventType();
            c1041440d6B.LJII = aweme.isAwemeFromXiGua() ? 1 : 0;
            c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(comment);
            c1041440d6B.LJIIIZ = "";
            interfaceC1052130dNQ.LJIJ(new C1050350dKY(c1041440d6B));
            if (LJJJJLL() instanceof FragmentActivity) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJZL((FragmentActivity) LJJJJLL(), comment, z);
            }
            if (TextUtils.equals(String.valueOf(1), this.k)) {
                FollowStatisticsServiceImpl.LJJI().LIZLLL(this.g, comment, ((C1073210dvQ) this).f2906m.s, i);
            } else {
                CommentServiceImpl.LLLL().LLILZ(((C1073210dvQ) this).f2906m.s, aweme, comment, null, null);
            }
        }
    }

    @Override // X.InterfaceC868600Xvb
    public final void LJJIZ(Aweme aweme, View widget, View view) {
        Aweme forwardItem;
        String string = UUID.randomUUID().toString();
        FlowFeedInteractUtils.LIZ.getClass();
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (aweme != null) {
            if (aweme.getAwemeType() == 13) {
                forwardItem = aweme.getForwardItem();
            } else {
                forwardItem = aweme;
            }
            Context context = widget.getContext();
            if (context != null && forwardItem != null && forwardItem.getMusic() != null) {
                Music music = forwardItem.getMusic();
                Intrinsics.checkNotNull(music);
                if (music.isOriginMusic()) {
                    SmartRouter.buildRoute(context, "aweme://music/category/").open();
                    C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
                    FollowStatisticsServiceImpl.LJJI().LJ(aweme, c1073210dvQ.f2906m.s, string);
                    String enterFrom = c1073210dvQ.f2906m.s;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_category_list");
                    eventMapBuilderNewBuilder.appendParam("category_name", C817760Vvn.LJFF(R.string.__res_0x7f1165b7));
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("category_id", "860");
                    eventMapBuilderNewBuilder.appendParam("category_type", "original");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_song_category", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.statistics.FlowFeedStatistics", "com.ss.android.ugc.aweme.flowfeed.statistics.FlowFeedStatistics", "mobSongCategory", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
            }
        }
    }

    @Override // X.InterfaceC868510XvS
    public void LJI(View view, View view2, Aweme aweme, User user) {
        FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
        Activity activityLJJJJLL = LJJJJLL();
        C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
        String str = c1073210dvQ.f2906m.s;
        flowFeedInteractUtils.getClass();
        if (FlowFeedInteractUtils.LIZIZ(aweme, user, (FragmentActivity) activityLJJJJLL, str) && !C877450YNo.LJIIIZ(user)) {
            FollowStatisticsServiceImpl.LJJI().LJII(aweme, c1073210dvQ.f2906m.s);
            FollowStatisticsServiceImpl.LJJI().LJFF(aweme, user, "head", c1073210dvQ.f2906m.s);
        }
    }

    @Override // X.InterfaceC868510XvS
    public void LJIILIIL(View view, View view2, Aweme aweme, User user) {
        FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
        Activity activityLJJJJLL = LJJJJLL();
        C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
        String str = c1073210dvQ.f2906m.s;
        flowFeedInteractUtils.getClass();
        if (FlowFeedInteractUtils.LIZJ(aweme, user, (FragmentActivity) activityLJJJJLL, str)) {
            FollowStatisticsServiceImpl.LJJI().LJII(aweme, c1073210dvQ.f2906m.s);
            FollowStatisticsServiceImpl.LJJI().LJFF(aweme, user, "name", c1073210dvQ.f2906m.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJ(View view, final Aweme aweme, final boolean z, final String str, final Map map) {
        CommentService.LIZ.getClass();
        C1059430dZC c1059430dZCLLJJIII = CommentServiceImpl.LLLL().LLJJIII(getFragment().getActivity(), aweme, getEventType(), CommentListScene.SEARCH);
        if (c1059430dZCLLJJIII == null) {
            return;
        }
        c1059430dZCLLJJIII.LIZLLL(new InterfaceC1059440dZD() { // from class: X.0dhJ
            /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
            @Override // X.InterfaceC1059440dZD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r10) {
                /*
                    r9 = this;
                    X.0dvI r2 = r9.LIZ
                    boolean r0 = r2
                    java.lang.String r5 = r3
                    com.ss.android.ugc.aweme.feed.model.Aweme r8 = r4
                    java.util.Map r4 = r5
                    r3 = 1
                    r1 = 0
                    if (r0 != 0) goto Lb8
                    boolean r0 = r2.i
                    if (r0 != 0) goto Lbb
                    r0 = 0
                L13:
                    r10.forceRefresh(r0)
                    r10.setEnterMethod(r5)
                    java.lang.String r0 = ""
                    r10.setPreviousPage(r0)
                    r10.setEnterFullScreen(r1)
                    r0 = 2
                    r10.setOpenFromType(r0)
                    boolean r0 = r8.isAwemeFromXiGua()
                    if (r0 == 0) goto L40
                    r10.setForceHideKeyboard(r3)
                    r10.setForceOpenReply(r1)
                    X.0dNU r0 = com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig.newBuilder()
                    r0.LIZLLL = r1
                    r0.LJ = r1
                    com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r0.LIZ()
                    r10.setCommentListPanelConfig(r0)
                L40:
                    java.lang.String r0 = r2.getEventType()
                    java.lang.String r6 = "general_search"
                    boolean r0 = android.text.TextUtils.equals(r0, r6)
                    if (r0 == 0) goto L98
                    X.1IUN r7 = X.C1IUN.LIZJ
                    java.lang.String r0 = r7.getSearchId(r6)
                    r10.setSearchId(r0)
                    java.lang.String r0 = r8.getAid()
                    r10.setSearchResultId(r0)
                    java.util.HashMap r5 = new java.util.HashMap
                    r5.<init>()
                    java.lang.String r1 = "list_item_id"
                    java.lang.String r0 = r8.getAid()
                    r5.put(r1, r0)
                    java.lang.String r1 = "search_result_id"
                    java.lang.String r0 = r8.getAid()
                    r5.put(r1, r0)
                    java.lang.String r1 = "search_id"
                    java.lang.String r0 = r10.getSearchId()
                    r5.put(r1, r0)
                    java.lang.String r1 = "search_keyword"
                    java.lang.String r0 = r7.E()
                    r5.put(r1, r0)
                    java.lang.String r0 = "enter_from"
                    r5.put(r0, r6)
                    java.lang.String r1 = "pipeline_version"
                    java.lang.String r0 = "1"
                    r5.put(r1, r0)
                    java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r5)
                    r10.setSearchParams(r0)
                L98:
                    if (r4 == 0) goto Lb4
                    r10.setExtra(r4)
                    java.lang.String r0 = "search_show_comment_style"
                    java.lang.Object r1 = r4.get(r0)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto Lb4
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    int r0 = r1.intValue()
                    if (r0 != r3) goto Lb4
                    java.lang.String r0 = "click_video_abstract"
                    r10.setEventType(r0)
                Lb4:
                    r10.setCommentHostAwemePlayerDelegate(r2)
                    return
                Lb8:
                    r2.getClass()
                Lbb:
                    r0 = 1
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1064460dhJ.LIZ(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
            }
        });
        c1059430dZCLLJJIII.LIZJ();
        ((c) this.mView).LJIIIZ(aweme, true);
        FollowStatisticsServiceImpl.LJJI().LJIIIZ(aweme, ((C1073210dvQ) this).f2906m.s);
        this.i = false;
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILL(View view, View view2, Aweme mAweme, TextExtraStruct textExtraStruct, Map map) {
        FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
        C1073210dvQ c1073210dvQ = (C1073210dvQ) this;
        String str = c1073210dvQ.f2906m.s;
        flowFeedInteractUtils.getClass();
        Intrinsics.checkNotNullParameter(mAweme, "mAweme");
        if (view != null && view2 != null && textExtraStruct != null) {
            if (textExtraStruct.getType() == 1) {
                CommerceChallengeServiceImpl.LJJ().LJIJI(textExtraStruct);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "aweme://challenge/detail/");
                smartRouteBuildRoute.withParam("id", textExtraStruct.getHashTagName());
                smartRouteBuildRoute.withParam("aweme_id", mAweme.getAid());
                smartRouteBuildRoute.withParam("extra_challenge_from", str);
                smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
                smartRouteBuildRoute.open();
            } else {
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                Context context = view2.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://user/profile/");
                sb.append(textExtraStruct.getUserId());
                C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                c1b0h.LIZIZ("sec_user_id", textExtraStruct.getSecUid());
                c1b0h.LIZIZ("profile_from", "video_at");
                c1b0h.LIZIZ("video_id", mAweme.getAid());
                c1b0h.LIZ(mAweme.getEnterpriseType(), "profile_enterprise_type");
                c2249061Cth.LJI((Activity) context, c1b0h.LIZJ());
            }
            FollowStatisticsServiceImpl.LJJI().LJIIIIZZ(view.getContext(), mAweme, textExtraStruct, c1073210dvQ.f2906m.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LIZLLL(Aweme aweme, List<User> list, Comment comment, String str, Map<String, Object> map) {
        Long lValueOf;
        String cid;
        if (!AccountProxyService.userService().isLogin()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111618);
            Context context = getFragment().getContext();
            String eventType = getEventType();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            c0vss.LIZ.putString("group_id", aweme.getAid());
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aweme.getAid()));
            AccountProxyService.showLogin(context, eventType, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dvN
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                }
            });
            return;
        }
        String str2 = "";
        if (this.a != null && BravoCommentShowAB.LIZ()) {
            Fragment fragment = getFragment();
            int i = this.a.d;
            if (aweme != null) {
                CommentListScene commentListScene = CommentListScene.SEARCH;
                AwemeStatistics statistics = aweme.getStatistics();
                FragmentActivity activity = null;
                if (statistics != null) {
                    lValueOf = Long.valueOf(statistics.getCommentCount());
                } else {
                    lValueOf = null;
                }
                C1072730due c1072730due = new C1072730due(commentListScene, C0G0D.LJII(lValueOf));
                C1072770dui c1072770dui = c1072730due.LJFF;
                c1072770dui.LIZ = i;
                c1072770dui.LJIIL = false;
                c1072770dui.LIZJ = 2;
                C1072760duh c1072760duh = c1072730due.LJ;
                c1072760duh.LJIJ = str;
                c1072760duh.LJII = "";
                C0LNF c0lnf = c1072730due.LIZLLL;
                c0lnf.LIZIZ = !aweme.isAwemeFromXiGua();
                c0lnf.LIZJ = !aweme.isAwemeFromXiGua();
                c0lnf.LIZLLL = aweme.isAwemeFromXiGua();
                if (aweme.isAwemeFromXiGua()) {
                    C0LNF c0lnf2 = c1072730due.LIZLLL;
                    c0lnf2.LJIIIIZZ = false;
                    c0lnf2.LJI = ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL();
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    c1072730due.LJFF.LIZ(entry.getValue(), entry.getKey());
                }
                ArrayList arrayList = new ArrayList();
                if (comment != null && (cid = comment.getCid()) != null) {
                    arrayList.add(cid);
                }
                FeedCommentDialogParam.LJFF(c1072730due, arrayList);
                c1072730due.LJ.LJIILL = C14BS.LIZIZ.getMobService().LIZLLL(fragment);
                FeedCommentDialogParam.LJIIIZ(c1072730due, aweme, i);
                if (Intrinsics.areEqual(getEventType(), "general_search")) {
                    C1IUN c1iun = C1IUN.LIZJ;
                    String searchId = c1iun.getSearchId("general_search");
                    HashMap map2 = new HashMap();
                    map2.put("list_item_id", aweme.getAid());
                    map2.put("search_result_id", aweme.getAid());
                    map2.put("search_id", searchId);
                    map2.put("search_keyword", c1iun.E());
                    map2.put("enter_from", "general_search");
                    map2.put("pipeline_version", ProfileManager.VERSION);
                    C1072760duh c1072760duh2 = c1072730due.LJ;
                    c1072760duh2.LJIJI = searchId;
                    c1072760duh2.LJIJJ = aweme.getAid();
                    c1072760duh2.LJIJJLI = GsonUtil.toJson(map2);
                }
                String aid = aweme.getAid();
                if (aid != null) {
                    str2 = aid;
                }
                BravoConfig bravoConfig = new BravoConfig("0", str2, getEventType(), aweme.getAuthor(), aweme, this, null, 64);
                ICommentController iCommentControllerCreateCommentController = BravoComment.Companion.get().createCommentController();
                if (fragment != null) {
                    activity = fragment.getActivity();
                }
                ICommentController.DefaultImpls.showCommentPanel$default(iCommentControllerCreateCommentController, activity, bravoConfig, c1072730due.LIZIZ(), null, 8, null);
            }
        } else if (this.a != null) {
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), getEventType(), this.a.d, CommentListScene.SEARCH);
            videoCommentPageParam.setForceOpenReply(!aweme.isAwemeFromXiGua());
            videoCommentPageParam.setForceHideKeyboard(aweme.isAwemeFromXiGua());
            videoCommentPageParam.setEnterMethod(str);
            videoCommentPageParam.setPreviousPage("");
            videoCommentPageParam.setEnterFullScreen(false);
            videoCommentPageParam.setShowReplyWithInsert(!aweme.isAwemeFromXiGua());
            videoCommentPageParam.setOpenFromType(2);
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(this);
            if (aweme.isAwemeFromXiGua()) {
                C1052170dNU c1052170dNUNewBuilder = CommentListPanelConfig.newBuilder();
                c1052170dNUNewBuilder.LIZLLL = false;
                c1052170dNUNewBuilder.LIZIZ = ISearchService.CC.getOrDefault().LLJJL();
                videoCommentPageParam.setCommentListPanelConfig(c1052170dNUNewBuilder.LIZ());
            }
            videoCommentPageParam.setExtra(map);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(comment.getCid());
            FeedCommentDialogParam.LJ(videoCommentPageParam, arrayList2);
            FeedCommentDialogParam.LJII(getFragment(), videoCommentPageParam, aweme);
            if (TextUtils.equals(getEventType(), "general_search")) {
                C1IUN c1iun2 = C1IUN.LIZJ;
                videoCommentPageParam.setSearchId(c1iun2.getSearchId("general_search"));
                videoCommentPageParam.setSearchResultId(aweme.getAid());
                HashMap map3 = new HashMap();
                map3.put("list_item_id", aweme.getAid());
                map3.put("search_result_id", aweme.getAid());
                map3.put("search_id", videoCommentPageParam.getSearchId());
                map3.put("search_keyword", c1iun2.E());
                map3.put("enter_from", "general_search");
                map3.put("pipeline_version", ProfileManager.VERSION);
                videoCommentPageParam.setSearchParams(GsonUtil.toJson(map3));
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(getFragment().getActivity(), aweme, videoCommentPageParam);
        } else {
            C1046810dEq.LIZIZ("onExposedCommentClick mDialogController is null");
        }
        ((c) this.mView).LJIIIZ(aweme, true);
        if (C018Y.LIZ) {
            this.i = false;
        }
    }
}
