package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page;

import X.C0WTU;
import X.C1109904Fq;
import X.C120E;
import X.C1300004w7;
import X.C19619511ig;
import X.C19620011il;
import X.C19625611jf;
import X.C19634211l3;
import X.C19661211pP;
import X.C19676611rt;
import X.C19705111wU;
import X.C19706711wk;
import X.C19706911wm;
import X.C19707711wu;
import X.C19707911ww;
import X.C19708011wx;
import X.C19708211wz;
import X.C19708311x0;
import X.C19708811x5;
import X.C826900WPd;
import X.InterfaceC19711311xU;
import X.InterfaceC673990QPa;
import Y.ACListenerS76S0100000_39;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.common.model.GameBizType;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategySecondaryLabelAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameStrategyTabWidgetV4 extends BaseGameDetailTabWidget<C19708011wx> {
    public GamePromoteStrategyTabAdapterV2 i;
    public GameStrategySecondaryLabelAdapter j;
    public GamePromoteStrategyContentAdapterV2 k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public View f5499m;
    public NestedChildRecyclerView n;
    public View o;
    public RecyclerView p;
    public LoadingStatusView q;
    public ImageView r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public AppBarLayout f5500t;
    public PureWidget<C19708311x0> u;
    public final CompositeDisposable v;
    public final Lazy w;
    public boolean x;
    public boolean y;
    public long z;

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return super.getLayoutId();
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        View view = this.contentView;
        if (view != null) {
            return (NestedChildRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqg);
        }
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        return (View) this.w.getValue();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.k;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onResume();
        }
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        this.v.dispose();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.k;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onDestroy();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19708011wx c19708011wx = (C19708011wx) props();
        if (c19708011wx == null || (str = c19708011wx.LJIJ) == null) {
            return "tab_strategy";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19708011wx c19708011wx = (C19708011wx) props();
        if (c19708011wx == null || (str = c19708011wx.LJIJI) == null) {
            return "攻略";
        }
        return str;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final boolean isMergeMode() {
        return Intrinsics.areEqual(this.w.getValue().getClass(), FrameLayout.class);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.k;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onPause();
        }
        PureWidget<C19708311x0> pureWidget = this.u;
        if (pureWidget != null) {
            pureWidget.hide();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int Ch() {
        Integer num;
        C19708011wx c19708011wx = (C19708011wx) props();
        if (c19708011wx != null && (num = c19708011wx.LJIIZILJ) != null && num.intValue() == 1) {
            Rect rect = new Rect();
            ImageView imageView = this.r;
            if (imageView != null) {
                imageView.getGlobalVisibleRect(rect);
            }
            return (C0WTU.LIZIZ(this.context) - rect.top) - C826900WPd.LIZIZ(100.0f);
        }
        return C826900WPd.LIZIZ(250.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() throws Throwable {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        System.currentTimeMillis();
        sendIntent(new C19620011il("tab_strategy"));
        boolean z = true;
        if (this.x) {
            try {
                this.x = false;
                Dh();
                sendIntent(new C19707711wu(true, 2));
                String str = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJIILJJIL;
                if (str == null || (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("strategy_tab_control_msg")) == null || (strOptString = jSONObjectOptJSONObject.optString("tab_id")) == null) {
                    strOptString = "";
                }
                sendIntent(new C19708811x5(strOptString));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.pag.gam115", "ousvis2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (C19705111wU.LJFF.length() != 0) {
            z = false;
        }
        if (z) {
            C19705111wU.LJFF = "walkthrough_tab";
        }
        C19705111wU.LJFF = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Dh() throws Throwable {
        PureWidget pureWidget;
        RecyclerView recyclerView;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d13e7, (ViewGroup) view, true);
        this.contentView.setVisibility(0);
        C19706711wk c19706711wk = C19706711wk.LIZIZ;
        bindState(c19706711wk, new C19707911ww(0));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        connectStore(c19706711wk, null, GameStrategyTabWidgetKt.LIZ);
        connectStore(C19676611rt.LIZIZ, null, GameStrategyTabWidgetKt.LIZIZ);
        connectStore(C19625611jf.LIZ(), null, GameStrategyTabWidgetKt.LIZJ);
        if (this.q == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1109904Fq c1109904Fq = new C1109904Fq(context);
            c1109904Fq.setMsgText(C826900WPd.LJIIJ(R.string.__res_0x7f113581));
            c1109904Fq.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            C1300004w7 c1300004w7 = new C1300004w7(context2);
            TextView textView = c1300004w7.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            c1300004w7.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            this.q = new LoadingStatusView(this.context, null);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.mf2);
            if (viewGroup != null) {
                viewGroup.addView(this.q);
            }
            DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(this.context);
            LoadingStatusView loadingStatusView = this.q;
            if (loadingStatusView != null) {
                C19661211pP c19661211pPLIZ = C19661211pP.LIZ(this.context);
                c19661211pPLIZ.LIZLLL = c1300004w7;
                c19661211pPLIZ.LIZJ = c1109904Fq;
                c19661211pPLIZ.LIZIZ = douyinLoadingLayout;
                loadingStatusView.setBuilder(c19661211pPLIZ);
            }
            ViewGroup.LayoutParams layoutParams = douyinLoadingLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C826900WPd.LIZIZ(280.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(douyinLoadingLayout, layoutParams);
            }
        }
        this.n = (NestedChildRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqj);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqk);
        NestedChildRecyclerView nestedChildRecyclerView = this.n;
        if (nestedChildRecyclerView != null) {
            nestedChildRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sg
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    if (parent.getChildLayoutPosition(view2) == state.getItemCount() - 1) {
                        outRect.right = C826900WPd.LIZIZ(12.0f);
                    }
                }
            });
        }
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        GamePromoteStrategyTabAdapterV2 gamePromoteStrategyTabAdapterV2 = new GamePromoteStrategyTabAdapterV2(context3, new ArrayList(), "promote_detail");
        this.i = gamePromoteStrategyTabAdapterV2;
        gamePromoteStrategyTabAdapterV2.c = new ALambdaS976S0100000_39(this, 24);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        NestedChildRecyclerView nestedChildRecyclerView2 = this.n;
        if (nestedChildRecyclerView2 != null) {
            nestedChildRecyclerView2.setLayoutManager(linearLayoutManager);
        }
        NestedChildRecyclerView nestedChildRecyclerView3 = this.n;
        if (nestedChildRecyclerView3 != null) {
            nestedChildRecyclerView3.setAdapter(this.i);
        }
        this.p = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqi);
        Context context4 = this.context;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        GameStrategySecondaryLabelAdapter gameStrategySecondaryLabelAdapter = new GameStrategySecondaryLabelAdapter(context4, new ArrayList(), "off");
        this.j = gameStrategySecondaryLabelAdapter;
        gameStrategySecondaryLabelAdapter.f = new ALambdaS976S0100000_39(this, 25);
        RecyclerView recyclerView2 = this.p;
        if (recyclerView2 != null) {
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.context);
            linearLayoutManager2.setOrientation(0);
            recyclerView2.setLayoutManager(linearLayoutManager2);
        }
        RecyclerView recyclerView3 = this.p;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.j);
        }
        this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.i7w);
        PureWidget pureWidgetLLZLI = new C19708211wz().load(this, R.id.i7w).LLZLI();
        if (pureWidgetLLZLI != null) {
            pureWidgetLLZLI.hide();
            pureWidget = pureWidgetLLZLI;
        } else {
            pureWidget = null;
        }
        this.u = pureWidget;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cp_);
        this.r = imageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.r;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS76S0100000_39(this, 10));
        }
        this.f5500t = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pw);
        View view2 = this.contentView;
        if (view2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wqg);
        } else {
            recyclerView = null;
        }
        this.l = recyclerView;
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.wqh);
        }
        this.f5499m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sf
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    if (parent.getChildLayoutPosition(view4) != state.getItemCount() - 1) {
                        outRect.bottom = C826900WPd.LIZIZ(8.0f);
                    }
                }
            });
        }
        RecyclerView recyclerView5 = this.l;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS27S0100000_39(this, 13));
        }
        C19634211l3 c19634211l3 = C19634211l3.LIZIZ;
        C19619511ig c19619511ig = (C19619511ig) useConstant(c19634211l3);
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = new GamePromoteStrategyContentAdapterV2(context5, c19619511ig.LJIIJ, "promote_detail_walkthrough", new ArrayList(), obtainStore(), true, true, 16);
        this.k = gamePromoteStrategyContentAdapterV2;
        StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapterV2.p;
        strategyFeedPlayController.getClass();
        IFeedPlayerController iFeedPlayerController = strategyFeedPlayController.LIZJ;
        if (iFeedPlayerController != null) {
            iFeedPlayerController.setEnterMethod("strategy_card");
        }
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = this.k;
        if (gamePromoteStrategyContentAdapterV22 != null) {
            gamePromoteStrategyContentAdapterV22.q = new InterfaceC19711311xU() { // from class: X.11wn
                @Override // X.InterfaceC19711311xU
                public final void LIZ() {
                }

                @Override // X.InterfaceC19711311xU
                public final void LJFF(C19708111wy list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    this.LIZ.sendIntent(new C19707511ws(list));
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZLLL(int i) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    RecyclerView recyclerView6 = this.LIZ.l;
                    if (recyclerView6 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).k2();
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LJ(int i) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    RecyclerView recyclerView6 = this.LIZ.l;
                    if (recyclerView6 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                        GameStrategyTabWidgetV4 gameStrategyTabWidgetV4 = this.LIZ;
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).l2();
                        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV23 = gameStrategyTabWidgetV4.k;
                        if (gamePromoteStrategyContentAdapterV23 != null) {
                            gamePromoteStrategyContentAdapterV23.n = -1;
                        }
                    }
                    RecyclerView recyclerView7 = this.LIZ.l;
                    if (recyclerView7 != null) {
                        recyclerView7.scrollToPosition(i);
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZIZ(int i, long j) {
                    RecyclerView recyclerView6 = this.LIZ.l;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView6 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(i);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder) && viewHolderFindViewHolderForAdapterPosition != null) {
                        int i2 = GameStrategyVideoViewHolder.S;
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).m2(j, false);
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZJ(C19706811wl state, boolean z) {
                    int iIntValue;
                    long jLongValue;
                    long jLongValue2;
                    int iIntValue2;
                    long jLongValue3;
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (!z) {
                        return;
                    }
                    GameStrategyTabWidgetV4 gameStrategyTabWidgetV4 = this.LIZ;
                    String str = state.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    Integer num = state.LIZIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    Long l = state.LIZJ;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    Long l2 = state.LIZLLL;
                    if (l2 != null) {
                        jLongValue2 = l2.longValue();
                    } else {
                        jLongValue2 = -1;
                    }
                    Integer num2 = state.LJ;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Long l3 = state.LJFF;
                    if (l3 != null) {
                        jLongValue3 = l3.longValue();
                    } else {
                        jLongValue3 = -1;
                    }
                    gameStrategyTabWidgetV4.sendIntent(new C19705711wa(iIntValue, jLongValue, iIntValue2, jLongValue2, jLongValue3, str));
                }
            };
        }
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(this.context);
        linearLayoutManager3.setOrientation(1);
        RecyclerView recyclerView6 = this.l;
        if (recyclerView6 != null) {
            recyclerView6.setLayoutManager(linearLayoutManager3);
        }
        RecyclerView recyclerView7 = this.l;
        if (recyclerView7 != null) {
            recyclerView7.setAdapter(this.k);
        }
        RecyclerView recyclerView8 = this.l;
        if (recyclerView8 != null) {
            recyclerView8.addOnScrollListener(new ASListenerS27S0100000_39(this, 14));
        }
        C19619511ig c19619511ig2 = (C19619511ig) useConstant(c19634211l3);
        C19705111wU.LIZ = Integer.valueOf(c19619511ig2.LJIIJ);
        C19705111wU.LIZIZ = c19619511ig2.LJ;
        C19705111wU.LIZJ = c19619511ig2.LIZLLL;
        C19705111wU.LIZLLL = c19619511ig2.LIZ;
        C120E c120e = GameBizType.Companion;
        Integer numValueOf = Integer.valueOf(c19619511ig2.LJIJJLI);
        c120e.getClass();
        C120E.LIZ(numValueOf).toTrackString();
        RecyclerView recyclerView9 = this.l;
        if (recyclerView9 != null) {
            recyclerView9.setVisibility(0);
        }
        LoadingStatusView loadingStatusView2 = this.q;
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZ();
        }
        LoadingStatusView loadingStatusView3 = this.q;
        if (loadingStatusView3 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView3);
        }
        a1(new C19706911wm(obtainStore()), AFLambdaS397S0000000_39.get$arr$(187));
        this.y = true;
    }

    public GameStrategyTabWidgetV4(Function1<? super PureWidget<C19708011wx>, Unit> function1) {
        super(function1);
        this.v = new CompositeDisposable();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 153));
        this.x = true;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        C19708011wx props = (C19708011wx) interfaceC673990QPa;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        if (this.y) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIIIZ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 335));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LIZ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 120));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LIZIZ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 336));
            k2(props, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$7
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LIZLLL;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C19708011wx) obj).LIZLLL = (Boolean) obj2;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 337));
            k2(props, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$9
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LIZJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C19708011wx) obj).LIZJ = (Boolean) obj2;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 328));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJI;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 329));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJII;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 330));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$15
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIIIIZZ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 331));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$17
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIIJ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 118));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$19
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIIL;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 332));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$21
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIILIIL;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 333));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$23
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIILJJIL;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 119));
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4$onUpdate$25
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19708011wx) obj).LJIIZILJ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 334));
        }
    }
}
