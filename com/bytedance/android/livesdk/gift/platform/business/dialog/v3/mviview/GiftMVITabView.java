package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1148580fsz;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1644670sn8;
import X.C1646760sqV;
import X.C1654580t37;
import X.C20936016pX;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21109117cM;
import X.C21111217ch;
import X.C21198317qk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1479650oUy;
import X.InterfaceC1643320skx;
import X.InterfaceC20867216eR;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import Y.ACListenerS42S0200000_30;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CleanTabShowRange;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchConfigData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnTabItemVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowProbExpireToastEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowProbTipsEffect;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GiftMVITabView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftTabViewState, GiftAction> {
    public final ViewGroup LJIIL;
    public final DataCenter LJIILIIL;
    public final Lazy LJIILJJIL;
    public View LJIILL;
    public ImageView LJIILLIIL;
    public View LJIIZILJ;
    public Disposable LJIJ;
    public IntRange LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Disposable disposable = this.LJIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIJ = null;
    }

    public final RecyclerView LJIJJ() {
        return (RecyclerView) this.LJIILJJIL.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3825;
        }
        if (C1646760sqV.LIZLLL()) {
            return R.layout.__res_0x7f0d3824;
        }
        return R.layout.__res_0x7f0d3823;
    }

    public final boolean LJIJJLI() {
        if (PadConfigUtils.LIZJ()) {
            return true;
        }
        Boolean bool = (Boolean) this.LJIILIIL.get("data_is_portrait", (String) Boolean.TRUE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LJIJI() {
        if (((Boolean) this.LJJIFFI.getValue()).booleanValue()) {
            return ((Boolean) this.LJJI.getValue()).booleanValue();
        }
        return GiftUtilsKt.LJIILIIL(LJIJJLI(), null);
    }

    public final void LJIL() {
        IntRange intRange;
        LinearLayoutManager linearLayoutManager;
        if (!this.LJIJJLI) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = LJIJJ().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            intRange = new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition());
        } else {
            intRange = new IntRange(-1, -1);
        }
        if (!Intrinsics.areEqual(intRange, this.LJIJI)) {
            this.LJIJI = intRange;
            LJIILJJIL(new OnTabItemVisibleChanged(intRange));
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        View view;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Observable observableObserveOn;
        GiftContext giftContextLIZIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        LJIILL(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIZILJ(), new View.OnClickListener() { // from class: X.04eq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1192904eq.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1192904eq viewOnClickListenerC1192904eq, View view2) {
                String simpleName;
                viewOnClickListenerC1192904eq.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1192904eq.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVITabView$initView$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVITabView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.b5m);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j12);
        this.LJIILLIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j13);
        if (((Boolean) this.LJJ.getValue()).booleanValue()) {
            View view2 = this.LJIILL;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.LJIILL;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS43S0100000_6(this, 260));
            }
        } else {
            View view4 = this.LJIILL;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        LJIJJ().setHorizontalFadingEdgeEnabled(true);
        LJIJJ().setFadingEdgeLength(C1621630sBy.LIZJ(40.0f));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.yyb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hp0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        if ((!LJIJJLI() || GiftUtilsKt.LJIILLIIL()) && (view = this.LJIIZILJ) != null) {
            view.setVisibility(8);
        }
        Disposable disposableSubscribe = null;
        if (!LJIJJLI()) {
            UIUtils.setViewVisibility(null, 8);
            UIUtils.setViewVisibility(null, 8);
        }
        if (((Boolean) this.LJIL.getValue()).booleanValue() && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.b2.LIZ(giftContextLIZIZ, GiftContext.p2[75])) != null) {
            final int iIntValue = ((Number) interfaceC1162304Zu.getValue()).intValue();
            TimonTransmit.android_view_View_post(LJIIZILJ(), new Runnable() { // from class: X.1023
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ(iIntValue);
                }
            });
        }
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) giftContextLIZIZ2.b2.LIZ(giftContextLIZIZ2, GiftContext.p2[75])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 7), 4));
        }
        this.LJIJ = disposableSubscribe;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(39);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GiftTabViewState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(40);
        ALambdaS969S0100000_32 aLambdaS969S0100000_32 = new ALambdaS969S0100000_32(this, 30);
        RecyclerView recyclerViewLJIJJ = LJIJJ();
        Intrinsics.checkNotNullExpressionValue(recyclerViewLJIJJ, "<get-recyclerView>(...)");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS969S0100000_32, recyclerViewLJIJJ, new ALambdaS916S0100000_32(this, 317));
    }

    public final void LJJ(int i) {
        if (C1646760sqV.LIZLLL() && this.LJIIL.getWidth() > 0) {
            C1654580t37.LIZ(LJIIZILJ(), this.LJIIL.getWidth() - C1621630sBy.LIZJ(i));
            if (!this.LJIJJ) {
                this.LJIJJ = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LJIIZILJ().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10Em
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        GiftMVITabView giftMVITabView = this.a;
                        giftMVITabView.LJIJJLI = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(giftMVITabView.LJIIZILJ().getViewTreeObserver(), this);
                        this.a.LJIL();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowProbTipsEffect) {
            C21198317qk.LIZ(R.string.__res_0x7f11a4bd, 0);
            return true;
        }
        if (e instanceof ShowProbExpireToastEffect) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.LJII, R.string.__res_0x7f11a3f6, 0, false, false, 16, (Object) null);
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_property_overdue_remind_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        if (!(e instanceof CleanTabShowRange)) {
            return false;
        }
        this.LJIJI = new IntRange(-1, -1);
        return true;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftTabViewState state = (GiftTabViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118117do<GiftTabViewState, GiftTabItem> giftTabItemList = state.getGiftTabItemList();
        if (c21111217ch.LIZJ.LIZ(giftTabItemList) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftTabItemList);
            if (!((Collection) r3).isEmpty()) {
                LJIJJ().setVisibility(0);
            } else {
                LJIJJ().setVisibility(8);
            }
        }
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType = state.getTabType();
        Object objLIZ = c21111217ch.LIZJ.LIZ(tabType);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(tabType);
            IGiftPage iGiftPageLLZL = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLZL(((Number) objLIZ).intValue());
            if (iGiftPageLLZL != null) {
                if (!GiftUtilsKt.LJIIJ(iGiftPageLLZL) && LJIJJLI() && !GiftUtilsKt.LJIILLIIL()) {
                    View view = this.LJIIZILJ;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                } else {
                    View view2 = this.LJIIZILJ;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }
        }
        InterfaceC21118517ds<GiftTabViewState, Integer> selectPosition = state.getSelectPosition();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(selectPosition);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(selectPosition);
            int iIntValue = ((Number) objLIZ2).intValue();
            if (iIntValue >= 0) {
                RecyclerView.LayoutManager layoutManager = LJIJJ().getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    layoutManager.smoothScrollToPosition(LJIJJ(), new RecyclerView.State(), iIntValue);
                }
            }
        }
        InterfaceC21118517ds<GiftTabViewState, Integer> marginEdgeWidth = state.getMarginEdgeWidth();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(marginEdgeWidth);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(marginEdgeWidth);
            int iIntValue2 = ((Number) objLIZ3).intValue();
            if (C1646760sqV.LIZLLL()) {
                LJJ(iIntValue2);
            }
        }
        InterfaceC21118517ds<GiftTabViewState, GiftSearchConfigData> giftSearchConfig = state.getGiftSearchConfig();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(giftSearchConfig);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftSearchConfig);
            GiftSearchConfigData giftSearchConfigData = (GiftSearchConfigData) objLIZ4;
            if (((Boolean) this.LJJ.getValue()).booleanValue()) {
                if (!giftSearchConfigData.isNormalSearch() && !TextUtils.isEmpty(giftSearchConfigData.getSchema()) && giftSearchConfigData.getIcon() != null) {
                    ImageUtil.LJ(this.LJIILLIIL, giftSearchConfigData.getIcon(), 0);
                    View view3 = this.LJIILL;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS42S0200000_30(this, giftSearchConfigData, 12));
                        return;
                    }
                    return;
                }
                if (giftSearchConfigData.isNormalSearch() && giftSearchConfigData.getIcon() != null) {
                    ImageUtil.LJ(this.LJIILLIIL, giftSearchConfigData.getIcon(), 0);
                    return;
                }
                View view4 = this.LJIILL;
                if (view4 == null) {
                    return;
                }
                view4.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVITabView(Context context, ViewGroup parentView, DataCenter dataCenter) {
        super(context, parentView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIL = parentView;
        this.LJIILIIL = dataCenter;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, context, 22));
        this.LJIJI = new IntRange(-1, -1);
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(129));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 137));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 66));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(128));
    }
}
