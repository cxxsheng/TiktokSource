package com.bytedance.android.live.broadcast.game;

import X.C0B4U;
import X.C1637570sbg;
import X.C1E30;
import X.C1E32;
import X.C1EUQ;
import X.C2279001E2d;
import X.C2279201E2x;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AActionS607S0100000_49;
import Y.AConsumerS136S0100000_49;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.broadcast.api.GameTabItem;
import com.bytedance.android.live.broadcast.api.LiveGameDiscoverApi;
import com.bytedance.android.live.broadcast.game.LiveGameFragment;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class LiveGameFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int x = 0;
    public View d;
    public boolean e;
    public boolean f;
    public GameTabItem h;
    public C2279201E2x j;
    public int k;
    public int o;
    public DouyinLoadingLayout p;
    public DouyinLoadingLayout q;
    public DoubleBallSwipeRefreshLayout r;
    public final Lazy u;
    public final C1E30 v;
    public final Lazy w;
    public final CompositeDisposable c = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 76));
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f5600m = "";
    public String n = "";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 73));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5601t = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 72));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/game/LiveGameFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveGameFragment";
    }

    public final C2279001E2d xV() {
        return (C2279001E2d) this.g.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.dispose();
        ((RecyclerView) this.f5601t.getValue()).removeOnScrollListener(this.v);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.1E2z] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1E30] */
    public LiveGameFragment() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 74));
        this.u = lazy;
        final ?? r1 = new C1E32() { // from class: X.1E2z
            @Override // X.C1E32
            public final void onLoadMore() {
                FeedExtra feedExtra;
                C2279201E2x c2279201E2x;
                FeedExtra feedExtra2;
                LiveGameFragment liveGameFragment = this.LIZ;
                LiveGameFragment.zV(liveGameFragment.q, true);
                int i = liveGameFragment.k;
                if (i != 1) {
                    if (i == 2 && (c2279201E2x = liveGameFragment.j) != null && (feedExtra2 = c2279201E2x.LIZIZ) != null) {
                        liveGameFragment.wV(feedExtra2.f5560m, liveGameFragment.l);
                    }
                } else {
                    C2279201E2x c2279201E2x2 = liveGameFragment.j;
                    if (c2279201E2x2 != null && (feedExtra = c2279201E2x2.LIZIZ) != null) {
                        liveGameFragment.vV(feedExtra.f5560m);
                    }
                }
                liveGameFragment.o = 3;
            }
        };
        final GridLayoutManager gridLayoutManager = (GridLayoutManager) lazy.getValue();
        this.v = new RecyclerView.OnScrollListener(r1, gridLayoutManager) { // from class: X.1E30
            public final C1E32 a;
            public final GridLayoutManager b;
            public boolean c;

            {
                Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
                this.a = r1;
                this.b = gridLayoutManager;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                C1E32 c1e32;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0 && this.b.findLastCompletelyVisibleItemPosition() == this.b.getItemCount() - 1 && this.c && (c1e32 = this.a) != null) {
                    c1e32.onLoadMore();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                if (i2 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.c = z;
            }
        };
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 75));
    }

    public final void uV(int i) {
        this.o = i;
        int i2 = this.k;
        if (i2 != 1) {
            if (i2 == 2) {
                wV(0L, this.l);
                return;
            }
            return;
        }
        vV(0L);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        List<FeedItem> list;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        super.setUserVisibleHint(z);
        if (z && this.e) {
            if (!this.f) {
                uV(1);
                this.f = true;
            }
            C2279201E2x c2279201E2x = this.j;
            if (c2279201E2x == null || (list = c2279201E2x.LIZ) == null || list.size() <= 0 || (iFindFirstVisibleItemPosition = ((LinearLayoutManager) this.u.getValue()).findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = ((LinearLayoutManager) this.u.getValue()).findLastVisibleItemPosition())) {
                return;
            }
            while (true) {
                ((C0B4U) this.s.getValue()).LLLLIL(iFindFirstVisibleItemPosition);
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    public final void vV(long j) {
        C2279001E2d c2279001E2dXV = xV();
        ((InterfaceC1162304Zu) c2279001E2dXV.f.LIZ(c2279001E2dXV, C2279001E2d.h[1])).setValue(Boolean.TRUE);
        c2279001E2dXV.g = false;
        Observable<ExtraResponse<List<FeedItem>, FeedExtra>> liveGameRecRoomList = ((LiveGameDiscoverApi) LiveClient.get().getService(LiveGameDiscoverApi.class)).getLiveGameRecRoomList(20L, Long.valueOf(j), "discover_page-live_game_all", 1128);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = liveGameRecRoomList.compose(new C945080aal()).doFinally(new AActionS607S0100000_49(c2279001E2dXV, 0)).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(c2279001E2dXV, 83), 36), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(c2279001E2dXV, 84), 36));
        if (disposableSubscribe != null) {
            c2279001E2dXV.Zk1(disposableSubscribe);
        }
    }

    public static void zV(DouyinLoadingLayout douyinLoadingLayout, boolean z) {
        if (z) {
            if (douyinLoadingLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(douyinLoadingLayout);
                douyinLoadingLayout.LIZIZ();
                return;
            }
            return;
        }
        if (douyinLoadingLayout == null) {
            return;
        }
        douyinLoadingLayout.LIZJ();
        UtilityKotlinExtentionsKt.LJIJI(douyinLoadingLayout);
    }

    public final void wV(long j, String idStr) {
        C2279001E2d c2279001E2dXV = xV();
        c2279001E2dXV.getClass();
        Intrinsics.checkNotNullParameter(idStr, "idStr");
        ((InterfaceC1162304Zu) c2279001E2dXV.f.LIZ(c2279001E2dXV, C2279001E2d.h[1])).setValue(Boolean.TRUE);
        c2279001E2dXV.g = false;
        Observable<ExtraResponse<List<FeedItem>, FeedExtra>> liveGameTabRoomList = ((LiveGameDiscoverApi) LiveClient.get().getService(LiveGameDiscoverApi.class)).getLiveGameTabRoomList(idStr, "", 0L, 20L, Long.valueOf(j), "discover_page-live_game_game", 1128);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = liveGameTabRoomList.compose(new C945080aal()).doFinally(new AActionS607S0100000_49(c2279001E2dXV, 1)).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(c2279001E2dXV, 85), 36), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(c2279001E2dXV, 86), 36));
        if (disposableSubscribe != null) {
            c2279001E2dXV.Zk1(disposableSubscribe);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        GameTabItem gameTabItem;
        String string;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = true;
        Bundle arguments = getArguments();
        View view2 = null;
        if (arguments != null) {
            gameTabItem = (GameTabItem) arguments.getParcelable("key_game_item");
        } else {
            gameTabItem = null;
        }
        if (!(gameTabItem instanceof GameTabItem)) {
            gameTabItem = null;
        }
        this.h = gameTabItem;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("key_game_category")) == null) {
            string = "";
        }
        this.f5600m = string;
        GameTabItem gameTabItem2 = this.h;
        if (gameTabItem2 != null) {
            String str = gameTabItem2.a;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                this.l = str;
                if (Intrinsics.areEqual("all", str)) {
                    i = 1;
                } else {
                    i = 2;
                }
                this.k = i;
            }
            String str2 = gameTabItem2.b;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                this.n = str2;
            }
        }
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view3 = null;
        }
        this.p = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.oym);
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view4 = null;
        }
        this.q = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.rj6);
        View view5 = this.d;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view2 = view5;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.oyp);
        this.r = doubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(new C1EUQ() { // from class: X.1E31
                @Override // X.C1EUQ
                public final void onRefresh() {
                    LiveGameFragment liveGameFragment = this.LIZ;
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = liveGameFragment.r;
                    if (doubleBallSwipeRefreshLayout2 != null && doubleBallSwipeRefreshLayout2.c) {
                        liveGameFragment.uV(2);
                    }
                }
            });
        }
        ((RecyclerView) this.f5601t.getValue()).addItemDecoration((RecyclerView.ItemDecoration) this.w.getValue());
        ((RecyclerView) this.f5601t.getValue()).addOnScrollListener(this.v);
        ((RecyclerView) this.f5601t.getValue()).setAdapter((RecyclerView.Adapter) this.s.getValue());
        ((RecyclerView) this.f5601t.getValue()).setLayoutManager((RecyclerView.LayoutManager) this.u.getValue());
        C2279001E2d c2279001E2dXV = xV();
        C951570alE c951570alE = c2279001E2dXV.e;
        KProperty<?>[] kPropertyArr = C2279001E2d.h;
        Disposable disposableLJIIJ = RxUtilKt.LJIIJ(((InterfaceC1162204Zt) c951570alE.LIZ(c2279001E2dXV, kPropertyArr[0])).onValueChanged(), "LiveGameFragment", new ALambdaS933S0100000_49(this, 81));
        if (disposableLJIIJ != null) {
            this.c.add(disposableLJIIJ);
        }
        C2279001E2d c2279001E2dXV2 = xV();
        Disposable disposableLJIIJ2 = RxUtilKt.LJIIJ(((InterfaceC1162204Zt) c2279001E2dXV2.f.LIZ(c2279001E2dXV2, kPropertyArr[1])).onValueChanged(), "LiveGameFragment", new ALambdaS933S0100000_49(this, 82));
        if (disposableLJIIJ2 != null) {
            this.c.add(disposableLJIIJ2);
        }
        if (getUserVisibleHint()) {
            uV(1);
            this.f = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f17, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
