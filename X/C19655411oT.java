package X;

import Y.AConsumerS126S0100000_39;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.CommentDetailListView;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655411oT extends BaseGameDetailTabWidget<C19655511oU> {
    public final C19617511iM i;
    public final GamePromoteCommentViewModel j;
    public final CompositeDisposable k;
    public CommentDetailListView l;

    /* renamed from: m, reason: collision with root package name */
    public long f3987m;
    public String n;
    public boolean o;
    public String p;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13c7;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19655511oU c19655511oU = (C19655511oU) props();
        if (c19655511oU == null || (str = c19655511oU.LIZ) == null) {
            return "tab_comment";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19655511oU c19655511oU = (C19655511oU) props();
        if (c19655511oU == null || (str = c19655511oU.LIZIZ) == null) {
            return "评价";
        }
        return str;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        CommentDetailListView commentDetailListView = (CommentDetailListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ox__res_0x7f0a6398);
        this.l = commentDetailListView;
        if (commentDetailListView != null) {
            return (NestedChildRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commentDetailListView, R.id.wmv);
        }
        return null;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        GameDetailTrackV2.LIZLLL(System.currentTimeMillis() - this.f3987m, this.p);
        this.k.dispose();
        CommentDetailListView commentDetailListView = this.l;
        if (commentDetailListView != null) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel = commentDetailListView.j;
            if (gamePromoteCommentViewModel != null) {
                gamePromoteCommentViewModel.r = null;
            }
            commentDetailListView.c.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        CommentDetailListView commentDetailListView;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        Observable<String> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        super.onMount();
        this.l = (CommentDetailListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ox__res_0x7f0a6398);
        C19655511oU c19655511oU = (C19655511oU) props();
        if ((c19655511oU == null || !Intrinsics.areEqual(c19655511oU.LJFF, Boolean.TRUE)) && (commentDetailListView = this.l) != null) {
            commentDetailListView.setUpdateCommentEntranceInfoHere(false);
        }
        CommentDetailListView commentDetailListView2 = this.l;
        if (commentDetailListView2 != null) {
            commentDetailListView2.LIZIZ(this.j);
        }
        CommentDetailListView commentDetailListView3 = this.l;
        if (commentDetailListView3 != null) {
            commentDetailListView3.setOcclusionListener(new ALambdaS923S0100000_39(this, 266));
        }
        CommentDetailListView commentDetailListView4 = this.l;
        if (commentDetailListView4 != null) {
            commentDetailListView4.setShowLoadingListener(new ALambdaS870S0100000_39(this, 123));
        }
        CommentDetailListView commentDetailListView5 = this.l;
        if (commentDetailListView5 != null) {
            commentDetailListView5.setHideLoadingListener(new ALambdaS870S0100000_39(this, 124));
        }
        CommentDetailListView commentDetailListView6 = this.l;
        if (commentDetailListView6 != null) {
            commentDetailListView6.setShowEmptyListener(new ALambdaS870S0100000_39(this, 125));
        }
        CommentDetailListView commentDetailListView7 = this.l;
        if (commentDetailListView7 != null) {
            commentDetailListView7.setShowErrorListener(new ALambdaS870S0100000_39(this, 126));
        }
        C19617511iM c19617511iM = this.i;
        if (c19617511iM != null && (interfaceC1162204ZtAl1 = c19617511iM.al1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 267), 56))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe3, this.k);
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.j;
        if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtEl1 = gamePromoteCommentViewModel.el1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtEl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 268), 56))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe2, this.k);
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = this.j;
        if (gamePromoteCommentViewModel2 != null && (interfaceC1162204ZtBl1 = gamePromoteCommentViewModel2.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 269), 56))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (this.o) {
            Ah();
            LoadingStatusView loadingStatusView = this.e;
            if (loadingStatusView != null) {
                loadingStatusView.LIZ();
            }
            LoadingStatusView loadingStatusView2 = this.e;
            if (loadingStatusView2 != null) {
                UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
            }
            LoadingStatusView loadingStatusView3 = this.e;
            if (loadingStatusView3 != null) {
                loadingStatusView3.LIZLLL();
            }
            this.contentView.setVisibility(0);
        }
        this.f3987m = System.currentTimeMillis();
        sendIntent(new C19620011il("tab_comment"));
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.j;
        if (gamePromoteCommentViewModel == null || (str = gamePromoteCommentViewModel.G) == null) {
            str = "";
        }
        this.p = str;
        if (str.length() == 0) {
            this.p = "comment_tab_click";
        }
        CommentDetailListView commentDetailListView = this.l;
        if (commentDetailListView != null) {
            commentDetailListView.setEnterWay(this.p);
        }
        String enterFrom = this.p;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Pair[] pairArr = {TuplesKt.to("identity", "user"), TuplesKt.to("enter_from", enterFrom)};
        Boolean bool = null;
        GameDetailTrackV2.LJII("livesdk_game_promote_user_comment_page_show", MapsKt__MapsKt.mutableMapOf(pairArr), null);
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = this.j;
        if (gamePromoteCommentViewModel2 != null) {
            gamePromoteCommentViewModel2.G = "";
        }
        if (this.o) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel3 = this.j;
            if (gamePromoteCommentViewModel3 != null) {
                C19655511oU c19655511oU = (C19655511oU) props();
                if (c19655511oU != null) {
                    str5 = c19655511oU.LIZJ;
                } else {
                    str5 = null;
                }
                gamePromoteCommentViewModel3.h = str5;
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel4 = this.j;
            if (gamePromoteCommentViewModel4 != null) {
                GameCpInfo gameCpInfo = new GameCpInfo();
                C19655511oU c19655511oU2 = (C19655511oU) props();
                if (c19655511oU2 != null) {
                    str2 = c19655511oU2.LIZJ;
                } else {
                    str2 = null;
                }
                gameCpInfo.a = str2;
                C19655511oU c19655511oU3 = (C19655511oU) props();
                if (c19655511oU3 != null) {
                    str3 = c19655511oU3.LIZLLL;
                } else {
                    str3 = null;
                }
                gameCpInfo.b = str3;
                C19655511oU c19655511oU4 = (C19655511oU) props();
                if (c19655511oU4 != null) {
                    str4 = c19655511oU4.LJ;
                } else {
                    str4 = null;
                }
                gameCpInfo.s = str4;
                gamePromoteCommentViewModel4.g = gameCpInfo;
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel5 = this.j;
            if (gamePromoteCommentViewModel5 != null) {
                C19655511oU c19655511oU5 = (C19655511oU) props();
                if (c19655511oU5 != null) {
                    bool = c19655511oU5.LJFF;
                }
                gamePromoteCommentViewModel5.H = bool;
            }
            CommentDetailListView commentDetailListView2 = this.l;
            if (commentDetailListView2 != null) {
                commentDetailListView2.LIZLLL(commentDetailListView2.d);
            }
            this.o = false;
        }
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
    }

    public C19655411oT(Function1<? super PureWidget<C19655511oU>, Unit> function1) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        super(function1);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        String value = null;
        C19617511iM c19617511iM = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        this.i = c19617511iM;
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(GamePromoteCommentViewModel.class);
        this.j = (GamePromoteCommentViewModel) (c1627510sLSLJFF2 instanceof GamePromoteCommentViewModel ? c1627510sLSLJFF2 : null);
        this.k = new CompositeDisposable();
        if (c19617511iM != null && (interfaceC1162204ZtAl1 = c19617511iM.al1()) != null) {
            value = interfaceC1162204ZtAl1.getValue();
        }
        this.n = value;
        this.o = true;
        this.p = "";
    }
}
