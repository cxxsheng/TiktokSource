package com.bytedance.android.gamecp.business.props;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C1109704Fo;
import X.C13306052n;
import X.C19661211pP;
import X.C826900WPd;
import Y.AActionS599S0100000_39;
import Y.ACListenerS76S0100000_39;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.props.info.GameCPBindRoleListResponse;
import com.bytedance.android.gamecp.business.view.CommonErrorView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PropAccountListDialog extends BaseGamePromoteDialogV2 {
    public final String gameId;
    public final AccountInputDialog inputDialog;
    public final boolean isPortrait;
    public C13306052n mAdapter;
    public LoadingStatusView mLoadingView;
    public final PropDetailPresenter mPresenter;
    public RecyclerView mRecyclerView;
    public final int maxHeight;
    public final int maxSize;
    public final Map<String, Object> params;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13ab;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean isBgDim() {
        return false;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, C826900WPd.LIZIZ(393.0f), -1};
    }

    private final View getEmptyView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1109704Fo c1109704Fo = new C1109704Fo(context);
        c1109704Fo.setImageLayoutParams(new LinearLayout.LayoutParams(C826900WPd.LIZIZ(240.0f), C826900WPd.LIZIZ(160.0f)));
        c1109704Fo.setMsgText(C826900WPd.LJIIJ(R.string.__res_0x7f119821));
        return c1109704Fo;
    }

    private final View getErrorView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonErrorView commonErrorView = new CommonErrorView(context);
        commonErrorView.setOnRetryClickListener(new ALambdaS870S0100000_39(this, 144));
        commonErrorView.setImageLayoutParams(new LinearLayout.LayoutParams(C826900WPd.LIZIZ(240.0f), C826900WPd.LIZIZ(160.0f)));
        return commonErrorView;
    }

    public final void fetchAccountList() {
        Observable<AbstractC19782212Lh<GameCPBindRoleListResponse>> observableDoFinally;
        Disposable disposableSubscribe;
        LoadingStatusView loadingStatusView = this.mLoadingView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZLLL();
        }
        View viewFindViewById = findViewById(R.id.dmt);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewFindViewById);
        }
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        Observable<AbstractC19782212Lh<GameCPBindRoleListResponse>> observableObserveOn = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).fetchAccountList(this.gameId).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS599S0100000_39(this, 8))) != null) {
            final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(138);
            Observable<AbstractC19782212Lh<GameCPBindRoleListResponse>> observableFilter = observableDoFinally.filter(new Predicate(aFLambdaS397S0000000_39) { // from class: X.11hF
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS397S0000000_39, "function");
                    this.a = aFLambdaS397S0000000_39;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 289), 64), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(139), 64))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, getMCompositeDisposable());
            }
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        this.mLoadingView = (LoadingStatusView) findViewById(R.id.pw1);
        if (GameCpTargetUtils.isSaaS()) {
            LoadingStatusView loadingStatusView = this.mLoadingView;
            if (loadingStatusView != null) {
                C19661211pP c19661211pPLIZ = C19661211pP.LIZ(getContext());
                c19661211pPLIZ.LIZIZ(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705fc));
                loadingStatusView.setBuilder(c19661211pPLIZ);
            }
        } else {
            LoadingStatusView loadingStatusView2 = this.mLoadingView;
            if (loadingStatusView2 != null) {
                C19661211pP c19661211pPLIZ2 = C19661211pP.LIZ(getContext());
                c19661211pPLIZ2.LIZLLL = getErrorView();
                c19661211pPLIZ2.LIZJ = getEmptyView();
                c19661211pPLIZ2.LIZIZ = new DouyinLoadingLayout(getContext());
                loadingStatusView2.setBuilder(c19661211pPLIZ2);
            }
        }
        View viewFindViewById = findViewById(R.id._1lj_res_0x7f0ab390);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS76S0100000_39(this, 8));
        }
        this.mRecyclerView = (RecyclerView) findViewById(R.id.wl0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        C13306052n c13306052n = new C13306052n(getMContext());
        this.mAdapter = c13306052n;
        c13306052n.c = new ALambdaS976S0100000_39(this, 17);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mAdapter);
        }
        fetchAccountList();
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initTrack(View pageView) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        super.initTrack(pageView);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        Map mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        Object obj = this.params.get("page_previous_route");
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        GamecpTracker.LJIJJLI(this, pageView, "role_confirm", mapEmptyMap2, mapEmptyMap, true, true);
        View viewFindViewById = findViewById(R.id._1lj_res_0x7f0ab390);
        if (viewFindViewById != null) {
            GamecpTracker.LJIIZILJ(viewFindViewById, "role_add", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11hG
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, true, 32);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropAccountListDialog(Context mContext, boolean z, Map<String, Object> params, PropDetailPresenter propDetailPresenter, String gameId, AccountInputDialog accountInputDialog) {
        int i;
        int iLJII;
        super(mContext, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.isPortrait = z;
        this.params = params;
        this.mPresenter = propDetailPresenter;
        this.gameId = gameId;
        this.inputDialog = accountInputDialog;
        if (z) {
            i = 6;
        } else {
            i = 4;
        }
        this.maxSize = i;
        if (z) {
            iLJII = UtilityKotlinExtentionsKt.LIZJ(336);
        } else {
            iLJII = C826900WPd.LJII() - UtilityKotlinExtentionsKt.LIZJ(116);
        }
        this.maxHeight = iLJII;
    }
}
