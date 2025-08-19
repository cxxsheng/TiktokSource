package X;

import Y.ACListenerS44S0200000_32;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftTabViewModel;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0stH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1648480stH extends LiveRecyclableWidget implements View.OnClickListener {
    public final C1647940ssP a;
    public RecyclerView b;
    public C1648470stG c;
    public TextView d;
    public HSImageView e;
    public View f;
    public View g;
    public View h;
    public View i;
    public TextView j;
    public TextView k;
    public final List<C1648620stV> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f3536m = new CompositeDisposable();
    public InterfaceC1648280ssx n;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3b7c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1644670sn8.LJ(this);
        InterfaceC1648280ssx interfaceC1648280ssx = this.n;
        if (interfaceC1648280ssx != null) {
            interfaceC1648280ssx.onUnload();
        }
        this.f3536m.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("gift_panel");
    }

    public final void Lg() {
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        boolean zIsLogin = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        HSImageView hSImageView = this.e;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        LiveImageUtils.LJIIJJI(this.e, R.drawable.__res_0x7f0867e6);
        if (availableDiamonds > 0 && zIsLogin) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(C439460H4z.LIZ(availableDiamonds));
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f061f50));
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setTextSize(1, 16.0f);
                return;
            }
            return;
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setText(C633220Olp.LIZ());
        }
        TextView textView5 = this.d;
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f061f50));
        }
        TextView textView6 = this.d;
        if (textView6 == null) {
            return;
        }
        textView6.setTextSize(1, 14.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1648480stH.onTabSelected():void");
    }

    public ViewOnClickListenerC1648480stH(C1647940ssP c1647940ssP) {
        this.a = c1647940ssP;
    }

    public final void Jg(InterfaceC1648120ssh interfaceC1648120ssh) {
        if (interfaceC1648120ssh == null) {
            return;
        }
        if ((interfaceC1648120ssh instanceof C1648600stT) || (interfaceC1648120ssh instanceof C1648610stU)) {
            onTabSelected();
        }
        if (interfaceC1648120ssh instanceof C1648570stQ) {
            onTabSelected();
        }
        if (interfaceC1648120ssh instanceof AbstractC1652650t00) {
            Lg();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1648480stH.class.getName());
            Ig(this, view);
        }
    }

    public final boolean Kg(C1640920sh5 c1640920sh5) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float f;
        View view = this.f;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        C1647940ssP c1647940ssP = this.a;
        boolean z3 = true;
        if (c1647940ssP != null && c1647940ssP.c) {
            z = true;
        } else {
            z = false;
        }
        if (GiftUtilsKt.LJIILIIL(z, c1640920sh5)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.j);
            arrayList.add(this.k);
            this.n = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).getCashExchangeDelegate(this.j, arrayList, this.k, new ALambdaS916S0100000_32(this, 439), 2, this.context);
            TextView textView = this.j;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
            }
            z2 = false;
        } else {
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(16.0f);
            }
            z2 = true;
        }
        View view2 = this.f;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            layoutParams2 = textView4.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        C1647940ssP c1647940ssP2 = this.a;
        if (c1647940ssP2 == null || !c1647940ssP2.c) {
            z3 = false;
        }
        if (GiftUtilsKt.LJIILIIL(z3, null)) {
            f = 8.0f;
        } else {
            f = 20.0f;
        }
        int iLIZJ = C1621630sBy.LIZJ(f);
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = iLIZJ;
        }
        TextView textView5 = this.d;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, marginLayoutParams2);
        }
        return z2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (RecyclerView) findViewById(R.id.zu6);
        this.d = (TextView) findViewById(R.id.vkm);
        this.e = (HSImageView) findViewById(R.id.d3u);
        this.f = findViewById(R.id.deq);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setHorizontalFadingEdgeEnabled(true);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setFadingEdgeLength(C1621630sBy.LIZJ(40.0f));
        }
        View viewFindViewById = findViewById(R.id.yyb);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.hp0);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.g = findViewById(R.id.vj1);
        this.h = findViewById(R.id.b5m);
        this.i = findViewById(R.id.cya);
        TextView textView = (TextView) findViewById(R.id.lp5);
        this.j = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119959, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        this.k = (TextView) findViewById(R.id.lp6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0stG] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws JSONException {
        Object objLJFF;
        Object objLJFF2;
        Object objLJFF3;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ2;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ3;
        View view;
        this.c = new RecyclerView.Adapter<C1648500stJ>() { // from class: X.0stG
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a.l).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i == 0) {
                    return 0;
                }
                if (i == getItemCount() - 1) {
                    return 2;
                }
                return 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                Object second;
                int iLJIIJ;
                C1648500stJ liveGiftTabViewHolder = (C1648500stJ) viewHolder;
                Intrinsics.checkNotNullParameter(liveGiftTabViewHolder, "liveGiftTabViewHolder");
                C1648620stV c1648620stV = (C1648620stV) ((ArrayList) this.a.l).get(i);
                if (c1648620stV == null) {
                    liveGiftTabViewHolder.getClass();
                    return;
                }
                liveGiftTabViewHolder.a.setGravity(48);
                liveGiftTabViewHolder.a.setText(c1648620stV.LIZ);
                Pair pair = (Pair) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_TAB_TEXT_COLOR, new Pair(Integer.valueOf(R.color.__res_0x7f061f94), Integer.valueOf(R.color.__res_0x7f0603d9)));
                GiftTabTextView giftTabTextView = liveGiftTabViewHolder.a;
                Resources resources = liveGiftTabViewHolder.b.context.getResources();
                if (c1648620stV.LIZJ) {
                    second = pair.getFirst();
                } else {
                    second = pair.getSecond();
                }
                giftTabTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, ((Number) second).intValue()));
                View view2 = liveGiftTabViewHolder.a.c;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                liveGiftTabViewHolder.a.setTextSize(14.0f);
                GiftTabTextView giftTabTextView2 = liveGiftTabViewHolder.a;
                Map<Integer, Integer> map = C1646480sq3.LIZ;
                giftTabTextView2.setIsNeedSort(Boolean.valueOf(C1646480sq3.LIZLLL(c1648620stV.LIZIZ)));
                GiftTabTextView giftTabTextView3 = liveGiftTabViewHolder.a;
                if (c1648620stV.LIZJ) {
                    iLJIIJ = C1648520stL.LJIIJ(c1648620stV.LIZIZ);
                } else {
                    iLJIIJ = 0;
                }
                giftTabTextView3.setStatus(iLJIIJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveGiftTabViewHolder.itemView, new ACListenerS44S0200000_32(c1648620stV, liveGiftTabViewHolder.b, 3));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                ViewGroup.LayoutParams layoutParams;
                ConstraintLayout.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewInflate = LayoutInflater.from(this.a.context).inflate(R.layout.__res_0x7f0d3c23, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j19);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    boolean z = true;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                LLLLIL(layoutParams2, C1621630sBy.LIZJ(50.0f), C1621630sBy.LIZJ(25.0f));
                            }
                        } else {
                            LLLLIL(layoutParams2, C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f));
                        }
                    } else {
                        int iLIZJ = C1621630sBy.LIZJ(16.0f);
                        int iLIZJ2 = C1621630sBy.LIZJ(12.0f);
                        C1647940ssP c1647940ssP = this.a.a;
                        if (c1647940ssP == null || !c1647940ssP.c) {
                            z = false;
                        }
                        if (GiftUtilsKt.LJIILIIL(z, null)) {
                            iLIZJ = iLIZJ2;
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iLIZJ;
                        layoutParams2.setMarginStart(iLIZJ);
                        LLLLIL(layoutParams2, C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
                this.a.getClass();
                viewInflate.setVisibility(0);
                ViewOnClickListenerC1648480stH viewOnClickListenerC1648480stH = this.a;
                Intrinsics.checkNotNull(viewInflate);
                return new C1648500stJ(viewOnClickListenerC1648480stH, viewInflate);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLLLIL(androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r3, int r4, int r5) {
                /*
                    r2 = this;
                    X.0stH r0 = r2.a
                    X.0ssP r0 = r0.a
                    if (r0 == 0) goto L19
                    boolean r0 = r0.c
                    r1 = 1
                    if (r0 != r1) goto L19
                Lb:
                    r0 = 0
                    boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIILIIL(r1, r0)
                    if (r0 == 0) goto L13
                    r4 = r5
                L13:
                    r3.rightMargin = r4
                    r3.setMarginEnd(r4)
                    return
                L19:
                    r1 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1648470stG.LLLLIL(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, int, int):void");
            }
        };
        RecyclerView recyclerView = this.b;
        boolean z = false;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(16);
            recyclerView.setAdapter(this.c);
            recyclerView.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        }
        View view2 = this.contentView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04et
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1193204et.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1193204et viewOnClickListenerC1193204et, View view3) {
                    String simpleName;
                    viewOnClickListenerC1193204et.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1193204et.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.v2.FormatGiftBottomWidget$onLoad$2", "com_bytedance_android_livesdk_gift_platform_format_panel_view_v2_FormatGiftBottomWidget$onLoad$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (!((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue() && (view = this.h) != null) {
            view.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            C1638160scd.LIZLLL(recyclerView2);
        }
        Lg();
        AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(this, 42);
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftListViewModel.class);
        } else {
            objLJFF = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel = (AbsGiftStateMachineViewModel) objLJFF;
        if (absGiftStateMachineViewModel != null && (interfaceC1648120sshLIZIZ3 = absGiftStateMachineViewModel.LIZIZ(this, aObjectS169S0100000_32)) != null) {
            aObjectS169S0100000_32.onChanged(interfaceC1648120sshLIZIZ3);
        }
        AObjectS169S0100000_32 aObjectS169S0100000_322 = new AObjectS169S0100000_32(this, 43);
        FormatGiftPanelScope formatGiftPanelScope2 = C1649130suK.LIZ;
        if (formatGiftPanelScope2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(formatGiftPanelScope2, FormatGiftTabViewModel.class);
        } else {
            objLJFF2 = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel2 = (AbsGiftStateMachineViewModel) objLJFF2;
        if (absGiftStateMachineViewModel2 != null && (interfaceC1648120sshLIZIZ2 = absGiftStateMachineViewModel2.LIZIZ(this, aObjectS169S0100000_322)) != null) {
            aObjectS169S0100000_322.onChanged(interfaceC1648120sshLIZIZ2);
        }
        AObjectS169S0100000_32 aObjectS169S0100000_323 = new AObjectS169S0100000_32(this, 44);
        FormatGiftPanelScope formatGiftPanelScope3 = C1649130suK.LIZ;
        if (formatGiftPanelScope3 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF3 = ScopeManager.LJFF(formatGiftPanelScope3, C1648380st7.class);
        } else {
            objLJFF3 = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel3 = (AbsGiftStateMachineViewModel) objLJFF3;
        if (absGiftStateMachineViewModel3 != null && (interfaceC1648120sshLIZIZ = absGiftStateMachineViewModel3.LIZIZ(this, aObjectS169S0100000_323)) != null) {
            aObjectS169S0100000_323.onChanged(interfaceC1648120sshLIZIZ);
        }
        CompositeDisposable compositeDisposable = this.f3536m;
        Observable<Long> observableObserveWallet = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableObserveWallet.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 441), 243), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(146), 243)));
        View view3 = this.f;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this);
        }
        View view4 = this.i;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: X.0LbB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC550180LbB.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(ViewOnClickListenerC550180LbB viewOnClickListenerC550180LbB, View view5) {
                    String simpleName;
                    viewOnClickListenerC550180LbB.getClass();
                    C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC550180LbB.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.v2.FormatGiftBottomWidget$onLoad$6", "com_bytedance_android_livesdk_gift_platform_format_panel_view_v2_FormatGiftBottomWidget$onLoad$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        isScreenPortrait();
        View view5 = this.h;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        if (this.j != null && this.k != null) {
            C1647940ssP c1647940ssP = this.a;
            if (c1647940ssP != null && c1647940ssP.c) {
                z = true;
            }
            if (GiftUtilsKt.LJIIL(z) == 2 && Kg(null)) {
                this.f3536m.add(((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 440), 243), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(145), 243)));
            }
        }
    }

    public static void Ig(ViewOnClickListenerC1648480stH viewOnClickListenerC1648480stH, View v) {
        viewOnClickListenerC1648480stH.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.deq) {
            C1644670sn8.LJFF(new C1648410stA(null, true));
            C1645650soi.LJJJJL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1648480stH.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.v2.FormatGiftBottomWidget", "com_bytedance_android_livesdk_gift_platform_format_panel_view_v2_FormatGiftBottomWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
