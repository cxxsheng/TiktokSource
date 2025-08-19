package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.ITwiceVerifyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.0do1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068620do1 implements InterfaceC868600Xvb {
    public final Context a;
    public final Fragment b;
    public final InterfaceC1050370dKa c;
    public final InterfaceC1052840dOZ d;
    public C1093670eSQ e;
    public ItemDeletePresenter f;
    public C21629419e5 g;
    public InterfaceC1052130dNQ h;
    public Aweme i;
    public final String j;
    public final String k;
    public final C1068630do2 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1068660do5 f2888m;
    public final C1068670do6 n;
    public final C1068680do7 o;

    @Override // X.InterfaceC868510XvS
    public final void LIZIZ(Aweme aweme, List<String> list) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZJ() {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJI(View view, View view2, Aweme aweme, User user) {
    }

    @Override // X.InterfaceC868600Xvb
    public final void LJIIJ(Aweme aweme, View view, View view2) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILIIL(View view, View view2, Aweme aweme, User user) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJIILJJIL() {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILL(View view, View view2, Aweme aweme, TextExtraStruct textExtraStruct, Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIFFI(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIZI(Aweme aweme) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIJ(Aweme aweme, View view) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB LJJIJIIJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJL(Aweme aweme, Comment comment, String str, Map map, View view) {
    }

    @Override // X.InterfaceC868600Xvb
    public final void LJJIZ(Aweme aweme, View view, View view2) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJJJI(String str, String str2) {
    }

    @Override // X.InterfaceC868510XvS
    public final /* synthetic */ AbstractC1023460cdB getModel() {
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInternalEvent(C21629419e5 c21629419e5) {
        this.l.onInternalEvent(c21629419e5);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0do6] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0do7] */
    public C1068620do1(Context context, Fragment fragment, InterfaceC1052840dOZ interfaceC1052840dOZ) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = context;
        this.b = fragment;
        this.c = null;
        this.d = interfaceC1052840dOZ;
        this.j = "school_detail";
        this.k = "";
        this.l = new C1068630do2(this);
        this.f2888m = new C1068660do5(this);
        this.n = new InterfaceC1068720doB() { // from class: X.0do6
            @Override // X.InterfaceC1068720doB
            public final void onItemDeleteFailed(Exception e, C0LNP c0lnp) {
                Intrinsics.checkNotNullParameter(e, "e");
                ITwiceVerifyService iTwiceVerifyServiceLIZIZ = TwiceVerifyManager.LIZIZ();
                FragmentActivity fragmentActivityRequireActivity = this.a.b.requireActivity();
                final C1068620do1 c1068620do1 = this.a;
                iTwiceVerifyServiceLIZIZ.LIZ(fragmentActivityRequireActivity, e, new SingleObserver<String>() { // from class: X.0do3
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e2) {
                        Intrinsics.checkNotNullParameter(e2, "e");
                        DuxToast.showText(c1068620do1.a, R.string.__res_0x7f11232c);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(String s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        C1068620do1 c1068620do12 = c1068620do1;
                        C21629419e5 c21629419e5 = c1068620do12.g;
                        if (c21629419e5 != null) {
                            c1068620do12.onInternalEvent(c21629419e5);
                        }
                        c1068620do1.g = null;
                    }
                });
            }

            @Override // X.InterfaceC1068720doB
            public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
                if (this.a.b.isAdded() && c0lnp != null) {
                    c0lnp.LIZ(this.a.b.getActivity());
                }
                EventBusWrapper.post(new C21629419e5(2, str));
            }
        };
        this.o = new InterfaceC872790Y5q() { // from class: X.0do7
            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ void LJJJZ(long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ String LLILLL() {
                return null;
            }

            @Override // X.InterfaceC872790Y5q
            public final void LLLLIL(String str, final int i, long j, final Aweme aweme) {
                String aid;
                final String strLJIIJJI;
                String aid2;
                if (!NetworkUtils.isNetworkAvailable(this.a.a)) {
                    DuxToast.showText(this.a.a, R.string.network_unavailable);
                    return;
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                this.a.getClass();
                final int i2 = 0;
                JSONObject jSONObjectLIZ = iRequestIdServiceLJ.LIZ(0, aweme);
                Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
                if (i == 1) {
                    IFollowStatisticsService iFollowStatisticsServiceLJJI = FollowStatisticsServiceImpl.LJJI();
                    C1068620do1 c1068620do1 = this.a;
                    iFollowStatisticsServiceLJJI.LJIILIIL(aweme, j, c1068620do1.j, 0, c1068620do1.k, str);
                } else {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    String strLIZIZ = DiggNotCheckLoginExperiment.LIZIZ();
                    String str2 = this.a.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    MobClickHelper.onEvent(applicationContext, strLIZIZ, str2, aid, 0L, jSONObjectLIZ);
                    FollowStatisticsServiceImpl.LJJI().LJIIZILJ(this.a.j, aweme);
                }
                DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    strLJIIJJI = C1006140cBF.LIZJ();
                } else {
                    strLJIIJJI = C1006140cBF.LJIIJJI();
                }
                if (aweme != null && aweme.isAwemeFromXiGua()) {
                    i2 = 1;
                }
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0do8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String aid3;
                        Aweme aweme2 = aweme;
                        if (aweme2 == null || (aid3 = aweme2.getAid()) == null) {
                            aid3 = "";
                        }
                        FeedActionApi.LJII(i, i2, aid3, strLJIIJJI);
                    }
                });
                if (aweme == null || (aid2 = aweme.getAid()) == null) {
                    aid2 = "";
                }
                AwemeService.LJIJI().LIZJ(i, aid2);
                C21629419e5 c21629419e5 = new C21629419e5(13, aid2);
                String str3 = this.a.j;
                c21629419e5.LIZJ = str3;
                c21629419e5.LIZLLL = str3;
                EventBusWrapper.post(c21629419e5);
            }

            @Override // X.InterfaceC872790Y5q
            public final void P(Aweme aweme, int i, String str, long j, Map map) {
                LLLLIL(str, i, j, aweme);
            }
        };
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIIL(Aweme aweme, View view, View view2) {
        C1093680eSR c1093680eSR = new C1068920doV().LIZ;
        c1093680eSR.LJIIIZ = "school_detail";
        C1093670eSQ c1093670eSQ = this.e;
        if (c1093670eSQ != null) {
            c1093670eSQ.LJIIJ(this.b.getActivity(), aweme, c1093680eSR);
        }
        if (aweme != null) {
            ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
            clickMoreButtonEvent.LJJJJZ = aweme.getAuthorUid();
            clickMoreButtonEvent.LIZJ = this.f2888m.a.j;
            clickMoreButtonEvent.LJJJJZI = "list";
            clickMoreButtonEvent.LJJLIIIJILLIZJL = this.j;
            clickMoreButtonEvent.LJJJJIZL(aweme);
            clickMoreButtonEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "click_more_button", this.j));
            clickMoreButtonEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJZLJL(Aweme aweme, Comment comment, int i) {
        boolean z;
        int i2;
        FragmentActivity fragmentActivity;
        int i3;
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            DmtToast.makeNegativeToast(this.a, R.string.network_unavailable).show();
            return;
        }
        if (aweme != null && comment != null) {
            this.i = aweme;
            if (comment.getUserDigged() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            if (this.h == null) {
                CommentService.LIZ.getClass();
                CommentDiggPresenter commentDiggPresenterLLLILZLLLI = CommentServiceImpl.LLLL().LLLILZLLLI();
                this.h = commentDiggPresenterLLLILZLLLI;
                if (commentDiggPresenterLLLILZLLLI != null) {
                    commentDiggPresenterLLLILZLLLI.LJJ(this.c);
                }
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.h;
            if (interfaceC1052130dNQ != null) {
                C1041440d6B c1041440d6B = new C1041440d6B();
                c1041440d6B.LIZIZ = comment.getCid();
                c1041440d6B.LIZLLL = comment.getAwemeId();
                c1041440d6B.LJFF = String.valueOf(i2);
                c1041440d6B.LIZ = this.j;
                c1041440d6B.LJII = aweme.isAwemeFromXiGua() ? 1 : 0;
                if (comment.getCommentType() == 2) {
                    i3 = 3;
                } else {
                    i3 = 1;
                }
                c1041440d6B.LJIIIIZZ = i3;
                c1041440d6B.LJIIIZ = this.k;
                interfaceC1052130dNQ.LJIJ(new C1050350dKY(c1041440d6B));
            }
            Context context = this.a;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJZL(fragmentActivity, comment, z);
            }
            if (i2 == 1) {
                FollowStatisticsServiceImpl.LJJI().LIZLLL(this.i, comment, this.f2888m.a.j, i);
                comment.setUserDigged(1);
                comment.setDiggCount(comment.getDiggCount() + 1);
            } else {
                CommentServiceImpl.LLLL().LLILZ(this.f2888m.a.j, aweme, comment, null, null);
                comment.setUserDigged(0);
                comment.setDiggCount(comment.getDiggCount() - 1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJ(View view, final Aweme aweme, final boolean z, final String str, final Map map) {
        CommentService.LIZ.getClass();
        C1059430dZC c1059430dZCLLJJIII = CommentServiceImpl.LLLL().LLJJIII(this.b.getActivity(), aweme, this.j, CommentListScene.SCHOOL_STORY);
        if (c1059430dZCLLJJIII == null) {
            return;
        }
        c1059430dZCLLJJIII.LIZLLL(new InterfaceC1059440dZD() { // from class: X.0dm5
            @Override // X.InterfaceC1059440dZD
            public final void LIZ(VideoCommentPageParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                boolean z2 = z;
                String str2 = str;
                C1068620do1 c1068620do1 = this;
                Map<String, Object> map2 = map;
                Aweme aweme2 = aweme;
                param.forceRefresh(z2);
                param.setEnterMethod(str2);
                param.setPreviousPage(c1068620do1.k);
                param.setEnterFullScreen(false);
                param.setOpenFromType(2);
                if (map2 != null) {
                    param.setExtra(map2);
                }
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLILLJJLI(param, aweme2);
                param.setCommentHostAwemePlayerDelegate(c1068620do1.d);
            }
        });
        c1059430dZCLLJJIII.LIZJ();
        FollowStatisticsServiceImpl.LJJI().LJIIIZ(aweme, this.f2888m.a.j);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LIZLLL(Aweme aweme, List<User> list, Comment comment, String str, Map<String, Object> map) {
        boolean z;
        boolean zIsAwemeFromXiGua;
        boolean z2;
        String cid;
        boolean zLLJJL;
        String aid;
        String aid2 = null;
        if (!AccountProxyService.userService().isLogin()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111618);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context = this.a;
            String str2 = this.j;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c0vss.LIZ.putString("group_id", aid);
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid2));
            AccountProxyService.showLogin(context, str2, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0do4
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
        C1093670eSQ c1093670eSQ = this.e;
        if (c1093670eSQ != null) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid2, this.j, c1093670eSQ.d, CommentListScene.SCHOOL_STORY);
            if (aweme != null && !aweme.isAwemeFromXiGua()) {
                z = true;
            } else {
                z = false;
            }
            videoCommentPageParam.setForceOpenReply(z);
            if (aweme != null) {
                zIsAwemeFromXiGua = aweme.isAwemeFromXiGua();
            } else {
                zIsAwemeFromXiGua = false;
            }
            videoCommentPageParam.setForceHideKeyboard(zIsAwemeFromXiGua);
            videoCommentPageParam.setEnterMethod(str);
            videoCommentPageParam.setPreviousPage(this.k);
            videoCommentPageParam.setEnterFullScreen(false);
            if (aweme != null && !aweme.isAwemeFromXiGua()) {
                z2 = true;
            } else {
                z2 = false;
            }
            videoCommentPageParam.setShowReplyWithInsert(z2);
            videoCommentPageParam.setOpenFromType(2);
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(this.d);
            if (aweme != null && aweme.isAwemeFromXiGua()) {
                CommentListPanelConfig.Companion.getClass();
                C1052170dNU c1052170dNU = new C1052170dNU();
                c1052170dNU.LIZLLL = false;
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                if (iSearchService != null) {
                    zLLJJL = iSearchService.LLJJL();
                } else {
                    zLLJJL = false;
                }
                c1052170dNU.LIZIZ = zLLJJL;
                c1052170dNU.LJIIIZ = false;
                videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
            }
            videoCommentPageParam.setExtra(map);
            ArrayList arrayList = new ArrayList();
            if (comment == null || (cid = comment.getCid()) == null) {
                cid = "";
            }
            arrayList.add(cid);
            FeedCommentDialogParam.LJ(videoCommentPageParam, arrayList);
            FeedCommentDialogParam.LJII(this.b, videoCommentPageParam, aweme);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(this.b.getActivity(), aweme, videoCommentPageParam);
        }
    }
}
