package com.bytedance.android.live.revlink.impl.multianchor.widget;

import X.AnonymousClass1702;
import X.C07VH;
import X.C0QFA;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C14OB;
import X.C15979067i;
import X.C170N;
import X.C170U;
import X.C17AI;
import X.C20864816e3;
import X.C20869216el;
import X.C20870416ex;
import X.C20878516gG;
import X.C20901916k2;
import X.C20939316q4;
import X.C20974616vl;
import X.C20974716vm;
import X.C20980816wl;
import X.C20980916wm;
import X.C20981016wn;
import X.C20986716xi;
import X.C20991216yR;
import X.C20994816z1;
import X.C20994916z2;
import X.C20995116z4;
import X.C20995216z5;
import X.C20995316z6;
import X.C20995516z8;
import X.C20995616z9;
import X.C20996116zE;
import X.C20996216zF;
import X.C210022170n;
import X.C21032317Cc;
import X.C21120917eG;
import X.C21223317um;
import X.C21234017wV;
import X.C967820bBR;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC1936107bQ;
import X.InterfaceC20862716di;
import X.InterfaceC20864116dw;
import X.InterfaceC20869316em;
import X.InterfaceC20883616h5;
import X.InterfaceC20888916hw;
import X.InterfaceC20894416ip;
import X.InterfaceC20895316iy;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20908316l4;
import X.InterfaceC20913016lp;
import X.InterfaceC20938716py;
import X.InterfaceC20996916zM;
import X.InterfaceC637280OsN;
import Y.AObjectS204S0200000_43;
import Y.AObjectS521S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.PkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorRecordLinkSimpleDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkMuteCheckDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.MultiOptFrameLayout;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAnchorScope;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAnchorScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCBizManagerService;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevLinkAnchorWidget extends LiveWidget {
    public final C20870416ex a;
    public final RevLinkInfraAnchorScope b;
    public final LinkScope c;
    public final InterfaceC1487320ohL d;
    public final InterfaceC20888916hw e;
    public final InterfaceC20896516jA f;
    public final InterfaceC20897816jN g;
    public final Function0<InterfaceC20938716py> h;
    public final Lazy i;
    public C20995116z4 j;
    public C20994816z1 k;
    public C170U l;

    /* renamed from: m, reason: collision with root package name */
    public C20995216z5 f6099m;
    public C20994916z2 n;
    public C20870416ex o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c78;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        C20974716vm c20974716vm;
        C20974616vl c20974616vlLIZ;
        super.onPause();
        C20995116z4 c20995116z4 = this.j;
        if (c20995116z4 != null && (c20974716vm = c20995116z4.LJIJI) != null && (c20974616vlLIZ = c20974716vm.LIZ()) != null) {
            c20974616vlLIZ.LJFF();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C20974716vm c20974716vm;
        C20974616vl c20974616vlLIZ;
        super.onResume();
        C20995116z4 c20995116z4 = this.j;
        if (c20995116z4 != null && (c20974716vm = c20995116z4.LJIJI) != null && (c20974616vlLIZ = c20974716vm.LIZ()) != null) {
            c20974616vlLIZ.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC20996916zM interfaceC20996916zM;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJLJLI;
        NextLiveData<C967820bBR> nextLiveDataYx0;
        super.onDestroy();
        C20995116z4 c20995116z4 = this.j;
        if (c20995116z4 != null) {
            C21223317um.LIZJ(4, "xuzr_log", "RevLinkAnchorFacade detach", null);
            c20995116z4.LJIJJ.clear();
            C20974716vm c20974716vm = c20995116z4.LJIJI;
            if (c20974716vm != null && (nextLiveDataYx0 = c20974716vm.Yx0()) != null) {
                nextLiveDataYx0.setValue(new C967820bBR(1, null));
            }
            RevLinkStreamInteractScope revLinkStreamInteractScope = c20995116z4.LJIJ;
            if (revLinkStreamInteractScope != null) {
                C20981016wn.LIZIZ(revLinkStreamInteractScope);
            }
            c20995116z4.LJIJ = null;
            C20974716vm c20974716vm2 = c20995116z4.LJIJI;
            if (c20974716vm2 != null && (anchorLinkUserCenterV2LJJLJLI = c20974716vm2.LJJLJLI()) != null) {
                anchorLinkUserCenterV2LJJLJLI.clear(false);
            }
            RevLinkInfraAnchorScope revLinkInfraAnchorScope = c20995116z4.LIZIZ;
            ScopeManager.LIZ.getClass();
            RTCAdvanceManagerService rTCAdvanceManagerService = (RTCAdvanceManagerService) ((C07VH) ScopeManager.LJFF(revLinkInfraAnchorScope, RTCAdvanceManagerService.class));
            if (rTCAdvanceManagerService != null) {
                Disposable disposable = rTCAdvanceManagerService.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                C21223317um.LIZJ(4, "RTCAdvanceManagerService", "resetStatus", null);
            }
            c20995116z4.LJIJI = null;
        }
        C20994816z1 c20994816z1 = this.k;
        if (c20994816z1 != null) {
            C21223317um.LIZJ(4, "FrameRenderImpl", "detach", null);
            c20994816z1.b.LJLILLLLZI(c20994816z1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c20994816z1.c);
            ((LinkedHashMap) c20994816z1.f).clear();
            for (C210022170n c210022170n : c20994816z1.i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c210022170n.LIZ, c210022170n.LIZLLL);
            }
            c20994816z1.i = CollectionsKt__CollectionsKt.emptyList();
            c20994816z1.h = CollectionsKt__CollectionsKt.emptyList();
            if (c20994816z1.k && (interfaceC20996916zM = c20994816z1.j) != null) {
                interfaceC20996916zM.LIZ(new C20996216zF(c20994816z1.d, new RectF(), new RectF(0.0f, 0.0f, 1.0f, 1.0f)));
            }
        }
        RTCBizManagerService rTCBizManagerService = (RTCBizManagerService) this.i.getValue();
        if (rTCBizManagerService != null && !C20864816e3.LIZ()) {
            C21223317um.LIZJ(4, "RTCBizManagerService", "on biz stop", null);
            ((LinkedHashMap) rTCBizManagerService.g).clear();
            rTCBizManagerService.f.Ic1().setValue(MapsKt__MapsKt.toMap(rTCBizManagerService.g));
        }
        C170U c170u = this.l;
        if (c170u != null) {
            CommonBottomDialog commonBottomDialog = c170u.LJ;
            if (commonBottomDialog != null && commonBottomDialog.isShowing()) {
                CommonBottomDialog commonBottomDialog2 = c170u.LJ;
                if (commonBottomDialog2 != null) {
                    commonBottomDialog2.dismiss();
                }
                c170u.LJ = null;
            }
            for (Map.Entry entry : ((LinkedHashMap) c170u.LJFF).entrySet()) {
                entry.getKey();
                Dialog dialog = (Dialog) entry.getValue();
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
            PkMuteCheckDialogFragment pkMuteCheckDialogFragment = c170u.LJII;
            if (pkMuteCheckDialogFragment != null && pkMuteCheckDialogFragment.isShowing()) {
                PkMuteCheckDialogFragment pkMuteCheckDialogFragment2 = c170u.LJII;
                if (pkMuteCheckDialogFragment2 != null) {
                    pkMuteCheckDialogFragment2.dismiss();
                }
                c170u.LJII = null;
            }
            MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog = c170u.LJIIJ;
            if (multiAnchorRecordLinkSimpleDialog != null && multiAnchorRecordLinkSimpleDialog.isShowing()) {
                MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog2 = c170u.LJIIJ;
                if (multiAnchorRecordLinkSimpleDialog2 != null) {
                    multiAnchorRecordLinkSimpleDialog2.dismiss();
                }
                c170u.LJIIJ = null;
            }
            LiveDialog liveDialog = c170u.LJIIIIZZ;
            if (liveDialog != null && liveDialog.isShowing()) {
                LiveDialog liveDialog2 = c170u.LJIIIIZZ;
                if (liveDialog2 != null) {
                    liveDialog2.dismiss();
                }
                c170u.LJIIIIZZ = null;
            }
            PkAnchorMicDialog pkAnchorMicDialog = c170u.LJI;
            if (pkAnchorMicDialog != null && pkAnchorMicDialog.isShowing()) {
                PkAnchorMicDialog pkAnchorMicDialog2 = c170u.LJI;
                if (pkAnchorMicDialog2 != null) {
                    pkAnchorMicDialog2.dismiss();
                }
                c170u.LJI = null;
            }
            ((LinkedHashMap) c170u.LJFF).clear();
            PkFeedbackDialog pkFeedbackDialog = c170u.LJIIIZ;
            if (pkFeedbackDialog != null && pkFeedbackDialog.isShowing()) {
                pkFeedbackDialog.dismiss();
            }
            c170u.LJIIIZ = null;
        }
        C20995216z5 c20995216z5 = this.f6099m;
        if (c20995216z5 != null) {
            C20995316z6 c20995316z6 = c20995216z5.LJI;
            c20995316z6.LJI = null;
            c20995316z6.LJII = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c20995316z6.LIZ);
            c20995216z5.LJIIIIZZ.LIZJ();
        }
        C20994916z2 c20994916z2 = this.n;
        if (c20994916z2 != null) {
            c20994916z2.LIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        MultiOptFrameLayout multiOptFrameLayout;
        FrameLayout frameLayout;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        FrameLayout frameLayout2;
        IRoom iRoom;
        FrameLayout frameLayout3;
        InterfaceC20996916zM c20995516z8;
        RevLinkCoreAnchorScope revLinkCoreAnchorScope;
        C20980816wl c20980816wl;
        RevLinkDomainAnchorScope revLinkDomainAnchorScope;
        super.onCreate();
        this.o = this.a;
        RTCBizManagerService rTCBizManagerService = (RTCBizManagerService) this.i.getValue();
        if (rTCBizManagerService != null) {
            C20870416ex launchParam = this.a;
            Intrinsics.checkNotNullParameter(launchParam, "launchParam");
            if (!C20864816e3.LIZ()) {
                C21223317um.LIZJ(4, "RTCBizManagerService", "on biz start", null);
                rTCBizManagerService.LJIILL(launchParam);
            }
        }
        View view = this.contentView;
        if (view != null && (multiOptFrameLayout = (MultiOptFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.roe)) != null) {
            AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
            anonymousClass1702.getClass();
            multiOptFrameLayout.setHasFixSize(((Boolean) AnonymousClass1702.LJFF.getValue(anonymousClass1702, AnonymousClass1702.LIZIZ[3])).booleanValue());
            View view2 = this.contentView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v69);
            }
            View view3 = this.contentView;
            if (view3 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v67);
            } else {
                frameLayout = null;
            }
            LynxCentralManager lynxCentralManager = new LynxCentralManager(multiOptFrameLayout, (C17AI) C1486800ogV.LIZ(C17AI.class));
            LinkScope linkScope = this.c;
            ScopeManager scopeManager = ScopeManager.LIZ;
            scopeManager.getClass();
            InterfaceC20901816k1 interfaceC20901816k1 = (InterfaceC20901816k1) ScopeManager.LJFF(linkScope, InterfaceC20901816k1.class);
            if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
                String str = this.a.LIZIZ;
                Function0<InterfaceC20938716py> function0 = this.h;
                if (frameLayout != null) {
                    C20994816z1 c20994816z1 = new C20994816z1(function0, c20991216yRLJLJLJ, frameLayout, str, new AObjectS521S0100000_43(this, 203));
                    this.k = c20994816z1;
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C170U c170u = new C170U(context, this.dataCenter, this.d.getRoomContext().getRoom().getValue(), new RevLinkAnchorWidget$onCreate$dialogLaunchService$1(this));
                    this.l = c170u;
                    enableSubWidgetManager();
                    View view4 = this.contentView;
                    if (view4 != null && (frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.v6__res_0x7f0a9109)) != null) {
                        Context context2 = this.context;
                        Intrinsics.checkNotNullExpressionValue(context2, "context");
                        C20994916z2 c20994916z2 = new C20994916z2(context2, frameLayout2);
                        this.n = c20994916z2;
                        IRoom value = this.d.getRoomContext().getRoom().getValue();
                        if (value instanceof IRoom) {
                            iRoom = value;
                        } else {
                            iRoom = null;
                        }
                        View view5 = this.contentView;
                        if (view5 != null && (frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.v68)) != null) {
                            Context context3 = this.context;
                            Intrinsics.checkNotNullExpressionValue(context3, "context");
                            DataCenter dataCenter = this.dataCenter;
                            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                            WidgetManager subWidgetManager = this.subWidgetManager;
                            Intrinsics.checkNotNullExpressionValue(subWidgetManager, "subWidgetManager");
                            C20995216z5 c20995216z5 = new C20995216z5(context3, iRoom, dataCenter, frameLayout3, c20994916z2, subWidgetManager, multiOptFrameLayout);
                            this.f6099m = c20995216z5;
                            C21120917eG c21120917eG = new C21120917eG(this);
                            C20870416ex c20870416ex = this.a;
                            RevLinkInfraAnchorScope revLinkInfraAnchorScope = this.b;
                            LinkScope linkScope2 = this.c;
                            InterfaceC1487320ohL interfaceC1487320ohL = this.d;
                            InterfaceC20888916hw interfaceC20888916hw = this.e;
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1641590siA interfaceC1641590siA = (InterfaceC1641590siA) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641590siA.class);
                            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                            Intrinsics.checkNotNull(interfaceC1936107bQLIZ);
                            InterfaceC1628390sMs interfaceC1628390sMs = (InterfaceC1628390sMs) C1486680ogJ.LIZIZ(interfaceC1936107bQLIZ, InterfaceC1628390sMs.class);
                            InterfaceC20896516jA interfaceC20896516jA = this.f;
                            InterfaceC20897816jN interfaceC20897816jN = this.g;
                            Function0<InterfaceC20938716py> function02 = this.h;
                            String strLIZJ = C20986716xi.LIZJ();
                            if (strLIZJ == null) {
                                strLIZJ = "";
                            }
                            InterfaceC20869316em.d2.getClass();
                            C20995116z4 c20995116z4 = new C20995116z4(c20870416ex, revLinkInfraAnchorScope, linkScope2, interfaceC1487320ohL, lynxCentralManager, interfaceC20888916hw, interfaceC1641590siA, interfaceC1628390sMs, interfaceC20896516jA, interfaceC20897816jN, function02, c20994816z1, c170u, strLIZJ, c21120917eG, C20869216el.LIZ(), c20995216z5, c20994916z2);
                            this.j = c20995116z4;
                            C21223317um.LIZJ(4, "xuzr_log", "RevLinkAnchorFacade attach", null);
                            AObjectS204S0200000_43 aObjectS204S0200000_43 = new AObjectS204S0200000_43(c20995116z4, c20995116z4.LIZ, 61);
                            C20996116zE c20996116zE = new C20996116zE();
                            aObjectS204S0200000_43.invoke(c20996116zE);
                            C20974616vl c20974616vlLIZ = C20995616z9.LIZ(c20996116zE);
                            boolean z = c20996116zE.LJIJJLI;
                            Map<Long, String> map = c20996116zE.LJIL;
                            Map<Long, String> map2 = c20996116zE.LJJ;
                            Map<Long, String> map3 = c20996116zE.LJJI;
                            Map<Long, String> map4 = c20996116zE.LJJIFFI;
                            InterfaceC20864116dw interfaceC20864116dw = c20996116zE.LJJII;
                            InterfaceC20895316iy interfaceC20895316iy = c20996116zE.LJJIIJZLJL;
                            Function0<? extends InterfaceC20938716py> function03 = c20996116zE.LJJIIZ;
                            InterfaceC20908316l4 interfaceC20908316l4 = c20996116zE.LJJIIZI;
                            if (interfaceC20908316l4 != null) {
                                InterfaceC20913016lp interfaceC20913016lp = c20996116zE.LJJIJ;
                                if (interfaceC20913016lp != null) {
                                    int i = c20996116zE.LJIIIIZZ;
                                    boolean z2 = c20996116zE.LJJIJIIJI;
                                    boolean z3 = c20996116zE.LJJIJIIJIL;
                                    C14OB c14ob = c20996116zE.LJJIII;
                                    if (c14ob != null) {
                                        InterfaceC20894416ip interfaceC20894416ip = c20996116zE.LJJIIJ;
                                        if (interfaceC20894416ip != null) {
                                            InterfaceC20883616h5 interfaceC20883616h5 = c20996116zE.LJIJI;
                                            if (interfaceC20883616h5 != null) {
                                                C20974716vm c20974716vm = new C20974716vm(c20974616vlLIZ, z, map, map2, map3, map4, interfaceC20864116dw, interfaceC20895316iy, function03, interfaceC20908316l4, interfaceC20913016lp, i, z2, z3, c14ob, interfaceC20894416ip, interfaceC20883616h5);
                                                c20995116z4.LJIJI = c20974716vm;
                                                RevLinkInfraAnchorScope infraScope = c20995116z4.LIZIZ;
                                                Intrinsics.checkNotNullParameter(infraScope, "infraScope");
                                                RevLinkStreamInteractScope.__ScopeImpl __scopeimpl = new RevLinkStreamInteractScope.__ScopeImpl(infraScope);
                                                __scopeimpl.setContext(c20974716vm);
                                                __scopeimpl.__buildScope();
                                                c20995116z4.LJIJ = __scopeimpl;
                                                C21234017wV.LIZ(__scopeimpl);
                                                RevLinkStreamInteractScope revLinkStreamInteractScope = c20995116z4.LJIJ;
                                                if (revLinkStreamInteractScope != null) {
                                                    scopeManager.getClass();
                                                    C20980916wm c20980916wm = (C20980916wm) ((C07VH) ScopeManager.LJFF(revLinkStreamInteractScope, C20980916wm.class));
                                                    if (c20980916wm != null && (revLinkCoreAnchorScope = c20980916wm.b) != null && (c20980816wl = (C20980816wl) ((C07VH) ScopeManager.LJFF(revLinkCoreAnchorScope, C20980816wl.class))) != null && (revLinkDomainAnchorScope = c20980816wl.b) != null) {
                                                    }
                                                }
                                                C21223317um.LIZJ(4, "FrameRenderImpl", "attach", null);
                                                c20994816z1.b.LLIZ(c20994816z1);
                                                HashMap<String, Object> mapLIZIZ = C20878516gG.LIZIZ(c20994816z1.b.LJJIFFI().LIZLLL());
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                                                    if (!Intrinsics.areEqual(entry.getKey(), c20994816z1.d)) {
                                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                    String str2 = (String) entry2.getKey();
                                                    Object value2 = entry2.getValue();
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("get remote view with linkerID: ");
                                                    sb.append(str2);
                                                    sb.append(" and rtc render: ");
                                                    sb.append(value2);
                                                    C21223317um.LIZJ(4, "FrameRenderImpl", StringBuilderCache.release(sb), null);
                                                    if (value2 instanceof SurfaceView) {
                                                        c20995516z8 = new C20995516z8(c20994816z1.c, (View) value2);
                                                    } else if (value2 instanceof TextureView) {
                                                        c20995516z8 = new C20995516z8(c20994816z1.c, (View) value2);
                                                    } else if (value2 instanceof InterfaceC637280OsN) {
                                                        c20995516z8 = new C170N((InterfaceC637280OsN) value2, false);
                                                    }
                                                    c20994816z1.LJIILL(str2, c20995516z8, "attach with exist frame");
                                                }
                                                return;
                                            }
                                            throw new Error("null instance");
                                        }
                                        throw new Error("null instance");
                                    }
                                    throw new Error("null instance");
                                }
                                throw new Error("null instance");
                            }
                            throw new Error("null instance");
                        }
                        return;
                    }
                    return;
                }
                throw new Error("null instance");
            }
            Error error = new Error();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RevLinkAnchorWidget onCreate crashed with: ");
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(error));
            C21223317um.LIZJ(4, "RevLinkAnchorWidget", StringBuilderCache.release(sb2), null);
            C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
            if (c20939316q4LJJIIJZLJL != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, error.toString());
                c20939316q4LJJIIJZLJL.LJJJJIZL("rev_scope_load_exception", linkedHashMap2);
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        C0QFA c0qfaLIZ;
        C20974616vl c20974616vlLIZ;
        super.onConfigurationChanged(configuration);
        C20995116z4 c20995116z4 = this.j;
        if (c20995116z4 != null) {
            if (configuration != null) {
                c0qfaLIZ = C21032317Cc.LIZ(configuration);
            } else {
                c0qfaLIZ = null;
            }
            C20974716vm c20974716vm = c20995116z4.LJIJI;
            if (c20974716vm != null && (c20974616vlLIZ = c20974716vm.LIZ()) != null) {
                c20974616vlLIZ.LJII(c0qfaLIZ);
            }
        }
    }

    public final void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        C20994816z1 c20994816z1 = this.k;
        if (c20994816z1 != null) {
            c20994816z1.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RevLinkAnchorWidget(C20870416ex launchParam, RevLinkInfraAnchorScope infraScope, LinkScope linkScope, InterfaceC1487320ohL revRoomService, InterfaceC20888916hw roomDataCenterService, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20897816jN interfaceC20897816jN, Function0<? extends InterfaceC20938716py> liveVideoClientFactoryGetter) {
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(infraScope, "infraScope");
        Intrinsics.checkNotNullParameter(linkScope, "linkScope");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(roomDataCenterService, "roomDataCenterService");
        Intrinsics.checkNotNullParameter(liveVideoClientFactoryGetter, "liveVideoClientFactoryGetter");
        this.a = launchParam;
        this.b = infraScope;
        this.c = linkScope;
        this.d = revRoomService;
        this.e = roomDataCenterService;
        this.f = interfaceC20896516jA;
        this.g = interfaceC20897816jN;
        this.h = liveVideoClientFactoryGetter;
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 202));
    }
}
