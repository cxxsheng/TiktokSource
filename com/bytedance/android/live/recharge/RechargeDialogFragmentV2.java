package com.bytedance.android.live.recharge;

import X.AbstractC21156117jw;
import X.C06SV;
import X.C1139804Rd;
import X.C1148780ftJ;
import X.C1414240mnT;
import X.C1427630n94;
import X.C1481450oXs;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1641770siS;
import X.C1645230so2;
import X.C175I;
import X.C17O1;
import X.C17QG;
import X.C17QH;
import X.C1803306v6;
import X.C183P;
import X.C21066017Pb;
import X.C21066117Pc;
import X.C21105217bj;
import X.C21143417ht;
import X.C21143617hv;
import X.C21143817hx;
import X.C21144217i1;
import X.C21145917iI;
import X.C21146617iP;
import X.C21146917iS;
import X.C21149717iu;
import X.C21149917iw;
import X.C21150017ix;
import X.C21150717j4;
import X.C21154917jk;
import X.C21155117jm;
import X.C21155217jn;
import X.C21155417jp;
import X.C21156417jz;
import X.C21157217k7;
import X.C21157417k9;
import X.C21160317kc;
import X.C21163017l3;
import X.C21170717mI;
import X.C21173217mh;
import X.C21175917n8;
import X.C21234017wV;
import X.C274780Aj3;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1640640sgd;
import X.InterfaceC1642330sjM;
import X.InterfaceC1647280srL;
import X.InterfaceC21149817iv;
import X.InterfaceC21151817jF;
import X.InterfaceC21154317je;
import X.InterfaceC21154717ji;
import X.InterfaceC21155917ju;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS1S0100100_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.recharge.utils.RechargeMonitorService;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public final class RechargeDialogFragmentV2 extends LiveDialogFragment {
    public C21157217k7 dialogContext;
    public C21155217jn entranceParams;
    public boolean isPanelShowReported;
    public Context mContext;
    public InterfaceC21151817jF mRechargeListener;
    public View mRootView;
    public Observer<Long> pkObserver;
    public RechargePanelScope rechargePanelScope;
    public C21143417ht session;
    public static final C21154917jk Companion = new Object() { // from class: X.17jk
    };
    public static final int PER_LINE_HEIGHT = C1621630sBy.LIZJ(76.0f);
    public static final int PAGER_MARGIN_BOTTOM_50 = C1621630sBy.LIZJ(50.0f);
    public final CompositeDisposable subscriptions = new CompositeDisposable();
    public final Lazy isPadABOn$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(327));

    @Deprecated(message = "use dialogContext instead")
    public static /* synthetic */ void getMDialogContext$annotations() {
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "recharge_panel";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/recharge/RechargeDialogFragmentV2";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RechargeDialogFragmentV2";
    }

    private final void dismissSilent() {
        setOnDismissListener(null);
        dismissAllowingStateLoss();
    }

    private final C21157217k7 getMDialogContext() {
        C21157217k7 c21157217k7 = this.dialogContext;
        Intrinsics.checkNotNull(c21157217k7);
        return c21157217k7;
    }

    private final void registerEvents() {
        registerRxBus(C1414240mnT.class);
    }

    private final String getChargeReason() {
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null) {
            return c21155217jn.LIZIZ;
        }
        return null;
    }

    private final String getChargeScene() {
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null) {
            return c21155217jn.LJII;
        }
        return null;
    }

    private final long getGiftId() {
        C21150017ix c21150017ix;
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null && (c21150017ix = c21155217jn.LJIIIZ) != null) {
            return c21150017ix.LJ;
        }
        return 0L;
    }

    private final long getGiftPrice() {
        C21150017ix c21150017ix;
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null && (c21150017ix = c21155217jn.LJIIIZ) != null) {
            return c21150017ix.LIZLLL;
        }
        return 0L;
    }

    private final String getGiftSendType() {
        C21150017ix c21150017ix;
        String str;
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn == null || (c21150017ix = c21155217jn.LJIIIZ) == null || (str = c21150017ix.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    private final long getLackMoney() {
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null) {
            return c21155217jn.LIZLLL;
        }
        return 0L;
    }

    private final long getPayMoney() {
        C21150017ix c21150017ix;
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn != null && (c21150017ix = c21155217jn.LJIIIZ) != null) {
            return c21150017ix.LIZJ;
        }
        return 0L;
    }

    private final boolean isPadABOn() {
        return ((Boolean) this.isPadABOn$delegate.getValue()).booleanValue();
    }

    public static final boolean isPadABOn_delegate$lambda$0() {
        return ((C17O1) C658270Pl8.LIZ(C17O1.class)).S10();
    }

    private final String generateSessionId() {
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserId);
        sb.append(jCurrentTimeMillis);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (!getMDialogContext().v) {
            getMDialogContext().B.onNext(Boolean.TRUE);
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.isPanelShowReported) {
            C21143417ht value = getMDialogContext().gl1().getValue();
            if (value != null) {
                C21143617hv c21143617hv = C21143817hx.LIZ;
                value.LIZJ(C21143817hx.LIZIZ);
            }
            this.isPanelShowReported = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dispatchRechargeResultExport() {
        InterfaceC21151817jF interfaceC21151817jF = this.mRechargeListener;
        if (interfaceC21151817jF == null) {
            return;
        }
        Order value = getMDialogContext().cl1().getValue();
        if (value != null) {
            Object result = value.getResult();
            int iLJIIIIZZ = value.getDeal().LJIIIIZZ();
            long jLongValue = ((Number) getMDialogContext().f.LJIILJJIL.c).longValue();
            int i = C21173217mh.LIZ[((Order.State) value.getState().LIZIZ).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (result instanceof C21170717mI) {
                        interfaceC21151817jF.LIZIZ(-1, iLJIIIIZZ, jLongValue);
                        return;
                    }
                    return;
                } else {
                    if (!(result instanceof C21170717mI)) {
                        return;
                    }
                    interfaceC21151817jF.LIZIZ(0, iLJIIIIZZ, jLongValue);
                    return;
                }
            }
            if (!(result instanceof C21170717mI)) {
                return;
            }
            interfaceC21151817jF.LIZIZ(1, iLJIIIIZZ, jLongValue + iLJIIIIZZ);
            return;
        }
        interfaceC21151817jF.LIZIZ(-1, 0, ((Number) getMDialogContext().f.LJIILJJIL.c).longValue());
    }

    private final void reportLeaveEvent() {
        String str;
        AbstractC21156117jw abstractC21156117jw = getMDialogContext().f4438m;
        if (abstractC21156117jw == null) {
            abstractC21156117jw = new AbstractC21156117jw() { // from class: X.17jl
                public static final String LIZJ = "";
                public static final String LIZLLL = "";

                @Override // X.AbstractC21156117jw
                public final long LIZIZ() {
                    return 0L;
                }

                @Override // X.AbstractC21156117jw
                public final int LJ() {
                    return 0;
                }

                @Override // X.AbstractC21156117jw
                public final long LJI() {
                    return 0L;
                }

                @Override // X.AbstractC21156117jw
                public final int LJII() {
                    return 0;
                }

                @Override // X.AbstractC21156117jw
                public final String LIZLLL() {
                    return LIZJ;
                }

                @Override // X.AbstractC21156117jw
                public final String LJFF() {
                    return LIZLLL;
                }
            };
        }
        int iLJ = abstractC21156117jw.LJ() + abstractC21156117jw.LJII();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IPanelExtraInfo iPanelExtraInfoLIZJ = C21175917n8.LIZJ(abstractC21156117jw);
        if (iPanelExtraInfoLIZJ != null && iPanelExtraInfoLIZJ.getCouponInfo() != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_recharge_vou", str);
        C21155417jp.LJFF("livesdk_recharge_leave", String.valueOf(iLJ), "official", String.valueOf(abstractC21156117jw.LJI()), linkedHashMap, getMDialogContext().n);
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_RECHARGE_PANEL_CLOSE, MapsKt__MapsKt.emptyMap());
    }

    private final void subscribeEvent() {
        RxUtilKt.LIZIZ(getMDialogContext().j.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 390), 713)), getMDialogContext().b);
        RxUtilKt.LIZIZ(getMDialogContext().k.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 391), 696)), getMDialogContext().b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C21150717j4.LIZ = false;
        if (this.dialogContext != null) {
            reportLeaveEvent();
            dispatchRechargeResultExport();
        }
        RechargePanelScope rechargePanelScope = this.rechargePanelScope;
        if (rechargePanelScope != null && C21234017wV.LIZIZ(rechargePanelScope)) {
            C21234017wV.LIZJ(rechargePanelScope);
        }
        this.subscriptions.clear();
        this.mRechargeListener = null;
        Observer<Long> observer = this.pkObserver;
        if (observer != null) {
            InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
            if (pkService != null) {
                pkService.LIZJ(observer);
            }
            C175I multiAnchorService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getMultiAnchorService();
            if (multiAnchorService != null) {
                multiAnchorService.LIZJ(observer);
            }
        }
    }

    private final void createContext() {
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 184));
        this.subscriptions.add(((C21157217k7) pairLIZ.getFirst()).b);
        this.subscriptions.add((Disposable) pairLIZ.getSecond());
        C21155117jm c21155117jm = C21157217k7.K;
        C21157217k7 mDialogContext = getMDialogContext();
        c21155117jm.getClass();
        Intrinsics.checkNotNullParameter(mDialogContext, "<this>");
        C183P.LIZLLL(C21157217k7.class, mDialogContext);
        getMDialogContext().c = isVertical();
        C21157217k7 mDialogContext2 = getMDialogContext();
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn == null) {
            c21155217jn = C21155217jn.LJIILL;
        }
        mDialogContext2.getClass();
        Intrinsics.checkNotNullParameter(c21155217jn, "<set-?>");
        mDialogContext2.n = c21155217jn;
        getMDialogContext().f4437J = new WeakReference<>(this.mContext);
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        ((InterfaceC21154317je) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21154317je.class))).LJJLIIIJLJLI(getMDialogContext().F);
        RechargeScope rechargeScopeLIZLLL = C1481450oXs.LIZ().LIZLLL();
        if (C21234017wV.LIZIZ(rechargeScopeLIZLLL) && rechargeScopeLIZLLL != null) {
            C21157417k9 panelContext = getMDialogContext().F;
            Intrinsics.checkNotNullParameter(panelContext, "panelContext");
            RechargePanelScope.__ScopeImpl __scopeimpl = new RechargePanelScope.__ScopeImpl(rechargeScopeLIZLLL);
            __scopeimpl.setPanelContext(panelContext);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
            getMDialogContext().el1().setValue(__scopeimpl);
            this.rechargePanelScope = __scopeimpl;
        }
    }

    private final void fetchDiamondList() {
        Observable<Long> observableTimer;
        Observable observableLJ;
        Disposable disposableSubscribe;
        C21157217k7 mDialogContext = getMDialogContext();
        long lackMoney = getLackMoney() * 10;
        C21155217jn entranceParams = this.entranceParams;
        if (entranceParams == null) {
            entranceParams = C21155217jn.LJIILL;
        }
        mDialogContext.getClass();
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        C21156417jz c21156417jz = mDialogContext.f;
        c21156417jz.getClass();
        c21156417jz.LJJJJ.onNext(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21145917iI c21145917iILIZLLL = C21160317kc.LIZLLL(C21163017l3.LIZIZ());
        C21144217i1 c21144217i1 = new C21144217i1(lackMoney, Entrance.Recharge, FetchFrom.RechargePanel);
        C21149917iw.LIZ(c21144217i1, entranceParams);
        RxUtilKt.LIZIZ(c21145917iILIZLLL.LJJLIIIJLLLLLLLZ(c21144217i1).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(c21156417jz, entranceParams, jCurrentTimeMillis, 14), 703), new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, c21156417jz, 15), 704)), c21156417jz.LIZ);
        if (C21146617iP.LIZJ().enableCacheWithStrategy() && C21146617iP.LIZJ().getDiamondWeakNetworkOptDelay() > 0 && (observableTimer = Observable.timer(C21146617iP.LIZJ().getDiamondWeakNetworkOptDelay(), TimeUnit.MILLISECONDS)) != null && (observableLJ = RxUtilKt.LJ(observableTimer)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21156417jz, 385), 706))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, c21156417jz.LIZ);
        }
    }

    private final void initNoPasswordEvents() {
        if (C21160317kc.LJFF(C21163017l3.LIZIZ()).LJJJLL(getMDialogContext().n)) {
            AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 119);
            this.pkObserver = aObjectS180S0100000_43;
            InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
            if (pkService != null) {
                pkService.LIZLLL(aObjectS180S0100000_43);
            }
            C175I multiAnchorService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getMultiAnchorService();
            if (multiAnchorService != null) {
                multiAnchorService.LIZLLL(aObjectS180S0100000_43);
            }
            getMDialogContext().w = true;
            InterfaceC21149817iv interfaceC21149817ivLJFF = C21160317kc.LJFF(C21163017l3.LIZIZ());
            getMDialogContext();
            interfaceC21149817ivLJFF.LJJJJLI();
            String scene = C21160317kc.LJFF(C21163017l3.LIZIZ()).LJJIIJ(getMDialogContext().n).getValue();
            C21155217jn params = getMDialogContext().n;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(params, "params");
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("no_password_scene", scene));
            C21155417jp.LIZIZ(mapHashMapOf, params, C17QG.class);
            C1148780ftJ.LIZLLL("livesdk_no_password_sign_info", mapHashMapOf, IRoom.class, C274780Aj3.class);
            C21066117Pc c21066117Pc = C21066017Pb.LIZ;
            C21066017Pb.LIZ(RechargeTraceStep.STEP_NO_PASSWORD_SIGN_INFO, mapHashMapOf);
            C21157217k7 mDialogContext = getMDialogContext();
            C21155217jn c21155217jn = mDialogContext.n;
            long j = c21155217jn.LIZLLL;
            long j2 = C21146917iS.LIZ.LIZIZ;
            RechargeBizScene bizScene = C21149717iu.LIZ(c21155217jn);
            C21156417jz c21156417jz = mDialogContext.f;
            if (j < j2) {
                j = j2;
            }
            c21156417jz.getClass();
            Intrinsics.checkNotNullParameter(bizScene, "bizScene");
            RxUtilKt.LIZIZ(C21160317kc.LJFF(C21163017l3.LIZIZ()).LJIIJJI(j, bizScene).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21156417jz, 381), 699), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21156417jz, 383), 700)), c21156417jz.LIZ);
        }
    }

    private final void adjustWindowParams() {
        Dialog dialog;
        Window window;
        int iLJJI;
        int iLJJII;
        int iLJJII2;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        Resources resources3;
        DisplayMetrics displayMetrics3;
        if (!isPadABOn() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            if (isVertical()) {
                if (((Boolean) C21146617iP.LJJIJ.getValue(null, C21146617iP.LIZ[30])).booleanValue()) {
                    window.setDimAmount(0.0f);
                }
                window.setGravity(80);
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                int iLJIL = 0;
                if (!isPadABOn()) {
                    Context context = getContext();
                    if (context == null) {
                        iLJJI = 0;
                    } else {
                        iLJJI = Math.min(C06SV.LIZIZ(context), C06SV.LIZJ(context));
                    }
                } else {
                    iLJJI = C1621630sBy.LJJI();
                }
                if (!isPadABOn()) {
                    Context context2 = getContext();
                    if (context2 != null) {
                        iLJIL = Math.max(C06SV.LIZIZ(context2), C06SV.LIZJ(context2));
                    }
                } else {
                    iLJIL = C1621630sBy.LJIL();
                }
                FragmentActivity activity = getActivity();
                if (activity != null && (resources3 = activity.getResources()) != null && (displayMetrics3 = resources3.getDisplayMetrics()) != null) {
                    iLJJI = displayMetrics3.widthPixels;
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (resources2 = activity2.getResources()) != null && (displayMetrics2 = resources2.getDisplayMetrics()) != null) {
                    iLJJII = displayMetrics2.heightPixels;
                } else {
                    iLJJII = iLJIL - C1621630sBy.LJJII();
                }
                if (iLJJI > iLJJII) {
                    iLJJI = iLJJII;
                }
                if (iLJJII < iLJJI) {
                    iLJJII = iLJJI;
                }
                attributes.width = iLJJI;
                attributes.height = iLJJII;
                window.setAttributes(attributes);
                View view = getView();
                if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null && (resources = activity3.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                        iLJJII2 = displayMetrics.heightPixels;
                    } else {
                        iLJJII2 = iLJIL - C1621630sBy.LJJII();
                    }
                    marginLayoutParams.height = iLJJII2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    return;
                }
                return;
            }
            int iLJIL2 = C1621630sBy.LJIL();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.gravity = 8388693;
            window.setLayout(iLJIL2, iLJIL2);
            window.setAttributes(attributes2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void fetchRechargeDataInfo() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.RechargeDialogFragmentV2.fetchRechargeDataInfo():void");
    }

    private final void setMDialogContext(C21157217k7 c21157217k7) {
        this.dialogContext = c21157217k7;
    }

    private final void loadWidget(Widget widget) {
        WidgetManager.of(this, getView()).load(R.id.vkd, widget);
    }

    public static final C21157217k7 createContext$lambda$14(RechargeDialogFragmentV2 rechargeDialogFragmentV2) {
        rechargeDialogFragmentV2.setMDialogContext(new C21157217k7());
        rechargeDialogFragmentV2.getMDialogContext().gl1().LIZLLL(rechargeDialogFragmentV2.session);
        return rechargeDialogFragmentV2.getMDialogContext();
    }

    private final <T> void registerRxBus(Class<T> cls) {
        this.subscriptions.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 380), 697)));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        adjustWindowParams();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RxBus.LIZJ().LIZ(new C1803306v6(false));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (FoldScreenUtils.LJFF() && ((Boolean) C21105217bj.LJFF.getValue(null, C21105217bj.LIZ[4])).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recharge panel adapt for fold screen, device : ");
            sb.append(FoldScreenUtils.LIZLLL());
            ALogger.i("RechargeDialogFragmentV2", StringBuilderCache.release(sb));
            adjustWindowParams();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zN9;
        boolean zLJJIIZI;
        int i;
        super.onCreate(bundle);
        C21155217jn c21155217jn = this.entranceParams;
        if (c21155217jn == null) {
            C1641770siS.LIZIZ(false, RechargeMonitorService.TTLIVE_RECHARGE_PAGE_ENTRANCE_PARAMS_LACK, new LinkedHashMap(), null);
            dismiss();
            return;
        }
        c21155217jn.LJIILIIL = generateSessionId();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            zN9 = interfaceC1640640sgd.n9();
        } else {
            zN9 = false;
        }
        if (zN9 && isPadABOn()) {
            zLJJIIZI = true;
        } else {
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                zLJJIIZI = interfaceC1642330sjM.LJJJJZI();
            } else {
                zLJJIIZI = C1621630sBy.LJJIIZI();
            }
        }
        setVertical(zLJJIIZI);
        if (isVertical()) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
        createContext();
        if (!isVertical()) {
            InterfaceC1640640sgd interfaceC1640640sgd2 = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
            RxBus.LIZJ().LIZ(new C1139804Rd("source_for_live_recharge", new C1645230so2(getChargeReason(), getChargeScene(), getGiftId(), getGiftPrice(), getPayMoney(), getLackMoney(), getGiftSendType(), ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds(), false)));
            C21155417jp.LJIIIZ(getMDialogContext().n);
            if (interfaceC1640640sgd2 != null) {
                interfaceC1640640sgd2.ye1();
            }
            VideoContext.getVideoContext(getContext()).exitFullScreen();
            dismissSilent();
        } else {
            setStyle(1, R.style.__res_0x7f120c47);
        }
        registerEvents();
        C21150717j4.LIZ = true;
        RxBus.LIZJ().LIZ(new C1803306v6(true));
        C1641770siS.LIZIZ(true, RechargeMonitorService.TTLIVE_CHARGE_PAGE_SHOW, MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mapOf(TuplesKt.to("event_module", "official"), TuplesKt.to("request_page", "live_detail"))), null);
        InterfaceC21155917ju interfaceC21155917ju = (InterfaceC21155917ju) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21155917ju.class);
        if (interfaceC21155917ju != null) {
            interfaceC21155917ju.wI(C17QG.class, new C17QH() { // from class: X.17QG
                public final boolean LIZ = C21046517Ho.LIZJ();
                public final long LIZIZ;

                {
                    long jLongValue;
                    Long lGc = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().Gc();
                    if (lGc != null) {
                        jLongValue = lGc.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    this.LIZIZ = jLongValue;
                }

                @Override // X.C17QH
                public final void LIZ(HashMap<String, String> extra, C21155217jn entranceParams) {
                    String str;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                    C21150117iy.LIZ(entranceParams, extra);
                    if (this.LIZ) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    extra.put("is_in_pk", str);
                    extra.put("pk_left_time", String.valueOf(this.LIZIZ));
                }
            });
        }
        C21155217jn params = getMDialogContext().n;
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        C21155417jp.LIZIZ(map, params, C17QG.class);
        C1148780ftJ.LIZLLL("livesdk_rd_recharge_panel_create", map, IRoom.class, C274780Aj3.class);
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_RECHARGE_PANEL_CREATE, map);
        if (C1427630n94.LIZ()) {
            C1481450oXs.LIZ().LJIIIZ().LJJIZ(this.mContext);
        }
    }

    public static final Unit subscribeEvent$lambda$6(RechargeDialogFragmentV2 rechargeDialogFragmentV2, Unit unit) {
        rechargeDialogFragmentV2.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit subscribeEvent$lambda$8(RechargeDialogFragmentV2 rechargeDialogFragmentV2, Unit unit) {
        rechargeDialogFragmentV2.fetchRechargeDataInfo();
        return Unit.INSTANCE;
    }

    public static final Unit registerRxBus$lambda$2(RechargeDialogFragmentV2 rechargeDialogFragmentV2, Object obj) {
        if (obj instanceof C1414240mnT) {
            rechargeDialogFragmentV2.dismissSilent();
        }
        return Unit.INSTANCE;
    }

    public static final void initNoPasswordEvents$lambda$10(RechargeDialogFragmentV2 rechargeDialogFragmentV2, Long l) {
        if (l.longValue() <= rechargeDialogFragmentV2.getMDialogContext().z) {
            C21157217k7 mDialogContext = rechargeDialogFragmentV2.getMDialogContext();
            Intrinsics.checkNotNull(l);
            mDialogContext.z = l.longValue();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initNoPasswordEvents();
        loadWidget(new RechargePanelWidgetComposite(getMDialogContext(), this.rechargePanelScope));
        fetchRechargeDataInfo();
        subscribeEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isPadABOn() && ((Boolean) C21146617iP.LJJIIJ.getValue(null, C21146617iP.LIZ[26])).booleanValue()) {
            i = R.layout.__res_0x7f0d3a7c;
        } else {
            i = R.layout.__res_0x7f0d3a80;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
