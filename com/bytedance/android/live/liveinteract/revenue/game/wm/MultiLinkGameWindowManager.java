package com.bytedance.android.live.liveinteract.revenue.game.wm;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0C3A;
import X.C0C7H;
import X.C0C8C;
import X.C0CCV;
import X.C0CFM;
import X.C0CHL;
import X.C0CHZ;
import X.C0CI6;
import X.C0QFO;
import X.C0QFP;
import X.C1465660o8P;
import X.C307660Buz;
import X.C307980BvV;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311230C1u;
import X.C311770C3w;
import X.C315230CHe;
import X.C651620PaP;
import X.C651630PaQ;
import X.C652640Pc3;
import X.C658620Plh;
import X.C659270Pmk;
import X.C663860Pu9;
import X.C663870PuA;
import X.C664550PvG;
import X.C665030Pw2;
import X.C665680Px5;
import X.C666250Py0;
import X.C666520PyR;
import X.C666830Pyw;
import X.C667800Q1f;
import X.C668640Q4l;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1466950oAU;
import X.InterfaceC1698806eF;
import X.InterfaceC307540Bun;
import X.InterfaceC639450Ovs;
import X.InterfaceC644810PAu;
import X.InterfaceC651700PaX;
import X.InterfaceC658630Pli;
import X.InterfaceC659280Pml;
import X.InterfaceC665780PxF;
import X.InterfaceC668580Q4f;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Path;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonLinkSeatWindowView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.LinkMicGameWindowHelper;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import com.bytedance.android.live.liveinteract.revenue.game.mic.MicSeatStatusAnchorController;
import com.bytedance.android.live.liveinteract.revenue.game.mic.MicSeatStatusGuestController;
import com.bytedance.android.live.liveinteract.revenue.game.wm.MultiLinkGameWindowManager;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog.CrossRoomLinkmicOperationDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkGameWindowManager extends CommonMultiLinkWindowManager {
    public long H0;
    public boolean L0;
    public final C0CHL S;
    public boolean T;
    public String U;
    public InterfaceC658630Pli V;
    public final CompositeDisposable W;

    /* renamed from: X, reason: collision with root package name */
    public ViewGroup f5960X;

    /* renamed from: Y, reason: collision with root package name */
    public final C658620Plh f5961Y;
    public final C665680Px5 Z;

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJ() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final List<LinkerHeadRenderInfo> getHeadPointList() {
        return super.getHeadPointList();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void E() {
        InterfaceC307540Bun store;
        ALogger.i("MultiLinkGameWindowManager", "sendPlayViewActionAfterUpdateFullMode");
        C651630PaQ.f.getClass();
        LinkMicGameWidget linkMicGameWidgetLIZIZ = C651620PaP.LIZIZ();
        if (linkMicGameWidgetLIZIZ != null && (store = linkMicGameWidgetLIZIZ.getStore()) != null) {
            store.LJLLLL(C663870PuA.LIZIZ, new C663860Pu9(this));
        }
        LJIJJLI();
        LJL();
    }

    public final void LJL() {
        ALogger.i("MultiLinkGameWindowManager", "registerCrossRoomSilence");
        RxUtilKt.LIZIZ(this.S.LJI.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 279), 122)), this.W);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final WindowListHelper LJJLIIIJILLIZJL() {
        int size;
        IRoom value;
        List<C666830Pyw> listLJIIIIZZ = this.c.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = this.c.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        return new LinkMicGameWindowHelper(value, this.w, this.c, c666250Py0, this.e, this.S);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void end() {
        ViewGroup viewGroup;
        InterfaceC307540Bun store;
        super.end();
        C651630PaQ.f.getClass();
        LinkMicGameWidget linkMicGameWidgetLIZIZ = C651620PaP.LIZIZ();
        if (linkMicGameWidgetLIZIZ != null && (store = linkMicGameWidgetLIZIZ.getStore()) != null) {
            store.LJZI(C663870PuA.LIZIZ);
        }
        this.W.clear();
        InterfaceC658630Pli interfaceC658630Pli = this.V;
        if (interfaceC658630Pli != null) {
            interfaceC658630Pli.onDestroy();
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.setMFirstVHShadowViewChange(null);
        }
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            C0C7H.LJIIJ().LJIIIZ(this.f5961Y);
        }
        C0CHL c0chl = this.S;
        if (c0chl != null) {
            c0chl.LIZIZ.N().clear();
        }
        C1465660o8P c1465660o8P = C1465660o8P.LIZIZ;
        if (!c1465660o8P.LJI() && (viewGroup = this.f5960X) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new FrameLayout.LayoutParams(-1, -1));
        }
        c1465660o8P.LJII(this.Z);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIL(List<? extends AbstractC664820Pvh> windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        super.LJJIL(windowList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void onSeiUpdated(SeiAppData seiAppData) {
        super.onSeiUpdated(seiAppData);
        InterfaceC658630Pli interfaceC658630Pli = this.V;
        if (interfaceC658630Pli != null) {
            interfaceC658630Pli.onSeiUpdated(seiAppData);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJ(boolean z) {
        if (System.currentTimeMillis() - this.H0 < 1000) {
            return;
        }
        this.H0 = System.currentTimeMillis();
        InterfaceC658630Pli interfaceC658630Pli = this.V;
        if (interfaceC658630Pli != null) {
            interfaceC658630Pli.LJJ(z);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLIL(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (C311770C3w.LIZIZ(itemData.LJIIJ.LIZ)) {
            super.LJJLIL(itemData);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void A(final View view) {
        ViewGroup value;
        CommonLinkSeatWindowView commonLinkSeatWindowView;
        final ConstraintLayout singleSurfaceViewContainer;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl1;
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162704ZyAl1 = c0qfpLIZ.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.f5960X = value;
        if (value != null) {
            if (view != null && (commonLinkSeatWindowView = (CommonLinkSeatWindowView) this.f5922m) != null && (singleSurfaceViewContainer = commonLinkSeatWindowView.getSingleSurfaceViewContainer()) != null) {
                TimonTransmit.android_view_View_post(singleSurfaceViewContainer, new Runnable() { // from class: X.0Pwu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup;
                        View view2;
                        MultiLinkGameWindowManager multiLinkGameWindowManager = this.a;
                        final ViewGroup viewGroup2 = multiLinkGameWindowManager.f5960X;
                        if (viewGroup2 != null) {
                            ConstraintLayout constraintLayout = singleSurfaceViewContainer;
                            View view3 = view;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(constraintLayout, iArr);
                            int i = iArr[1];
                            int[] iArr2 = new int[2];
                            Object parent = constraintLayout.getParent();
                            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
                            }
                            int i2 = i - iArr2[1];
                            int width = constraintLayout.getWidth();
                            int height = constraintLayout.getHeight();
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
                            layoutParams.topMargin = i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("addAnchorPreview#  targetView rect: ");
                            sb.append(i2);
                            sb.append(", ");
                            sb.append(width);
                            sb.append(", ");
                            sb.append(height);
                            sb.append(", index: ");
                            sb.append(viewGroup2.indexOfChild(view3));
                            ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb));
                            if (viewGroup2.indexOfChild(view3) == -1) {
                                ViewParent parent2 = view3.getParent();
                                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view3);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new FrameLayout.LayoutParams(-1, -1));
                                viewGroup2.addView(view3, 0);
                            }
                            AbstractC665900PxR abstractC665900PxR = multiLinkGameWindowManager.f5922m;
                            if (abstractC665900PxR != null) {
                                abstractC665900PxR.setMFirstVHShadowViewChange(new InterfaceC665740PxB() { // from class: X.0Pwy
                                    @Override // X.InterfaceC665740PxB
                                    public final void LIZ(int i3, int i4, int i5, int i6, int i7, int i8) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("addAnchorPreview#  onSizeChanged rect: parentLeft: ");
                                        sb2.append(i3);
                                        sb2.append(", parentTop: ");
                                        sb2.append(i4);
                                        sb2.append(", left: ");
                                        sb2.append(i5);
                                        sb2.append(", top: ");
                                        sb2.append(i6);
                                        sb2.append(", width: ");
                                        sb2.append(i7);
                                        sb2.append(", height: ");
                                        sb2.append(i8);
                                        ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb2));
                                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i7, i8);
                                        layoutParams2.leftMargin = i3 + i5;
                                        layoutParams2.topMargin = i4 + i6;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
                                    }
                                });
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        super.A(view);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLIIJ(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (!C311770C3w.LIZIZ(itemData.LJIIJ.LIZ) && ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !C0C7H.LJIIJ().LJIIL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CrossRoomLinkmicOperationDialog(this.a, itemData.LJIIJ.LIZ, false));
        } else {
            super.LJJLIIJ(itemData);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.InterfaceC1891990zE2
    public final boolean M2(int i) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        if (this.T) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper == null || (behaviorSubject = windowListHelper.LJ) == null || (value = behaviorSubject.getValue()) == null || (abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.getOrNull(value, i)) == null || !abstractC664820Pvh.LJIIIZ) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.InterfaceC1891990zE2
    public final boolean Qb(int i) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        if (this.T) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper == null || (behaviorSubject = windowListHelper.LJ) == null || (value = behaviorSubject.getValue()) == null || (abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.getOrNull(value, i)) == null || !abstractC664820Pvh.LJIIIZ) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager
    public final void LJJZZIII(final List<? extends AbstractC664820Pvh> windowList) {
        final ViewGroup viewGroupLJII;
        InterfaceC1162204Zt<Boolean> clearScreen;
        InterfaceC644810PAu interfaceC644810PAu;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        if (this.f5960X == null) {
            super.LJJZZIII(windowList);
            return;
        }
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = C1465660o8P.LIZIZ.LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (interfaceC644810PAu = (InterfaceC644810PAu) interfaceC651700PaXLJIILJJIL.getService(InterfaceC644810PAu.class)) != null) {
            viewGroupLJII = interfaceC644810PAu.LJII();
        } else {
            viewGroupLJII = null;
        }
        if (!(viewGroupLJII instanceof C667800Q1f)) {
            return;
        }
        if (this.c.LJIJJ() != 7 && this.c.LJIJJ() != 15) {
            ((C667800Q1f) viewGroupLJII).setMClipPath(null);
            return;
        }
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && clearScreen.getValue().booleanValue()) {
            ((C667800Q1f) viewGroupLJII).setMClipPath(null);
        } else {
            TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0Pwt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C664550PvG c664550PvG;
                    int iLJIJ;
                    int i;
                    Path path;
                    Path path2 = new Path();
                    List<AbstractC664820Pvh> list = windowList;
                    MultiLinkGameWindowManager multiLinkGameWindowManager = this;
                    for (AbstractC664820Pvh abstractC664820Pvh : list) {
                        if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                            if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType())) && (iLJIJ = multiLinkGameWindowManager.LJIJ(iLinkPlayerInfoBridge.getInteractId())) != 0) {
                                C667060PzJ c667060PzJ = multiLinkGameWindowManager.c.LJIILL;
                                int i2 = 0;
                                if (c667060PzJ != null) {
                                    C0CFS c0cfs = c667060PzJ.LIZJ;
                                    int i3 = c0cfs.LIZ;
                                    if (i3 <= 0) {
                                        i3 = 0;
                                    }
                                    int i4 = c0cfs.LIZIZ;
                                    if (i4 > 0) {
                                        i2 = i4;
                                    }
                                    i = i2;
                                    i2 = i3;
                                } else {
                                    i = 0;
                                }
                                C0Q7C c0q7c = multiLinkGameWindowManager.l;
                                if (c0q7c == null || (path = c0q7c.LIZIZ(iLJIJ, -i2, -i)) == null) {
                                    path = new Path();
                                }
                                path2.addPath(path);
                            }
                        }
                    }
                    ((C667800Q1f) viewGroupLJII).setMClipPath(path2);
                }
            });
        }
    }

    public final void LJLIIL(boolean z) {
        C659270Pmk c659270Pmk;
        Object objFindViewHolderForAdapterPosition;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateXplayRunningState: ");
        sb.append(z);
        ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb));
        if (!C309430Bxq.LJJI() && (c659270Pmk = this.r) != null) {
            C665030Pw2 action = C665030Pw2.LIZIZ;
            Boolean boolValueOf = Boolean.valueOf(z);
            Intrinsics.checkNotNullParameter(action, "action");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do layer action action:");
            sb2.append(action);
            sb2.append(" position:");
            sb2.append(0);
            ALogger.i("EffectCollect", StringBuilderCache.release(sb2));
            RecyclerView recyclerView = c659270Pmk.LIZ;
            if (recyclerView != null) {
                objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            } else {
                objFindViewHolderForAdapterPosition = null;
            }
            if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIJ(0, action, boolValueOf);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r2.LJIIIZ != false) goto L27;
     */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.InterfaceC1891990zE2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.liveinteract.utils.EPointF Ud(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.T
            if (r0 == 0) goto L52
            com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper r0 = r5.q
            r4 = 0
            if (r0 == 0) goto L4d
            io.reactivex.subjects.BehaviorSubject<java.util.List<X.0Pvh>> r0 = r0.LJ
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4d
            java.util.Iterator r3 = r0.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.0Pvh r1 = (X.AbstractC664820Pvh) r1
            boolean r0 = r1 instanceof X.C664550PvG
            if (r0 == 0) goto L1e
            X.0PvG r1 = (X.C664550PvG) r1
            X.0CI6 r0 = r1.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r0.getIdString()
        L3f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L1e
        L45:
            X.0Pvh r2 = (X.AbstractC664820Pvh) r2
            if (r2 == 0) goto L4d
            boolean r0 = r2.LJIIIZ
            if (r0 != 0) goto L52
        L4d:
            return r4
        L4e:
            r0 = r4
            goto L3f
        L50:
            r2 = r4
            goto L45
        L52:
            com.bytedance.android.live.liveinteract.utils.EPointF r0 = super.Ud(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.wm.MultiLinkGameWindowManager.Ud(java.lang.String):com.bytedance.android.live.liveinteract.utils.EPointF");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ILinkRoomFightUpdateContent linkerCrossRoomUpdateContentExt;
        IRoomLinkerContentBridge iRoomLinkerContentBridge;
        Integer numValueOf;
        super.onMessage(iMessage);
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getMType() == 41 && (linkerCrossRoomUpdateContentExt = iLinkerMessageBridge.getLinkerCrossRoomUpdateContentExt()) != null) {
                Map<Long, IRoomLinkerContentBridge> linkerContentMap = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
                if (linkerContentMap != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<Long, IRoomLinkerContentBridge> entry : linkerContentMap.entrySet()) {
                        if (entry.getKey().longValue() == linkerCrossRoomUpdateContentExt.getToRoomId()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(linkedHashMap);
                    if (entryLIZIZ != null && (iRoomLinkerContentBridge = (IRoomLinkerContentBridge) entryLIZIZ.getValue()) != null && (numValueOf = Integer.valueOf(iRoomLinkerContentBridge.getRoomLinkSilenceStatus())) != null && numValueOf.intValue() == 1) {
                        ToastUtil.centerToast(R.string.__res_0x7f119ba2);
                        return;
                    }
                }
                ToastUtil.centerToast(R.string.__res_0x7f119ba5);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJIJJ(boolean z, boolean z2) {
        super.LJIJJ(z, z2);
        if (z) {
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZ() == null) {
                return;
            }
        }
        LJL();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final /* bridge */ /* synthetic */ void K(InterfaceC665780PxF interfaceC665780PxF, Boolean bool, String str) {
        LJJJLIIL(interfaceC665780PxF, bool.booleanValue(), str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJLIIL(InterfaceC665780PxF interfaceC665780PxF, boolean z, String str) {
        String strLIZIZ;
        int size;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("布局配置化WM-update, VideoTalkLayoutConfig: ");
        sb.append(LJIIJJI());
        sb.append(", LinkWindowLayoutConfig: ");
        if (interfaceC665780PxF != null) {
            strLIZIZ = interfaceC665780PxF.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb));
        if (interfaceC665780PxF != null && (interfaceC665780PxF instanceof LinkWindowLayoutConfig)) {
            LinkWindowLayoutConfig linkWindowLayoutConfig = (LinkWindowLayoutConfig) interfaceC665780PxF;
            Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "<set-?>");
            this.c = linkWindowLayoutConfig;
            List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig.LJIIIIZZ();
            int size2 = 0;
            if (listLJIIIIZZ != null) {
                size = listLJIIIIZZ.size();
            } else {
                size = 0;
            }
            List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig.LJIIJJI();
            if (listLJIIJJI != null) {
                size2 = listLJIIJJI.size();
            }
            C666250Py0 c666250Py0 = new C666250Py0(size + size2);
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null) {
                windowListHelper.LJJIFFI(c666250Py0, linkWindowLayoutConfig);
            }
            boolean z2 = this.L0;
            int iLJIIIIZZ = LJIIIIZZ();
            int iLJII = LJII();
            LIZLLL(iLJIIIIZZ, iLJII, true);
            if (z2) {
                LJJIJIL(iLJIIIIZZ, iLJII, true);
            }
            AbstractC665900PxR abstractC665900PxR = this.f5922m;
            if (abstractC665900PxR != null) {
                abstractC665900PxR.d2(linkWindowLayoutConfig, LJIIIIZZ(), LJII());
            }
            LJIILLIIL();
            WindowListHelper windowListHelper2 = this.q;
            if (windowListHelper2 != null && (behaviorSubject = windowListHelper2.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                for (AbstractC664820Pvh abstractC664820Pvh : value) {
                    if (abstractC664820Pvh instanceof C664550PvG) {
                        C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                        C0CI6 c0ci6 = c664550PvG.LJIIJ;
                        if (c0ci6 != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, C307660Buz.LIZJ())) {
                            C315230CHe c315230CHe = C0C3A.LIZ;
                            boolean zLIZ = C0C3A.LIZ(c664550PvG.LJIIJ, null);
                            AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
                            if (abstractC665900PxR2 != null) {
                                abstractC665900PxR2.t0(c664550PvG, zLIZ);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0060  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(kotlin.Pair r4, kotlin.Pair r5, boolean r6) {
        /*
            r3 = this;
            java.lang.String r0 = "livePlayerVideoSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "livePlayerLayoutSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start isFromFastMode="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MultiLinkGameWindowManager"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            super.v(r4, r5, r6)
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 50
            r1.<init>(r3, r0)
            java.lang.String r0 = "is_mic_seat_fold"
            X.C311230C1u.LIZLLL(r0, r1)
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 51
            r1.<init>(r3, r0)
            java.lang.String r0 = "visible_guest_uid"
            X.C311230C1u.LIZLLL(r0, r1)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            java.lang.Boolean r1 = r0.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L53
            X.0C7H r1 = X.C0C7H.LJIIJ()
            X.0Plh r0 = r3.f5961Y
            r1.LJI(r0)
        L53:
            if (r6 == 0) goto L60
            X.0PaP r0 = X.C651630PaQ.f
            r0.getClass()
            com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget r0 = X.C651620PaP.LIZIZ()
            if (r0 == 0) goto L7b
        L60:
            X.0PaP r0 = X.C651630PaQ.f
            r0.getClass()
            com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget r0 = X.C651620PaP.LIZIZ()
            if (r0 == 0) goto L7b
            X.0Bun r2 = r0.getStore()
            if (r2 == 0) goto L7b
            X.0PuA r1 = X.C663870PuA.LIZIZ
            X.0Pu9 r0 = new X.0Pu9
            r0.<init>(r3)
            r2.LJLLLL(r1, r0)
        L7b:
            X.0Pv6 r2 = r3.f5925O
            X.0CHL r1 = r3.S
            r2.getClass()
            java.lang.String r0 = "linkMicGameDataMergeCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJFF = r1
            X.0o8P r1 = X.C1465660o8P.LIZIZ
            X.0Px5 r0 = r3.Z
            r1.LJIIIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.wm.MultiLinkGameWindowManager.v(kotlin.Pair, kotlin.Pair, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Plh] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Px5] */
    public MultiLinkGameWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig initLayoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, C0CHL linkMicGameDataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        boolean z;
        super(context, containerView, initLayoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(initLayoutConfig, "initLayoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(linkMicGameDataMergeCenter, "linkMicGameDataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        this.U = "";
        this.W = new CompositeDisposable();
        this.f5961Y = new InterfaceC1698806eF() { // from class: X.0Plh
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                if (C0C7H.LJIIJ().LJIIL() && !(this.a.V instanceof MicSeatStatusGuestController)) {
                    ALogger.i("MultiLinkGameWindowManager", "mLinkPlayStateObserver, isOnline: true");
                    InterfaceC658630Pli interfaceC658630Pli = this.a.V;
                    if (interfaceC658630Pli != null) {
                        interfaceC658630Pli.onDestroy();
                    }
                    this.a.V = new MicSeatStatusGuestController();
                    InterfaceC658630Pli interfaceC658630Pli2 = this.a.V;
                    if (interfaceC658630Pli2 != null) {
                        interfaceC658630Pli2.onCreate();
                    }
                }
                if (!C0C7H.LJIIJ().LJIIL() && !(this.a.V instanceof C652640Pc3)) {
                    ALogger.i("MultiLinkGameWindowManager", "mLinkPlayStateObserver, isOnline: false");
                    InterfaceC658630Pli interfaceC658630Pli3 = this.a.V;
                    if (interfaceC658630Pli3 != null) {
                        interfaceC658630Pli3.onDestroy();
                    }
                    this.a.V = new C652640Pc3();
                    InterfaceC658630Pli interfaceC658630Pli4 = this.a.V;
                    if (interfaceC658630Pli4 != null) {
                        interfaceC658630Pli4.onCreate();
                    }
                }
            }
        };
        this.Z = new InterfaceC1466950oAU() { // from class: X.0Px5
            @Override // X.InterfaceC1466950oAU
            public final void LIZ(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                this.LIZ.LJLIIL(false);
            }

            @Override // X.InterfaceC1466950oAU
            public final void LIZLLL(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                this.LIZ.LJLIIL(true);
            }
        };
        this.L0 = true;
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            this.V = new MicSeatStatusAnchorController(context);
        } else if (C0C7H.LJIIJ().LJIIL()) {
            this.V = new MicSeatStatusGuestController();
        } else {
            this.V = new C652640Pc3();
        }
        InterfaceC658630Pli interfaceC658630Pli = this.V;
        if (interfaceC658630Pli != null) {
            interfaceC658630Pli.onCreate();
        }
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null && c307980BvV.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, isCurrentMicSeatStash: ");
        sb.append(this.T);
        ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb));
        if (this.T) {
            C666520PyR.LIZ(true, LJIIIIZZ(), LJII(), new InterfaceC668580Q4f() { // from class: X.0Pxk
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    ALogger.e("MultiLinkGameWindowManager", "init, loadLayoutConfig failed");
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, final C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("init, loadLayoutConfig success from ");
                    sb2.append(response.LIZIZ);
                    ALogger.i("MultiLinkGameWindowManager", StringBuilderCache.release(sb2));
                    final MultiLinkGameWindowManager multiLinkGameWindowManager = this.LIZ;
                    MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Pxx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            multiLinkGameWindowManager.LJJJLIIL(response.LIZ, false, "");
                        }
                    });
                }
            });
        }
        this.S = linkMicGameDataMergeCenter;
    }
}
