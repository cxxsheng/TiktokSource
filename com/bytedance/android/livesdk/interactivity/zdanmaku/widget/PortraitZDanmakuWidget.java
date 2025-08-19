package com.bytedance.android.livesdk.interactivity.zdanmaku.widget;

import X.AbstractC1443570nYm;
import X.C1593260rSD;
import X.C1594050rTU;
import X.C1598160ra7;
import X.C1598170ra8;
import X.C1598200raB;
import X.C1598590rao;
import X.C1598620rar;
import X.C1598800rb9;
import X.C1599510rcI;
import X.C1599980rd3;
import X.C1600010rd6;
import X.C1600180rdN;
import X.C1600220rdR;
import X.C1600270rdW;
import X.C1600290rdY;
import X.C1600300rdZ;
import X.C1600370rdg;
import X.C1600630re6;
import X.C1600820reP;
import X.C1600880reV;
import X.C1600910reY;
import X.C1600930rea;
import X.C1601020rej;
import X.C1601170rey;
import X.C1601480rfT;
import X.C1601800rfz;
import X.C1621630sBy;
import X.C951570alE;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593270rSE;
import X.InterfaceC1598010rZs;
import X.InterfaceC1601310rfC;
import X.InterfaceC1601960rgF;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.os.AsyncTask;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.PrivilegeDanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.PortraitZDanmakuPresenter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class PortraitZDanmakuWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1598010rZs, InterfaceC1593270rSE {
    public Boolean a = Boolean.FALSE;
    public RenderEngineView b;
    public final C1600370rdg c;
    public final C1600270rdW d;
    public final C1600290rdY e;
    public final C1600300rdZ f;
    public BarrageWidgetContext g;
    public final CompositeDisposable h;
    public PortraitZDanmakuPresenter i;
    public C1601800rfz<C1600910reY> j;
    public final C1598620rar k;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ea5;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "PortraitZDanmakuWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 16;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.a;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    @Override // X.InterfaceC1598010rZs
    public final int LLIIJI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            return c1601800rfz.LIZJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1598010rZs
    public final void S51() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(0.0f);
        }
    }

    @Override // X.InterfaceC1598010rZs
    public final void vk() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC1598010rZs
    public final IRoom getRoom() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1598010rZs
    public final boolean y2() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        BarrageWidgetContext barrageWidgetContext = this.g;
        if (barrageWidgetContext == null || (interfaceC1162204ZtJZ0 = barrageWidgetContext.jZ0()) == null || !interfaceC1162204ZtJZ0.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rar] */
    public PortraitZDanmakuWidget() {
        BarrageSettingFont barrageSettingFont = BarrageSettingFont.PORTRAIT;
        this.c = new C1600370rdg(null, barrageSettingFont, 100.0f);
        BarrageSettingArea barrageSettingArea = BarrageSettingArea.HALF;
        this.d = new C1600270rdW(barrageSettingArea, barrageSettingFont, 100.0f);
        this.e = new C1600290rdY(barrageSettingArea, barrageSettingFont, 100.0f);
        this.f = new C1600300rdZ(null, barrageSettingFont, 100.0f);
        this.h = new CompositeDisposable();
        this.k = new InterfaceC1601960rgF<C1600910reY>() { // from class: X.0rar
            @Override // X.InterfaceC1601960rgF
            public final void LIZ(Danmaku danmaku) {
                C1598820rbB danmaku2 = (C1598820rbB) danmaku;
                Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
                PortraitZDanmakuPresenter portraitZDanmakuPresenter = this.LIZ.i;
                if (portraitZDanmakuPresenter != null) {
                    if (danmaku2.LJIIIIZZ() == DanmakuType.Official) {
                        portraitZDanmakuPresenter.j.remove(danmaku2);
                    }
                    portraitZDanmakuPresenter.l.LJIIJ();
                    portraitZDanmakuPresenter.f6672m.LJIIJ();
                    portraitZDanmakuPresenter.n.LJIIJ();
                    portraitZDanmakuPresenter.o.LJIIJ();
                }
            }

            @Override // X.InterfaceC1601960rgF
            public final void LIZIZ(Danmaku danmaku) {
                InterfaceC1773006qD interfaceC1773006qDLJIIJ;
                C1598820rbB danmaku2 = (C1598820rbB) danmaku;
                Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
                PortraitZDanmakuPresenter portraitZDanmakuPresenter = this.LIZ.i;
                if (portraitZDanmakuPresenter != null) {
                    DanmakuType danmakuTypeLJIIIIZZ = danmaku2.LJIIIIZZ();
                    DanmakuType danmakuType = DanmakuType.Official;
                    if (danmakuTypeLJIIIIZZ == danmakuType) {
                        portraitZDanmakuPresenter.j.add(danmaku2);
                    }
                    if (danmaku2.LJIIIIZZ() == danmakuType && (interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ()) != null) {
                        HashMap map = new HashMap();
                        map.put("position", "live");
                        map.put("position_page", "official_danmu");
                        map.put("resource_scene", "logo");
                        interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_show", "official_danmu", null, map);
                    }
                    if (danmaku2.LJIIIIZZ() == DanmakuType.Privilege) {
                        DanmakuMonitor.LIZLLL(2, Long.valueOf(danmaku2.LJII().a));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1591370rPA.LIZJ(PSRoomStatValueNode.PortraitDanmakuShowCount);
                    if (danmaku2.LIZIZ().LJ(PrivilegeDanmakuType.class) != null) {
                        C1591370rPA.LIZJ(PSRoomStatValueNode.PaidDanmakuShowCount);
                    }
                    if (danmaku2.LJI().c > 0) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - danmaku2.LJI().c;
                        C1591380rPB.LIZ(PSRealtimeIndicatorNode.PortraitDanmakuShowDelay, jCurrentTimeMillis2);
                        int i = C1598670raw.LIZ[danmaku2.LJIIIIZZ().ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                C1591370rPA.LIZIZ(PSRoomIndicatorNode.PortraitAdminDanmakuShowDelay, jCurrentTimeMillis2);
                            }
                        } else {
                            C1591370rPA.LIZIZ(PSRoomIndicatorNode.PortraitPrivilegeDanmakuShowDelay, jCurrentTimeMillis2);
                        }
                    }
                    C1594010rTQ c1594010rTQ = (C1594010rTQ) danmaku2.LIZIZ().LJ(C1594010rTQ.class);
                    if (c1594010rTQ != null) {
                        C1593990rTO.LIZ(c1594010rTQ, jCurrentTimeMillis);
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1593270rSE
    public final String Bc() {
        if (C1593260rSD.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PortraitZDanmakuWidget");
            sb.append(" GONE");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            C1601800rfz<C1600910reY> c1601800rfz = this.j;
            if (c1601800rfz != null) {
                c1601800rfz.LIZIZ();
            }
            C1601800rfz<C1600910reY> c1601800rfz2 = this.j;
            if (c1601800rfz2 != null) {
                c1601800rfz2.LIZLLL();
            }
            return "PortraitZDanmakuWidget";
        }
        return null;
    }

    @Override // X.InterfaceC1593270rSE
    public final String Wb() {
        if (C1593260rSD.LIZ()) {
            C1601800rfz<C1600910reY> c1601800rfz = this.j;
            if (c1601800rfz != null) {
                c1601800rfz.LJFF();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PortraitZDanmakuWidget");
            sb.append(" SHOW");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            return "PortraitZDanmakuWidget";
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LJ();
        }
        this.h.clear();
        PortraitZDanmakuPresenter portraitZDanmakuPresenter = this.i;
        if (portraitZDanmakuPresenter != null) {
            portraitZDanmakuPresenter.detachView();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        this.a = Boolean.FALSE;
        BarrageWidgetContext barrageWidgetContext = this.g;
        if (barrageWidgetContext != null && (!barrageWidgetContext.isCleared())) {
            C1599510rcI value = barrageWidgetContext.al1().getValue();
            if (value != null) {
                value.a = 255;
            }
            barrageWidgetContext.dl1().setValue(null);
        }
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [X.04Sw, X.0req] */
    public final void Ig() {
        RenderEngineView renderEngineView = this.b;
        if (renderEngineView == null) {
            return;
        }
        BarrageWidgetContext barrageWidgetContext = this.g;
        int iLJJI = C1621630sBy.LJJI();
        C1600930rea c1600930rea = new C1600930rea(iLJJI / 5000, iLJJI, C1621630sBy.LIZJ(60.0f), C1621630sBy.LIZJ(24.0f), UtilityKotlinExtentionsKt.LJIIJ(2), 5000);
        this.d.LIZ(c1600930rea.LJI);
        C1601170rey c1601170rey = new C1601170rey(c1600930rea, C1621630sBy.LJIL());
        ?? r15 = new InterfaceC1144304Sw() { // from class: X.0req
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.e;
            }
        };
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.0ren
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.c;
            }
        };
        InterfaceC1144304Sw interfaceC1144304Sw2 = new InterfaceC1144304Sw() { // from class: X.0rep
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.d;
            }
        };
        InterfaceC1144304Sw interfaceC1144304Sw3 = new InterfaceC1144304Sw() { // from class: X.0reo
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.f;
            }
        };
        C1600880reV c1600880reV = new C1600880reV(c1601170rey, interfaceC1144304Sw2, r15, false, 24);
        InterfaceC1601310rfC<C1600910reY> interfaceC1601310rfC = new InterfaceC1601310rfC<C1600910reY>() { // from class: X.0rew
            @Override // X.InterfaceC1601310rfC
            public final C1600910reY LIZ() {
                return new C1600910reY();
            }
        };
        C1600820reP c1600820reP = new C1600820reP();
        C1600630re6 c1600630re6 = new C1600630re6();
        Object value = DanmakuCacheProviders.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1600630re6.LIZIZ(C1598170ra8.class, new C1599980rd3((View) value, interfaceC1144304Sw, barrageWidgetContext));
        Object value2 = DanmakuCacheProviders.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        c1600630re6.LIZIZ(C1598800rb9.class, new C1600220rdR((View) value2, interfaceC1144304Sw3, barrageWidgetContext));
        Object value3 = DanmakuCacheProviders.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        c1600630re6.LIZIZ(C1594050rTU.class, new C1600180rdN((View) value3, r15, barrageWidgetContext));
        Object value4 = DanmakuCacheProviders.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        Object value5 = DanmakuCacheProviders.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        c1600630re6.LIZIZ(C1598160ra7.class, new C1600010rd6((View) value4, (View) value5, interfaceC1144304Sw2, barrageWidgetContext));
        c1600630re6.LIZIZ = c1600820reP;
        Executor THREAD_POOL_EXECUTOR = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        Intrinsics.checkNotNullExpressionValue(THREAD_POOL_EXECUTOR, "THREAD_POOL_EXECUTOR");
        c1600630re6.LIZLLL = THREAD_POOL_EXECUTOR;
        c1600630re6.LIZ = new C1601020rej("Portrait");
        C1601800rfz<C1600910reY> c1601800rfzLIZ = c1600630re6.LIZ(renderEngineView, interfaceC1601310rfC, c1600880reV);
        this.j = c1601800rfzLIZ;
        c1601800rfzLIZ.LJI.LJII = this.k;
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.a = bool;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        C1601800rfz<C1600910reY> c1601800rfz;
        super.onExitClear(i);
        if (i == 16 && (c1601800rfz = this.j) != null) {
            c1601800rfz.LJFF();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        super.onEnterClear(i);
        if (i == 16) {
            C1601800rfz<C1600910reY> c1601800rfz = this.j;
            if (c1601800rfz != null) {
                c1601800rfz.LIZIZ();
            }
            C1601800rfz<C1600910reY> c1601800rfz2 = this.j;
            if (c1601800rfz2 != null) {
                c1601800rfz2.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC1598010rZs
    public final int B70(IDanmakuRichTextMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = this.e.LJ.LIZ;
        if (message instanceof IScreenMessage) {
            return this.c.LIZLLL.LIZ;
        }
        if (!(message instanceof IPrivilegeScreenChatMessage)) {
            return i;
        }
        return this.d.LIZLLL.LIZ;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        IRoomContextService dataService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyU9;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTb;
        Observable<Boolean> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue;
        this.b = (RenderEngineView) findViewById(R.id.vzq);
        this.e.LIZ(2, isScreenPortrait());
        C1600270rdW c1600270rdW = this.d;
        c1600270rdW.getClass();
        c1600270rdW.LJ = new int[]{0, 1};
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext2 = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtTb = roomDataContext2.tb()) != null && (observableOnValueChanged2 = interfaceC1162204ZtTb.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 936), 417));
        }
        if (LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE.INSTANCE.getValue().booleanValue() && PadConfigUtils.LIZ() && (dataService = getDataService()) != null && (roomDataContext = dataService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162704ZyU9 = roomDataContext.U9()) != null && (observableOnValueChanged = interfaceC1162704ZyU9.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 937), 417))) != null) {
            this.h.add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        if (PerformanceTestSettings.TEST_DISABLE_BARRAGE.getValue().booleanValue()) {
            return;
        }
        if (getRoomContext() != null) {
            this.g = C1598590rao.LIZ(this.dataCenter, getRoomContext());
        } else {
            C1598200raB.LIZ("roomContext is null");
        }
        BarrageWidgetContext barrageWidgetContext = this.g;
        if (barrageWidgetContext != null && !barrageWidgetContext.isCleared()) {
            C951570alE c951570alE = barrageWidgetContext.c;
            KProperty<?>[] kPropertyArr = BarrageWidgetContext.B;
            ((InterfaceC1162304Zu) c951570alE.LIZ(barrageWidgetContext, kPropertyArr[1])).setValue(this.c);
            ((InterfaceC1162304Zu) barrageWidgetContext.f.LIZ(barrageWidgetContext, kPropertyArr[4])).setValue(this.d);
            barrageWidgetContext.bl1().setValue(this.f);
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) barrageWidgetContext.i.LIZ(barrageWidgetContext, kPropertyArr[7]);
            isScreenPortrait();
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
            }
            interfaceC1162304Zu.setValue(new C1601480rfT());
            C1599510rcI value = barrageWidgetContext.al1().getValue();
            if (value != null) {
                value.a = 255;
            }
            barrageWidgetContext.dl1().setValue(this.contentView);
        } else {
            C1598200raB.LIZ("mBarrageWidgetContext is null");
        }
        Ig();
        PortraitZDanmakuPresenter portraitZDanmakuPresenter = new PortraitZDanmakuPresenter();
        this.i = portraitZDanmakuPresenter;
        portraitZDanmakuPresenter.attachView(this);
        BarrageWidgetContext barrageWidgetContext2 = this.g;
        if (barrageWidgetContext2 != null && (interfaceC1162204ZtJZ0 = barrageWidgetContext2.jZ0()) != null && (observableOnValueChanged = interfaceC1162204ZtJZ0.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 938), 417));
        }
    }

    @Override // X.InterfaceC1598010rZs
    public final void AT(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int iLIZJ;
        RenderEngineView renderEngineView = this.b;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (renderEngineView != null) {
            layoutParams = renderEngineView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (!z) {
            iLIZJ = C1621630sBy.LIZJ(112.0f);
        } else {
            iLIZJ = C1621630sBy.LIZJ(96.0f);
        }
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = i + iLIZJ;
        }
        RenderEngineView renderEngineView2 = this.b;
        if (renderEngineView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderEngineView2, layoutParams2);
        }
    }

    @Override // X.InterfaceC1598010rZs
    public final void LJLI(Object danmakuData, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuData, "danmakuData");
        if (new SettingKey<Boolean>() { // from class: X.081j
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ALogger.e("PortraitZDanmakuWidget", "sendDanmaku called but blocked by setting");
            return;
        }
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LIZ(danmakuData, z);
        }
    }
}
