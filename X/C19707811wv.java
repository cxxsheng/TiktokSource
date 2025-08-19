package X;

import X.C19708011wx;
import Y.ACListenerS76S0100000_39;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.graphics.Rect;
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
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategySecondaryLabelAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.11wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19707811wv extends BaseGameDetailTabWidget<C19708011wx> {
    public GamePromoteStrategyTabAdapter i;
    public GameStrategySecondaryLabelAdapter j;
    public GamePromoteStrategyContentAdapter k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public NestedChildRecyclerView f3997m;
    public RecyclerView n;
    public LoadingStatusView o;
    public ImageView p;
    public FrameLayout q;
    public AppBarLayout r;
    public PureWidget<C19708311x0> s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f3998t;
    public boolean u;
    public long v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13e6;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        View view = this.contentView;
        if (view != null) {
            return (NestedChildRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqg);
        }
        return null;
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

    public final void Dh() {
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LoadingStatusView loadingStatusView = this.o;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = this.o;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
        }
        LoadingStatusView loadingStatusView3 = this.o;
        if (loadingStatusView3 != null) {
            loadingStatusView3.LIZLLL();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        IFeedPlayerController iFeedPlayerController;
        super.onPause();
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter = this.k;
        if (gamePromoteStrategyContentAdapter != null && (iFeedPlayerController = gamePromoteStrategyContentAdapter.n.LIZJ) != null) {
            iFeedPlayerController.pause();
        }
        PureWidget<C19708311x0> pureWidget = this.s;
        if (pureWidget != null) {
            pureWidget.hide();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        IFeedPlayerController iFeedPlayerController;
        super.onResume();
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter = this.k;
        if (gamePromoteStrategyContentAdapter != null && (iFeedPlayerController = gamePromoteStrategyContentAdapter.n.LIZJ) != null) {
            iFeedPlayerController.resume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int Ch() {
        Integer num;
        C19708011wx c19708011wx = (C19708011wx) props();
        if (c19708011wx != null && (num = c19708011wx.LJIIZILJ) != null && num.intValue() == 1) {
            Rect rect = new Rect();
            ImageView imageView = this.p;
            if (imageView != null) {
                imageView.getGlobalVisibleRect(rect);
            }
            return (C0WTU.LIZIZ(this.context) - rect.top) - C826900WPd.LIZIZ(100.0f);
        }
        return C826900WPd.LIZIZ(250.0f);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        ILiveFloatViewService liveFloatViewService;
        super.onUnMount();
        this.f3998t.dispose();
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter = this.k;
        if (gamePromoteStrategyContentAdapter != null) {
            gamePromoteStrategyContentAdapter.h.dispose();
            StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapter.n;
            CompositeDisposable compositeDisposable = strategyFeedPlayController.LJFF;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            strategyFeedPlayController.LJFF = null;
            IFeedPlayerController iFeedPlayerController = strategyFeedPlayController.LIZJ;
            if (iFeedPlayerController != null) {
                iFeedPlayerController.onDestroy();
            }
            strategyFeedPlayController.LJIIJ.dispose();
            C19711011xR c19711011xR = gamePromoteStrategyContentAdapter.g;
            if (c19711011xR != null && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null) {
                liveFloatViewService.removeFloatViewStatusObserver(c19711011xR);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() {
        String strOptString;
        PureWidget pureWidget;
        if (this.u) {
            this.contentView.setVisibility(0);
            C19706711wk c19706711wk = C19706711wk.LIZIZ;
            bindState(c19706711wk, new C19707911ww(0));
            RecyclerView recyclerView = null;
            connectStore(c19706711wk, null, GameStrategyTabWidgetKt.LIZ);
            connectStore(C19676611rt.LIZIZ, null, GameStrategyTabWidgetKt.LIZIZ);
            connectStore(C19625611jf.LIZ(), null, GameStrategyTabWidgetKt.LIZJ);
            if (this.o == null) {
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
                this.o = new LoadingStatusView(this.context, null);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.mf2);
                if (viewGroup != null) {
                    viewGroup.addView(this.o);
                }
                LoadingStatusView loadingStatusView = this.o;
                if (loadingStatusView != null) {
                    C19661211pP c19661211pPLIZ = C19661211pP.LIZ(this.context);
                    c19661211pPLIZ.LIZLLL = c1300004w7;
                    c19661211pPLIZ.LIZJ = c1109904Fq;
                    c19661211pPLIZ.LIZIZ = new DouyinLoadingLayout(this.context);
                    loadingStatusView.setBuilder(c19661211pPLIZ);
                }
            }
            NestedChildRecyclerView nestedChildRecyclerView = (NestedChildRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqj);
            this.f3997m = nestedChildRecyclerView;
            if (nestedChildRecyclerView != null) {
                nestedChildRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Se
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        if (parent.getChildLayoutPosition(view) == state.getItemCount() - 1) {
                            outRect.right = C826900WPd.LIZIZ(12.0f);
                        }
                    }
                });
            }
            Context context3 = this.context;
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            GamePromoteStrategyTabAdapter gamePromoteStrategyTabAdapter = new GamePromoteStrategyTabAdapter(context3, new ArrayList(), "promote_detail_walkthrough");
            this.i = gamePromoteStrategyTabAdapter;
            gamePromoteStrategyTabAdapter.d = new ALambdaS976S0100000_39(this, 22);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
            linearLayoutManager.setOrientation(0);
            NestedChildRecyclerView nestedChildRecyclerView2 = this.f3997m;
            if (nestedChildRecyclerView2 != null) {
                nestedChildRecyclerView2.setLayoutManager(linearLayoutManager);
            }
            NestedChildRecyclerView nestedChildRecyclerView3 = this.f3997m;
            if (nestedChildRecyclerView3 != null) {
                nestedChildRecyclerView3.setAdapter(this.i);
            }
            this.n = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqi);
            Context context4 = this.context;
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            GameStrategySecondaryLabelAdapter gameStrategySecondaryLabelAdapter = new GameStrategySecondaryLabelAdapter(context4, new ArrayList(), "off");
            this.j = gameStrategySecondaryLabelAdapter;
            gameStrategySecondaryLabelAdapter.f = new ALambdaS976S0100000_39(this, 23);
            RecyclerView recyclerView2 = this.n;
            if (recyclerView2 != null) {
                LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.context);
                linearLayoutManager2.setOrientation(0);
                recyclerView2.setLayoutManager(linearLayoutManager2);
            }
            RecyclerView recyclerView3 = this.n;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(this.j);
            }
            this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.i7w);
            PureWidget pureWidgetLLZLI = new C19708211wz().load(this, R.id.i7w).LLZLI();
            if (pureWidgetLLZLI != null) {
                pureWidgetLLZLI.hide();
                pureWidget = pureWidgetLLZLI;
            } else {
                pureWidget = null;
            }
            this.s = pureWidget;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cp_);
            this.p = imageView;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS76S0100000_39(this, 9));
            }
            this.r = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pw);
            View view = this.contentView;
            if (view != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqg);
            }
            this.l = recyclerView;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS27S0100000_39(this, 11));
            }
            C19634211l3 c19634211l3 = C19634211l3.LIZIZ;
            C19619511ig c19619511ig = (C19619511ig) useConstant(c19634211l3);
            Context context5 = this.context;
            Intrinsics.checkNotNullExpressionValue(context5, "context");
            GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter = new GamePromoteStrategyContentAdapter(context5, c19619511ig.LJIIJ, new ArrayList(), obtainStore());
            this.k = gamePromoteStrategyContentAdapter;
            StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapter.n;
            strategyFeedPlayController.getClass();
            IFeedPlayerController iFeedPlayerController = strategyFeedPlayController.LIZJ;
            if (iFeedPlayerController != null) {
                iFeedPlayerController.setEnterMethod("strategy_card");
            }
            GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter2 = this.k;
            if (gamePromoteStrategyContentAdapter2 != null) {
                gamePromoteStrategyContentAdapter2.o = new InterfaceC19711511xW() { // from class: X.11wq
                    @Override // X.InterfaceC19711511xW
                    public final void LJFF(C19708111wy list) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        this.LIZ.sendIntent(new C19707511ws(list));
                    }

                    @Override // X.InterfaceC19711511xW
                    public final void LIZLLL(int i) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                        RecyclerView recyclerView4 = this.LIZ.l;
                        if (recyclerView4 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView4.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                            ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).k2();
                        }
                    }

                    @Override // X.InterfaceC19711511xW
                    public final void LJ(final int i) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                        RecyclerView recyclerView4 = this.LIZ.l;
                        if (recyclerView4 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView4.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                            C19707811wv c19707811wv = this.LIZ;
                            ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).l2();
                            GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter3 = c19707811wv.k;
                            if (gamePromoteStrategyContentAdapter3 != null) {
                                gamePromoteStrategyContentAdapter3.f5491m = -1;
                            }
                        }
                        final C19707811wv c19707811wv2 = this.LIZ;
                        RecyclerView recyclerView5 = c19707811wv2.l;
                        if (recyclerView5 != null) {
                            TimonTransmit.android_view_View_postDelayed(recyclerView5, new Runnable() { // from class: X.11wr
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclerView recyclerView6 = c19707811wv2.l;
                                    if (recyclerView6 != null) {
                                        recyclerView6.scrollToPosition(i);
                                    }
                                }
                            }, 500L);
                        }
                    }

                    @Override // X.InterfaceC19711511xW
                    public final void LIZJ(C19706811wl state) {
                        int iIntValue;
                        long jLongValue;
                        long jLongValue2;
                        int iIntValue2;
                        long jLongValue3;
                        Intrinsics.checkNotNullParameter(state, "state");
                        C19707811wv c19707811wv = this.LIZ;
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
                        c19707811wv.sendIntent(new C19705711wa(iIntValue, jLongValue, iIntValue2, jLongValue2, jLongValue3, str));
                    }

                    @Override // X.InterfaceC19711511xW
                    public final void LIZIZ(int i, long j) {
                        RecyclerView recyclerView4 = this.LIZ.l;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                        if (recyclerView4 != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView4.findViewHolderForAdapterPosition(i);
                        }
                        if ((viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder) && viewHolderFindViewHolderForAdapterPosition != null) {
                            int i2 = GameStrategyVideoViewHolder.S;
                            ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).m2(j, false);
                        }
                    }
                };
            }
            LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(this.context);
            linearLayoutManager3.setOrientation(1);
            RecyclerView recyclerView4 = this.l;
            if (recyclerView4 != null) {
                recyclerView4.setLayoutManager(linearLayoutManager3);
            }
            RecyclerView recyclerView5 = this.l;
            if (recyclerView5 != null) {
                recyclerView5.setAdapter(this.k);
            }
            RecyclerView recyclerView6 = this.l;
            if (recyclerView6 != null) {
                recyclerView6.addOnScrollListener(new ASListenerS27S0100000_39(this, 12));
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
            a1(new C19706911wm(obtainStore()), AFLambdaS397S0000000_39.get$arr$(187));
            Dh();
        }
        System.currentTimeMillis();
        sendIntent(new C19620011il("tab_strategy"));
        if (this.u) {
            this.u = false;
            sendIntent(new C19707711wu(true, 2));
            try {
                String str = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJIILJJIL;
                if (str != null) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("strategy_tab_control_msg");
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("tab_id")) == null) {
                        strOptString = "";
                    }
                    sendIntent(new C19708811x5(strOptString));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.pag.gam103", "ousvis2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (C19705111wU.LJFF.length() == 0) {
            C19705111wU.LJFF = "walkthrough_tab";
        }
        C19705111wU.LJFF = "";
    }

    public C19707811wv(Function1<? super PureWidget<C19708011wx>, Unit> function1) {
        super(function1);
        this.f3998t = new CompositeDisposable();
        this.u = true;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        C19708011wx props = (C19708011wx) interfaceC673990QPa;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 325));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 117));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 326));
        k2(props, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LIZLLL;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C19708011wx) obj).LIZLLL = (Boolean) obj2;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 327));
        k2(props, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$9
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LIZJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C19708011wx) obj).LIZJ = (Boolean) obj2;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 318));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 319));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 320));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIIIIZZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 321));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 115));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 322));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIILIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 323));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIILJJIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 116));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidget$onUpdate$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708011wx) obj).LJIIZILJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 324));
    }
}
