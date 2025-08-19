package com.bytedance.android.livesdk.interactivity.barrage.widget;

import X.C06AH;
import X.C06C7;
import X.C06OV;
import X.C06XK;
import X.C06YB;
import X.C07F3;
import X.C1503405np;
import X.C1598590rao;
import X.C1599150rbi;
import X.C1599530rcK;
import X.C1600290rdY;
import X.C1600330rdc;
import X.C1600860reT;
import X.C1600910reY;
import X.C1601250rf6;
import X.C1601800rfz;
import X.C1603280riN;
import X.C1627510sLS;
import X.C1722006hz;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1599280rbv;
import X.InterfaceC1599330rc0;
import X.InterfaceC1601960rgF;
import X.InterfaceC1665506Xi;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS169S0100000_32;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.barrage.carnival.VSLandscapeDanmakuCarnivalTrayManager;
import com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.VSLandscapeCarnivalDanmakuPresenter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class VSLandscapeCarnivalDanmakuWidget extends MiddlewareRoomWidget implements InterfaceC1599280rbv {
    public BarrageWidgetContext a;
    public VSLandscapeDanmakuCarnivalTrayManager g;
    public C1601800rfz<C1600910reY> i;
    public C1600860reT j;
    public VSLandscapeCarnivalDanmakuPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6594m;
    public C1600290rdY n;
    public Pair<Integer, Integer> o;
    public final int b = UtilityKotlinExtentionsKt.LJIIJ(2);
    public final int c = UtilityKotlinExtentionsKt.LJIIJ(36);
    public final C1599150rbi d = new C1599150rbi();
    public final CompositeDisposable e = new CompositeDisposable();
    public boolean f = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 228));
    public final C1599530rcK k = new InterfaceC1601960rgF<C1600910reY>() { // from class: X.0rcK
        @Override // X.InterfaceC1601960rgF
        public final void LIZ(Danmaku danmaku) {
            C1600910reY danmaku2 = (C1600910reY) danmaku;
            Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
            VSLandscapeCarnivalDanmakuPresenter vSLandscapeCarnivalDanmakuPresenter = this.LIZ.l;
            if (vSLandscapeCarnivalDanmakuPresenter != null) {
                vSLandscapeCarnivalDanmakuPresenter.LJJLI(danmaku2);
            }
        }

        @Override // X.InterfaceC1601960rgF
        public final void LIZIZ(Danmaku danmaku) {
            Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            if (this.LIZ.l != null) {
                RenderEntity renderEntityLIZIZ = danmaku.LIZIZ();
                Intrinsics.checkNotNullParameter(renderEntityLIZIZ, "<this>");
                InterfaceC1599550rcM interfaceC1599550rcM = (InterfaceC1599550rcM) renderEntityLIZIZ.LJ(InterfaceC1599550rcM.class);
                if (interfaceC1599550rcM != null) {
                    interfaceC1599550rcM.LIZIZ(renderEntityLIZIZ);
                }
            }
        }
    };
    public float p = 1.0f;
    public float q = 1.0f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e53;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1599280rbv
    public final void LLJJJJJIL() {
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            c1601800rfz.LJFF();
        }
    }

    @Override // X.InterfaceC1599280rbv
    public final void LLLFFI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            c1601800rfz.LIZIZ();
        }
    }

    @Override // X.InterfaceC1599280rbv
    public final void wg() {
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            c1601800rfz.LIZLLL();
        }
    }

    public final CarnivalRenderEngineView Ig() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CarnivalRenderEngineView) value;
    }

    @Override // X.InterfaceC1599280rbv
    public final int Jh0() {
        C1600330rdc c1600330rdc;
        C1600290rdY c1600290rdY = this.n;
        if (c1600290rdY != null && (c1600330rdc = c1600290rdY.LJ) != null) {
            return c1600330rdc.LIZIZ;
        }
        return 0;
    }

    @Override // X.InterfaceC1599280rbv
    public final int LLIIJI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            return c1601800rfz.LIZJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1599280rbv
    public final int getFontSize() {
        C1600330rdc c1600330rdc;
        C1600290rdY c1600290rdY = this.n;
        if (c1600290rdY != null && (c1600330rdc = c1600290rdY.LJ) != null) {
            return c1600330rdc.LIZ;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService;
        Kg("widget onDestroy");
        super.onDestroy();
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            c1601800rfz.LJ();
        }
        this.e.dispose();
        VSLandscapeCarnivalDanmakuPresenter vSLandscapeCarnivalDanmakuPresenter = this.l;
        if (vSLandscapeCarnivalDanmakuPresenter != null) {
            vSLandscapeCarnivalDanmakuPresenter.detachView();
        }
        VSLandscapeDanmakuCarnivalTrayManager vSLandscapeDanmakuCarnivalTrayManager = this.g;
        if (vSLandscapeDanmakuCarnivalTrayManager != null) {
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null && (interfaceC1665506XiProvideVSPlayerTipService = iVSPlayerService.provideVSPlayerTipService(vSLandscapeDanmakuCarnivalTrayManager.LIZ)) != null) {
                interfaceC1665506XiProvideVSPlayerTipService.hidePlayerTip("danmaku_carnival");
            }
            InterfaceC1599330rc0 interfaceC1599330rc0 = vSLandscapeDanmakuCarnivalTrayManager.LIZIZ;
            if (interfaceC1599330rc0 != null) {
                interfaceC1599330rc0.reset();
                interfaceC1599330rc0.LJFF(null);
                vSLandscapeDanmakuCarnivalTrayManager.LIZIZ = null;
                vSLandscapeDanmakuCarnivalTrayManager.getClass();
            }
            ALogger.i("CARNIVAL_MESSAGE_LANDSCAPE", "release LandscapeDanmakuCarnivalManager");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Disposable disposableLIZ;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IBaseStreamUrl streamUrl;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Kg("widget onCreate");
        super.onCreate();
        C1627510sLS roomContext = getRoomContext();
        if (roomContext == null || this.dataCenter == null) {
            return;
        }
        Boolean value2 = C1601250rf6.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.f6594m = value2.booleanValue();
        BarrageWidgetContext barrageWidgetContextLIZ = C1598590rao.LIZ(this.dataCenter, roomContext);
        this.a = barrageWidgetContextLIZ;
        if (barrageWidgetContextLIZ == null) {
            return;
        }
        C1503405np.LIZ(this.context);
        VSLandscapeCarnivalDanmakuPresenter vSLandscapeCarnivalDanmakuPresenter = new VSLandscapeCarnivalDanmakuPresenter(barrageWidgetContextLIZ);
        this.l = vSLandscapeCarnivalDanmakuPresenter;
        vSLandscapeCarnivalDanmakuPresenter.attachView(this);
        Ig().setSupportRotate(false);
        Ig().setEnableMask(C06AH.LIZ().LIZJ());
        Ig().setEnableEdgeBlur(C06AH.LIZ().LIZ());
        Ig().setCanDrawDanmakuEdge(C06AH.LIZ().LIZIZ());
        BarrageWidgetContext barrageWidgetContext = this.a;
        if (barrageWidgetContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) barrageWidgetContext.r.LIZ(barrageWidgetContext, BarrageWidgetContext.B[16])) != null && !((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            UtilityKotlinExtentionsKt.LJIJJ(Ig());
            Kg("carnival view invisible");
        } else {
            UtilityKotlinExtentionsKt.LJIL(Ig());
            Kg("carnival view visible");
        }
        barrageWidgetContextLIZ.Zk1().setValue(this.d);
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        Intrinsics.checkNotNull(barrageSettingLIZ);
        this.n = new C1600290rdY(barrageSettingLIZ.getBarrageArea(), barrageSettingLIZ.getFontSize(), barrageSettingLIZ.getAlpha());
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext2 = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext2.getRoom()) != null && (value = room.getValue()) != null && (streamUrl = value.getStreamUrl()) != null) {
            streamUrl.getStreamOrientation();
        }
        if (this.f6594m) {
            Ig().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#34FFD200"));
        }
        Boolean value3 = C06C7.LIZ.getValue();
        if (!barrageWidgetContextLIZ.isCleared()) {
            Observable<Boolean> observableOnValueChanged2 = barrageWidgetContextLIZ.jZ0().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged2 = observableOnValueChanged2.startWith((Observable<Boolean>) barrageWidgetContextLIZ.jZ0().getValue());
            }
            RxUtilKt.LIZIZ(observableOnValueChanged2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 531), 103)), this.e);
            if (value3.booleanValue() && barrageWidgetContextLIZ.y2().getValue().booleanValue()) {
                ALogger.i("CARNIVAL_MESSAGE_LANDSCAPE", "widget in carnival");
                VSLandscapeCarnivalDanmakuPresenter vSLandscapeCarnivalDanmakuPresenter2 = this.l;
                if (vSLandscapeCarnivalDanmakuPresenter2 != null) {
                    vSLandscapeCarnivalDanmakuPresenter2.LJJLIIIIJ();
                }
            }
            RxUtilKt.LIZIZ(barrageWidgetContextLIZ.y2().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 532), 103)), this.e);
            C951570alE c951570alE = barrageWidgetContextLIZ.r;
            KProperty<?>[] kPropertyArr = BarrageWidgetContext.B;
            RxUtilKt.LIZIZ(((InterfaceC1162204Zt) c951570alE.LIZ(barrageWidgetContextLIZ, kPropertyArr[16])).onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 533), 103)), this.e);
            if (C06AH.LIZ().LIZLLL()) {
                Observable observableOnValueChanged3 = ((InterfaceC1162204Zt) barrageWidgetContextLIZ.s.LIZ(barrageWidgetContextLIZ, kPropertyArr[17])).onValueChanged();
                if (value3.booleanValue()) {
                    observableOnValueChanged3 = observableOnValueChanged3.startWith((Observable) ((InterfaceC1162304Zu) barrageWidgetContextLIZ.s.LIZ(barrageWidgetContextLIZ, kPropertyArr[17])).getValue());
                }
                RxUtilKt.LIZIZ(observableOnValueChanged3.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 534), 103)), this.e);
            }
            if (C06AH.LIZ().LIZJ()) {
                RxUtilKt.LIZIZ(barrageWidgetContextLIZ.Nu().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 535), 103)), this.e);
                Lg(C06OV.class, new ALambdaS916S0100000_32(this, 536));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.g = new VSLandscapeDanmakuCarnivalTrayManager(dataCenter);
        Lg(C1603280riN.class, new ALambdaS916S0100000_32(this, 528));
        if (C06AH.LIZ().LIZLLL()) {
            Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            onToolbarLandscapeBlockEvent(boolLIZ.booleanValue());
        }
        Lg(C1722006hz.class, new ALambdaS916S0100000_32(this, 529));
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS169S0100000_32(this, 52));
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtCl1, new ALambdaS916S0100000_32(this, 530))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.e);
        }
        IRoomContextService roomContextService2 = getRoomContextService();
        if (roomContextService2 != null && (roomDataContext = roomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtHa = roomDataContext.Ha()) != null && (observableOnValueChanged = interfaceC1162204ZtHa.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 232), 103));
        }
    }

    public final void Kg(String str) {
        ALogger.i("CARNIVAL_MESSAGE_LANDSCAPE", str);
    }

    @Override // X.InterfaceC1599280rbv
    public final void Om0(int i) {
        C1600860reT c1600860reT;
        if (CarnivalDanmakuWidget.P && (c1600860reT = this.j) != null) {
            c1600860reT.LJ = i;
        }
    }

    public final void onBarrageSettingChangedEvent(BarrageSetting barrageSetting) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (barrageSetting == null) {
            return;
        }
        th(barrageSetting);
        BarrageWidgetContext barrageWidgetContext = this.a;
        if (barrageWidgetContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) barrageWidgetContext.s.LIZ(barrageWidgetContext, BarrageWidgetContext.B[17])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(!barrageSetting.isCarnivalBarrageOpen()));
        }
    }

    public final void onToolbarLandscapeBlockEvent(boolean z) {
        BarrageSettingArea barrageArea;
        if (z) {
            View view = this.contentView;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view);
                return;
            }
            return;
        }
        View view2 = this.contentView;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        if (barrageSettingLIZ.getBarrageArea() == BarrageSettingArea.CLOSE) {
            barrageArea = BarrageSettingArea.HALF;
        } else {
            barrageArea = barrageSettingLIZ.getBarrageArea();
        }
        barrageSettingLIZ.setBarrageArea(barrageArea);
        th(barrageSettingLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Jg(com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea r6) {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.containerView
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L1b
            int r0 = r0.getHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L1b
            int r2 = r1.intValue()
        L18:
            if (r6 != 0) goto L20
            return r2
        L1b:
            int r2 = X.C1621630sBy.LJIL()
            goto L18
        L20:
            int[] r1 = X.C1600640re7.LIZIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r0 = -1
            if (r1 == r0) goto L47
            if (r1 == r4) goto L41
            r0 = 2
            if (r1 == r0) goto L3d
            r0 = 3
            if (r1 == r0) goto L47
            r0 = 4
            if (r1 == r0) goto L3c
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L3c:
            return r3
        L3d:
            float r1 = (float) r2
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L44
        L41:
            float r1 = (float) r2
            r0 = 1048576000(0x3e800000, float:0.25)
        L44:
            float r1 = r1 * r0
            int r3 = (int) r1
            return r3
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.widget.VSLandscapeCarnivalDanmakuWidget.Jg(com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting r13) {
        /*
            r12 = this;
            boolean r0 = r12.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext r0 = r12.a
            r2 = 0
            if (r0 == 0) goto Laa
            X.04Zy r0 = r0.gs()
            if (r0 == 0) goto Laa
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage r4 = (com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage) r4
            if (r4 == 0) goto Laa
            X.0reT r0 = r12.j
            if (r0 == 0) goto Laa
            android.view.ViewGroup r0 = r12.containerView
            r5 = 1
            if (r0 == 0) goto Lb7
            int r0 = r0.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto Lb7
            int r6 = r1.intValue()
        L35:
            if (r13 == 0) goto L3b
            com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea r2 = r13.getBarrageArea()
        L3b:
            int r7 = r12.Jg(r2)
            long r2 = r4.f6573m
            r0 = 800(0x320, double:3.953E-321)
            long r0 = java.lang.Math.max(r2, r0)
            float r2 = (float) r0
            r0 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r0
            float r1 = (float) r6
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIIZ(r2)
            int r0 = (int) r0
            float r0 = (float) r0
            float r1 = r1 / r0
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r1 = r1 * r0
            int r10 = (int) r1
            X.06AJ r0 = X.C06AH.LIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Lb4
            if (r13 == 0) goto Lb1
            com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont r0 = r13.getFontSize()
            if (r0 == 0) goto Lb1
            int[] r1 = X.C1600640re7.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r5) goto Lad
            r0 = 2
            if (r1 == r0) goto Lb1
            r0 = 3
            if (r1 != r0) goto Lb1
            r2 = 1061997773(0x3f4ccccd, float:0.8)
        L7d:
            com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext r0 = r12.a
            if (r0 == 0) goto L8e
            X.04Zt r1 = r0.cl1()
            if (r1 == 0) goto L8e
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r1.setValue(r0)
        L8e:
            int r0 = r12.c
            float r0 = (float) r0
            float r0 = r0 * r2
            int r8 = (int) r0
        L93:
            X.0ref r5 = new X.0ref
            int r9 = r12.b
            long r0 = r4.r
            r3 = 1
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto Lab
            r11 = 1
        La0:
            r5.<init>(r6, r7, r8, r9, r10, r11)
            X.0reT r0 = r12.j
            if (r0 == 0) goto Laa
            r0.LIZIZ(r5)
        Laa:
            return
        Lab:
            r11 = 0
            goto La0
        Lad:
            r2 = 1067030938(0x3f99999a, float:1.2)
            goto L7d
        Lb1:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L7d
        Lb4:
            int r8 = r12.c
            goto L93
        Lb7:
            int r6 = X.C1621630sBy.LJJI()
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.widget.VSLandscapeCarnivalDanmakuWidget.th(com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting):void");
    }

    @Override // X.InterfaceC1599280rbv
    public final void LJLI(Object danmakuData, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuData, "danmakuData");
        C1601800rfz<C1600910reY> c1601800rfz = this.i;
        if (c1601800rfz != null) {
            c1601800rfz.LIZ(danmakuData, z);
        }
    }

    public final <T> void Lg(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) function1, 103)), this.e);
    }
}
