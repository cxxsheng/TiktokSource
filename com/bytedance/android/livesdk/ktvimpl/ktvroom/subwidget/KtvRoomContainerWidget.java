package com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C8C;
import X.C0CCT;
import X.C0CHZ;
import X.C0PS0;
import X.C0PUC;
import X.C0PUO;
import X.C0PUP;
import X.C0PUQ;
import X.C0PUR;
import X.C0PV5;
import X.C0PV8;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWE;
import X.C0PXP;
import X.C183P;
import X.C183Q;
import X.C269190Aa2;
import X.C269950AbG;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C312290C5w;
import X.C313870CBy;
import X.C648950PQs;
import X.C650040PUx;
import X.C650050PUy;
import X.C650160PVj;
import X.C650240PVr;
import X.C654420Pev;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1891990zE2;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import X.InterfaceC649980PUr;
import X.InterfaceC650010PUu;
import X.InterfaceC654430Pew;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.gl.core.FpsStabilizer;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomSeatManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.MvStageWidget;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomContainerWidget extends KtvRoomContainerBaseWidget implements InterfaceC649980PUr, InterfaceC654430Pew, C0PXP {
    public static final /* synthetic */ int P = 0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Pair<? extends C0PS0, ? extends Disposable> f6743J;
    public Function2<? super Boolean, ? super Long, Unit> K;
    public final String L;
    public KtvPreviewSongsWidget M;
    public Pair<KtvPreviewSongsViewModel, ? extends Disposable> N;

    /* renamed from: O, reason: collision with root package name */
    public KtvPreviewSongsViewModel f6744O;

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget, X.C0PU8, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.K;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.L;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Ah("onDestroy");
        super.onDestroy();
        Lazy lazy = KtvCommonSettingHelper.LIZ;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C0CCT c0cct = this.l;
        if (c0cct != null) {
            c0cct.onResume();
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        if (this.a != 9) {
            ALogger.i("KtvRoomContainerWidget", "onBizEnterKtvRoom but scene is not ktv");
        } else {
            this.x.i.LIZ();
            runWithRoomEntered(new ALambdaS890S0100000_6(this, 594));
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        InterfaceC649980PUr interfaceC649980PUr;
        C650050PUy c650050PUy = this.B;
        if (c650050PUy != null) {
            c650050PUy.LIZLLL(new C0PUP());
        }
        C0CCT c0cct = this.l;
        if ((c0cct instanceof InterfaceC649980PUr) && (interfaceC649980PUr = (InterfaceC649980PUr) c0cct) != null) {
            interfaceC649980PUr.Q70();
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
        InterfaceC649980PUr interfaceC649980PUr;
        this.B.LIZLLL(new C0PUQ());
        C0CCT c0cct = this.l;
        if ((c0cct instanceof InterfaceC649980PUr) && (interfaceC649980PUr = (InterfaceC649980PUr) c0cct) != null) {
            interfaceC649980PUr.gp0();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        C0CCT c0cct;
        super.onClear();
        if (!KtvSettingHelper.LJIJ() && (c0cct = this.l) != null) {
            c0cct.clear();
        }
    }

    public final void wh() {
        Disposable second = this.f6743J.getSecond();
        if (second != null && !second.isDisposed()) {
            second.dispose();
            this.f6743J = new Pair<>(null, null);
        }
    }

    public final void xh() {
        if (this.f6743J.getFirst() == null) {
            Pair<? extends C0PS0, ? extends Disposable> pairLIZ = C183P.LIZ(KtvRoomContainerWidget$initKtvRoomOrderedSongDataContextIfNeed$1.INSTANCE);
            this.f6743J = pairLIZ;
            C0PS0 first = pairLIZ.getFirst();
            if (first != null) {
                C183Q.LIZ(C648950PQs.class, first);
            }
        }
    }

    public final void Fh() {
        WidgetManager widgetManager;
        Widget widget = this.n;
        if (widget != null) {
            try {
                Widget.WidgetCallback widgetCallback = widget.widgetCallback;
                if ((widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null) || (widgetManager = this.d) != null) {
                    widgetManager.unload(this.n);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.sub8.ktv3", "unlktrocarwid", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("KtvRoomContainerWidget", "unloadKtvRoomCardWidget exception");
            }
            this.n = null;
        }
    }

    public final void Bh() {
        WidgetManager widgetManager;
        this.n = new KtvRoomCardWidget(this.y, this.i);
        Widget widget = this.n;
        if (widget != null && (widgetManager = this.d) != null) {
            if (widget.contentView == null) {
                widgetManager.load(R.id.n2l, widget, false);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(widgetManager.contentView, R.id.n2l);
            widget.setWidgetCallback(widgetManager.widgetCallback);
            widget.context = widgetManager.context;
            widget.dataCenter = widgetManager.dataCenter;
            widget.containerView = viewGroup;
            Map<Widget, ViewGroup> widgetViewGroupHashMap = widgetManager.widgetViewGroupHashMap;
            Intrinsics.checkNotNullExpressionValue(widgetViewGroupHashMap, "widgetViewGroupHashMap");
            widgetViewGroupHashMap.put(widget, viewGroup);
            WidgetManager.IWidgetConfigHandler iWidgetConfigHandler = widgetManager.widgetConfigHandler;
            if (iWidgetConfigHandler != null) {
                Intrinsics.checkNotNull(iWidgetConfigHandler);
                iWidgetConfigHandler.onLoad(widget);
            }
            widgetManager.continueLoad(widget, viewGroup, widget.contentView);
        }
    }

    public final void Eh() {
        KtvSingerViewModel ktvSingerViewModel;
        ViewGroup viewGroup;
        ALogger.i("KtvRoomContainerWidget", "releaseRoomResource");
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            View view = this.contentView;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.w);
            }
            if (((Boolean) KtvSettingHelper.LLIIII.getValue()).booleanValue()) {
                this.w = null;
            }
            this.p = null;
            FpsStabilizer fpsStabilizer = this.v;
            if (fpsStabilizer != null) {
                fpsStabilizer.onPause();
            }
            this.v = null;
        }
        if (KtvSettingHelper.LJIIJ()) {
            wh();
        }
        wh();
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        if (((Boolean) KtvSettingHelper.LIZ.getValue()).booleanValue() && (ktvSingerViewModel = this.G) != null) {
            ktvSingerViewModel.onCleared();
        }
        this.h = null;
        if (((Boolean) KtvSettingHelper.LLIIII.getValue()).booleanValue()) {
            this.w = null;
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            WidgetManager widgetManager = this.subWidgetManager;
            if (widgetManager != null) {
                widgetManager.unload(this.o);
            }
            this.o = null;
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        InterfaceC650010PUu roomEntity;
        WidgetManager widgetManager;
        InterfaceC649980PUr interfaceC649980PUr;
        KtvRoomAnchorController ktvRoomAnchorController;
        ALogger.i("KtvRoomContainerWidget", "onBizLeaveRoom");
        C0PV5 c0pv5 = this.y;
        if (c0pv5 != null) {
            roomEntity = c0pv5.getRoomEntity();
        } else {
            roomEntity = null;
        }
        if (roomEntity != null && !this.y.isAnchor() && this.x.Fl1()) {
            this.x.Ml1(false);
        }
        this.B.LIZLLL(new C0PUO());
        this.x.vl1().setValue(null);
        this.G = null;
        KtvCoreViewModel ktvCoreViewModel = this.C;
        if (ktvCoreViewModel != null && (ktvRoomAnchorController = ktvCoreViewModel.p) != null) {
            ktvRoomAnchorController.LJIIIIZZ();
        }
        KtvCoreViewModel ktvCoreViewModel2 = this.C;
        if (ktvCoreViewModel2 != null) {
            ktvCoreViewModel2.p = null;
        }
        if (this.f6741m != null) {
            RecyclableWidgetManager recyclableWidgetManagerJg = Jg();
            if (recyclableWidgetManagerJg != null) {
                recyclableWidgetManagerJg.unload(this.f6741m);
            }
            this.f6741m = null;
        }
        Fh();
        WidgetManager widgetManager2 = this.subWidgetManager;
        if (widgetManager2 != null) {
            widgetManager2.unload(this.o);
        }
        this.o = null;
        Ch(false);
        C0CCT c0cct = this.l;
        if ((c0cct instanceof InterfaceC649980PUr) && (interfaceC649980PUr = (InterfaceC649980PUr) c0cct) != null) {
            interfaceC649980PUr.sU0();
        }
        Widget.WidgetCallback widgetCallback = this.widgetCallback;
        if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null) {
            widgetManager.dataCenter = null;
        }
        RecyclableWidgetManager recyclableWidgetManager = this.D;
        if (recyclableWidgetManager != null) {
            recyclableWidgetManager.dataCenter = null;
        }
        Eh();
    }

    public final boolean zh() {
        Object obj;
        C650240PVr c650240PVr = this.k;
        C0PV8 c0pv8 = null;
        if (c650240PVr != null) {
            obj = c650240PVr.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C0PV8) {
            c0pv8 = (C0PV8) obj;
        }
        if (c0pv8 == null) {
            Ah("lastSeiResult == null");
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (((interfaceC314030CCoLIZ == null || !interfaceC314030CCoLIZ.isEngineOn()) && !C270760AcZ.LJIIIIZZ()) || C269950AbG.LIZ(this.x) != null) {
                return false;
            }
            Ah("singer show preview song");
            return true;
        }
        if (c0pv8.LIZLLL() == 1 && c0pv8.LJJIIJ() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("received anchor stop music sei ;; ");
            sb.append(c0pv8);
            Ah(StringBuilderCache.release(sb));
            return true;
        }
        if (c0pv8.LIZLLL() != 2 && c0pv8.LIZLLL() != 6) {
            if (((Boolean) KtvSettingHelper.LLIIIL.getValue()).booleanValue()) {
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
                if (((interfaceC314030CCoLIZ2 != null && interfaceC314030CCoLIZ2.isEngineOn()) || C270760AcZ.LJIIIIZZ()) && C269950AbG.LIZ(this.x) == null) {
                    Ah("singer show preview song ignore sei");
                    return true;
                }
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("received singer stop music sei ;; ");
        sb2.append(c0pv8);
        Ah(StringBuilderCache.release(sb2));
        return true;
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
        DataCenter dataCenter;
        if (((Boolean) KtvSettingHelper.LIZ.getValue()).booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("ktv_scene_widget", null);
        }
        if (!this.I) {
            this.I = true;
            ALogger.i("KtvRoomContainerWidget", "onBizDestory");
            C650050PUy c650050PUy = this.B;
            if (c650050PUy != null) {
                c650050PUy.LIZLLL(new C0PUR());
            }
            KtvPreviewSongsWidget ktvPreviewSongsWidget = this.M;
            if (ktvPreviewSongsWidget != null) {
                RecyclableWidgetManager recyclableWidgetManagerJg = Jg();
                if (recyclableWidgetManagerJg != null) {
                    recyclableWidgetManagerJg.unload(ktvPreviewSongsWidget);
                }
                this.M = null;
                this.f6744O = null;
            }
            Disposable second = this.N.getSecond();
            if (second != null && !second.isDisposed()) {
                second.dispose();
                this.N = new Pair<>(null, null);
            }
            ALogger.i("KtvRoomContainerWidget", "releaseAllResource");
            if (!KtvSettingHelper.LJIIJ()) {
                wh();
            }
            C0CCT c0cct = this.l;
            if (c0cct != null) {
                c0cct.LLFZ();
            }
            Fh();
            Ch(false);
            if (this.f6741m != null) {
                RecyclableWidgetManager recyclableWidgetManagerJg2 = Jg();
                if (recyclableWidgetManagerJg2 != null) {
                    recyclableWidgetManagerJg2.unload(this.f6741m);
                }
                this.f6741m = null;
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                iKtvService.setKtvContext(null);
            }
            this.x.Zk1();
            if (KtvSettingHelper.LJIJ()) {
                this.x.Cl1().getValue().LJI(this);
                C0CCT c0cct2 = this.l;
                if (c0cct2 != null) {
                    c0cct2.clear();
                }
            }
            KtvCoreViewModel ktvCoreViewModel = this.C;
            if (ktvCoreViewModel != null) {
                ktvCoreViewModel.M61(this.F);
            }
            KtvCoreViewModel ktvCoreViewModel2 = this.C;
            if (ktvCoreViewModel2 != null) {
                ktvCoreViewModel2.onCleared();
            }
            this.C = null;
            C0CCT c0cct3 = this.l;
            if (c0cct3 != null) {
                c0cct3.end();
            }
            if (((Boolean) KtvSettingHelper.LLIIII.getValue()).booleanValue()) {
                this.w = null;
            }
            this.p = null;
            FpsStabilizer fpsStabilizer = this.v;
            if (fpsStabilizer != null) {
                fpsStabilizer.onPause();
            }
            this.v = null;
            C654420Pev c654420Pev = this.x.i;
            c654420Pev.LIZIZ.clear();
            c654420Pev.LIZ = null;
            Eh();
            this.d = null;
            KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher = this.H;
            if (ktvRoomSeatDataDispatcher != null) {
                ktvRoomSeatDataDispatcher.LJFF();
            }
            if (KtvSettingHelper.LJIILIIL().booleanValue()) {
                RecyclableWidgetManager recyclableWidgetManager = this.D;
                if (recyclableWidgetManager != null) {
                    recyclableWidgetManager.contentView = null;
                }
                this.D = null;
                this.contentView = null;
            }
        }
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.K = function2;
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    public static void Ah(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_ktv_");
        sb.append("KtvRoomContainerWidget");
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        C0PVZ curState;
        Intrinsics.checkNotNullParameter(result, "result");
        this.k = result;
        if (KtvSettingHelper.LJIJ() && zh()) {
            KtvCoreViewModel ktvCoreViewModel = this.C;
            if (ktvCoreViewModel != null) {
                curState = ktvCoreViewModel.getCurState();
            } else {
                curState = null;
            }
            if (curState instanceof C650160PVj) {
                Ih("onSeiResult state is idle", true);
            }
        }
    }

    public final void Ch(boolean z) {
        Disposable second;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        if (z) {
            this.E = C183P.LIZ(KtvRoomContainerWidget$loadKtvRoomContext$1.INSTANCE);
            this.x.Hl1().setValue(Boolean.TRUE);
            return;
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(null);
        }
        Pair<C650040PUx, ? extends Disposable> pair = this.E;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
        this.x.Hl1().setValue(Boolean.FALSE);
    }

    public final void Hh(C0PV5 entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDataEntity:");
        sb.append(entity);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomContainerWidget.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        C0PUC c0puc = this.z;
        c0puc.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dataEntity change:");
        sb3.append(entity);
        ALogger.i("DataEntityInvocationHandler", StringBuilderCache.release(sb3));
        c0puc.a = entity;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget
    public final void Kg(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        STATE state = valid.LIZJ;
        if (state instanceof C0PWE) {
            Ih("onPreparing", false);
            return;
        }
        if (state instanceof C0PWA) {
            Ih("onSinging", false);
            return;
        }
        if (state instanceof C0PWB) {
            Ih("onPaused", false);
            return;
        }
        if (state instanceof C650160PVj) {
            if (KtvSettingHelper.LJIJ() && !zh()) {
                return;
            }
            Ih("onIdle", true);
            return;
        }
        if (!(state instanceof C0PWC)) {
            return;
        }
        if ((KtvSettingHelper.LJIJ() && !zh()) || !KtvSettingHelper.LJIJ()) {
            return;
        }
        Ih("onClosed", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget, X.C0PU8, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r6) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Long, kotlin.Unit> r3 = r5.K
            if (r3 == 0) goto L11
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.invoke(r2, r0)
        L11:
            super.onLoad(r6)
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = r5.D
            r3 = 0
            if (r0 == 0) goto L34
            boolean r1 = r0.isDetached()
            r0 = 1
            if (r1 == r0) goto L34
            kotlin.properties.ReadOnlyProperty r2 = X.C668970Q5s.p
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 248(0xf8, float:3.48E-43)
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L64
        L34:
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJII()
            if (r0 == 0) goto Lb6
            android.content.Context r4 = r5.context
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lac
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto Lac
        L44:
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Laa
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L4a:
            androidx.fragment.app.Fragment r2 = X.C0CFI.LIZ(r4)
            if (r2 == 0) goto L67
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L67
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.GV(r2, r0)
        L62:
            r5.D = r3
        L64:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper.LIZ
            return
        L67:
            if (r4 == 0) goto L7c
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L7c
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r4, r0)
            goto L62
        L7c:
            if (r2 == 0) goto La8
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            if (r0 == 0) goto La8
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto La8
            java.util.Iterator r2 = r0.iterator()
        L8e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L8e
        L9c:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
        L9e:
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L62
            r3 = r1
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = (com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager) r3
            goto L62
        La6:
            r1 = r3
            goto L9c
        La8:
            r1 = r3
            goto L9e
        Laa:
            r4 = r3
            goto L4a
        Lac:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r4 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto L44
        Lb6:
            android.content.Context r1 = r5.context
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ld0
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto Ld0
        Lc0:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lc7
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        Lc7:
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r3, r0)
            r5.D = r0
            goto L64
        Ld0:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r1 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto Lc0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget.onLoad(java.lang.Object[]):void");
    }

    public final void Ih(String str, boolean z) {
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel;
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel2;
        if (z) {
            KtvPreviewSongsViewModel ktvPreviewSongsViewModel3 = this.f6744O;
            if (ktvPreviewSongsViewModel3 != null && !ktvPreviewSongsViewModel3.dl1() && (ktvPreviewSongsViewModel2 = this.f6744O) != null) {
                ktvPreviewSongsViewModel2.fl1(str, true);
                return;
            }
            return;
        }
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel4 = this.f6744O;
        if (ktvPreviewSongsViewModel4 == null || !ktvPreviewSongsViewModel4.dl1() || (ktvPreviewSongsViewModel = this.f6744O) == null) {
            return;
        }
        ktvPreviewSongsViewModel.fl1(str, false);
    }

    public final void Dh(C312290C5w switchSceneEvent, boolean z) {
        boolean z2;
        boolean z3;
        InteractAnimationController interactAnimationController;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        ViewGroup viewGroup;
        KtvPreviewSongsWidget ktvPreviewSongsWidget;
        int i;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        Intrinsics.checkNotNullParameter(switchSceneEvent, "switchSceneEvent");
        boolean z4 = true;
        if (switchSceneEvent.LIZ != this.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{61, 0});
        int i2 = switchSceneEvent.LIZIZ;
        if (i2 != this.b && listListOf.contains(Integer.valueOf(i2)) && listListOf.contains(Integer.valueOf(this.b))) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSceneChange:");
        sb.append(this.C);
        sb.append("--- ;;  sceneChange: ");
        sb.append(z2);
        sb.append("---");
        sb.append(this.a);
        sb.append("--");
        sb.append(switchSceneEvent.LIZ);
        sb.append(" ;; uiLayoutChange: ");
        sb.append(z3);
        sb.append("---");
        sb.append(this.b);
        sb.append("--");
        sb.append(switchSceneEvent.LIZIZ);
        ALogger.i("coreVm排查", StringBuilderCache.release(sb));
        int i3 = switchSceneEvent.LIZ;
        this.a = i3;
        int i4 = switchSceneEvent.LIZIZ;
        this.b = i4;
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        this.x.Nl1(KtvUtilsKt.LJJIJIL(i3, i4));
        if (!KtvUtilsKt.LJJIJIL(this.a, this.b)) {
            clearAfterDestroyed();
            return;
        }
        if (KtvSettingHelper.LJIJ()) {
            this.x.Cl1().getValue().LIZJ(this, 5.0f);
        }
        if (!KtvSettingHelper.LJIIJ() ? this.f6743J.getFirst() == null || z2 || z3 : !z) {
            xh();
        }
        InterfaceC639450Ovs value = null;
        if (this.M == null && Jg() != null) {
            if (this.N.getFirst() == null) {
                if (KtvCommonSettingHelper.LIZ(this.y.getRoomEntity().getAnchorAbMap())) {
                    i = 5;
                } else {
                    i = 4;
                }
                Pair<KtvPreviewSongsViewModel, ? extends Disposable> pairLIZ = C183P.LIZ(new ALambdaS160S0101000_15(this, i, 4));
                this.N = pairLIZ;
                this.f6744O = pairLIZ.getFirst();
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
                    interfaceC1162704ZyDl1.setValue(this.N.getFirst());
                }
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.n1g)) != null) {
                boolean zLIZ = KtvCommonSettingHelper.LIZ(this.y.getRoomEntity().getAnchorAbMap());
                KtvPreviewSongsViewModel first = this.N.getFirst();
                if (first != null) {
                    ktvPreviewSongsWidget = new KtvPreviewSongsWidget(first, this.x, false, zLIZ);
                } else {
                    ktvPreviewSongsWidget = null;
                }
                this.M = ktvPreviewSongsWidget;
                RecyclableWidgetManager recyclableWidgetManagerJg = Jg();
                if (recyclableWidgetManagerJg != null) {
                    recyclableWidgetManagerJg.load(viewGroup, (Widget) this.M, false);
                }
            }
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.setKtvContext(this.x);
        }
        if (this.y.isAnchor()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, this.dataCenter);
            if (interfaceC1591810rPsLJIILJJIL != null && (liveStream = interfaceC1591810rPsLJIILJJIL.getLiveStream()) != null) {
                value = liveStream.getValue();
            }
            this.A.LJ = value;
        }
        if (this.C == null || z2 || z3) {
            new ALambdaS846S0100000_15(this, 437).invoke();
        }
        if (this.H == null) {
            this.H = new KtvRoomSeatDataDispatcher(getMRoom(), this.e);
        }
        if (this.l == null && this.context != null && (this.contentView instanceof ViewGroup)) {
            final Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup3 = (ViewGroup) view;
            final C0PV5 c0pv5 = this.y;
            final ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 438);
            final InterfaceC639450Ovs liveStream2 = this.c;
            if (liveStream2 == null) {
                liveStream2 = this.y.getRoomEntity().getLiveStream();
            }
            final KtvContext ktvContext = this.x;
            final GLSurfaceView gLSurfaceView = this.w;
            final KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher = this.H;
            Intrinsics.checkNotNull(ktvRoomSeatDataDispatcher);
            this.l = new KtvRoomViewManager(context, viewGroup3, c0pv5, aLambdaS846S0100000_15, liveStream2, ktvContext, gLSurfaceView, ktvRoomSeatDataDispatcher) { // from class: X.0Pl3
                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.C0CCT
                public final void LJLLLL(Bitmap bitmap) {
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager
                public final void LJIIJ() {
                    if (!LJIJI()) {
                        super.LJIIJ();
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.InterfaceC649980PUr
                public final void Oe0() {
                    super.Oe0();
                    KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
                    if (ktvRoomSeatManager != null) {
                        ktvRoomSeatManager.LIZIZ(true);
                    }
                    KtvRoomViewManager.LJIILLIIL(this);
                }

                public final boolean LJIJI() {
                    WidgetManager widgetManagerLJIIIIZZ;
                    List<Widget> list;
                    if (this.r == null || this.s == null || (widgetManagerLJIIIIZZ = LJIIIIZZ()) == null || (list = widgetManagerLJIIIIZZ.widgets) == null || !list.contains(this.s)) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager
                public final void LJIIL() {
                    InterfaceC649360PSh value2 = this.f.ol1().getValue();
                    this.L0 = value2;
                    if (value2 != null) {
                        value2.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), this.V0, false);
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.InterfaceC649980PUr
                public final void sU0() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onBizLeaveRoom");
                    sb2.append(", invoke class :");
                    sb2.append(C658220Pl3.class.getSimpleName());
                    ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
                    KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
                    if (ktvRoomSeatManager != null) {
                        ktvRoomSeatManager.LIZIZ(false);
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager
                public final void LJIIJJI() {
                    ViewGroup viewGroup4;
                    ViewGroup viewGroup5;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f6739m, R.id.n24);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                        viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    } else {
                        viewGroup4 = null;
                    }
                    this.T = viewGroup4;
                    if (this.r == null) {
                        this.r = new MvStageWidget(this.f, this.c);
                    }
                    InterfaceC657900PkX interfaceC657900PkX = this.r;
                    if (interfaceC657900PkX != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f6739m, R.id.n24);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) {
                            viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        } else {
                            viewGroup5 = null;
                        }
                        this.T = viewGroup5;
                        if (viewGroup5 != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewGroup5);
                        }
                        if (this.s == null) {
                            this.s = interfaceC657900PkX.getWidget();
                            boolean z5 = !((Boolean) C668970Q5s.LLII.getValue(null, C668970Q5s.LIZ[107])).booleanValue();
                            WidgetManager widgetManagerLJIIIIZZ = LJIIIIZZ();
                            if (widgetManagerLJIIIIZZ != null) {
                                widgetManagerLJIIIIZZ.load(R.id.n24, this.s, z5);
                            }
                        }
                        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
                        if (ktvRoomSeatManager != null) {
                            ktvRoomSeatManager.LJIILJJIL.LIZLLL = interfaceC657900PkX;
                        }
                        KtvRoomViewManager.LJIILLIIL(this);
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.C0CCT
                public final void LJZ(boolean z5) {
                    KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
                    if (ktvRoomSeatManager != null) {
                        if (z5) {
                            ktvRoomSeatManager.LJIILJJIL.LIZLLL(new C658850Pm4(0), false);
                        } else {
                            ktvRoomSeatManager.LJIILJJIL.LJFF(new C658870Pm6(null, null, 3));
                        }
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.C0CCT
                public final void LJLZ(IVoiceLiveTheme theme) {
                    Intrinsics.checkNotNullParameter(theme, "theme");
                    if (LIZ()) {
                        return;
                    }
                    this.f6737X = theme;
                    KtvRoomViewManager.LJIILLIIL(this);
                    C658230Pl4 c658230Pl4 = this.R;
                    if (c658230Pl4 != null) {
                        c658230Pl4.LIZIZ(theme);
                    }
                    KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
                    if (ktvRoomSeatManager != null) {
                        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) theme;
                        ktvRoomSeatManager.LJIJJLI = voiceLiveTheme;
                        KtvRoomSeatListAdapter ktvRoomSeatListAdapter = ktvRoomSeatManager.LJIIJ;
                        if (ktvRoomSeatListAdapter != null) {
                            ktvRoomSeatListAdapter.LLLLLLJ(voiceLiveTheme);
                        }
                        KtvRoomSeatListAdapter ktvRoomSeatListAdapter2 = ktvRoomSeatManager.LJIIIZ;
                        if (ktvRoomSeatListAdapter2 != null) {
                            ktvRoomSeatListAdapter2.LLLLLLJ(voiceLiveTheme);
                        }
                    }
                    KtvRoomViewManager.LJIILLIIL(this);
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.C0CCT
                public final void LLF(boolean z5) throws Throwable {
                    if (!LJIJI()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadKtvView");
                        sb2.append(", invoke class :");
                        sb2.append(C658220Pl3.class.getSimpleName());
                        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
                        super.LLF(z5);
                    }
                }

                @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager, X.C0CCT
                public final void LLFII(String syncKey, Object obj) {
                    KtvRoomInteractViewModel ktvRoomInteractViewModelJg;
                    C0PX3 c0px3;
                    KtvRoomViewModel ktvRoomViewModel;
                    Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                    InterfaceC657900PkX interfaceC657900PkX = this.r;
                    Widget widget = null;
                    if (interfaceC657900PkX != null) {
                        widget = interfaceC657900PkX.getWidget();
                    }
                    if ((widget instanceof MvStageWidget) && (c0px3 = (C0PX3) widget) != null && (ktvRoomViewModel = (KtvRoomViewModel) c0px3.d) != null) {
                        ktvRoomViewModel.al1(syncKey, obj);
                    }
                    KtvInteractElementWidget ktvInteractElementWidget = this.W;
                    if (ktvInteractElementWidget != null && ktvInteractElementWidget.f != null && (ktvRoomInteractViewModelJg = ktvInteractElementWidget.Jg()) != null) {
                        ktvRoomInteractViewModelJg.al1(syncKey, obj);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, viewGroup3, c0pv5, aLambdaS846S0100000_15, liveStream2, ktvContext, gLSurfaceView, ktvRoomSeatDataDispatcher);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(viewGroup3, "ktvLayout");
                    Intrinsics.checkNotNullParameter(c0pv5, "dataEntity");
                    Intrinsics.checkNotNullParameter(aLambdaS846S0100000_15, "widgetProvider");
                    Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                    Intrinsics.checkNotNullParameter(ktvRoomSeatDataDispatcher, "mDataDispatcher");
                }
            };
        }
        new ALambdaS837S0100000_6(this, 213);
        C0CCT c0cct = this.l;
        if (c0cct != null) {
            c0cct.LLD();
        }
        C0CCT c0cct2 = this.l;
        if (c0cct2 != null) {
            c0cct2.LLF(false);
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null && (linkUserInfoCenter = interfaceC314030CCoLIZ.getLinkUserInfoCenter()) != null) {
            String owerUid = this.y.getOwerUid();
            owerUid.toString();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(owerUid, "");
            if (iLinkPlayerInfoBridgeZ != null) {
                if (iLinkPlayerInfoBridgeZ.getSilenceStatus() == 0) {
                    z4 = false;
                }
                C0CCT c0cct3 = this.l;
                if (c0cct3 != null) {
                    c0cct3.LLFF(z4);
                }
            }
        }
        C0CCT c0cct4 = this.l;
        if (!(c0cct4 instanceof InterfaceC1891990zE2) || (interactAnimationController = this.h) == null) {
            return;
        }
        Intrinsics.checkNotNull(c0cct4, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.BaseSeatInfoProvider");
        interactAnimationController.LJI((InterfaceC1891990zE2) c0cct4);
    }

    public KtvRoomContainerWidget(InterfaceC639450Ovs interfaceC639450Ovs, WidgetManager widgetManager, C0CHZ c0chz, KtvContext ktvContext, RadioStateCallback radioStateCallback, LinkUserInfoCenterV2 linkUserInfoCenterV2, InteractAnimationController interactAnimationController, C0C8C c0c8c) {
        super(interfaceC639450Ovs, widgetManager, c0chz, ktvContext, radioStateCallback, linkUserInfoCenterV2, interactAnimationController, c0c8c);
        this.f6743J = new Pair<>(null, null);
        this.L = "main_widget";
        this.N = new Pair<>(null, null);
    }
}
