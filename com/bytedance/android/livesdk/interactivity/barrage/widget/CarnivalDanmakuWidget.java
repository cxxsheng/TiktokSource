package com.bytedance.android.livesdk.interactivity.barrage.widget;

import X.AbstractC1579410r5s;
import X.AbstractC1600840reR;
import X.AbstractC1601100rer;
import X.C061G;
import X.C06C7;
import X.C1486650ogG;
import X.C1503405np;
import X.C1577850r3M;
import X.C1577860r3N;
import X.C1593530rSe;
import X.C1598090ra0;
import X.C1598590rao;
import X.C1599150rbi;
import X.C1599540rcL;
import X.C1600290rdY;
import X.C1600330rdc;
import X.C1600680reB;
import X.C1600910reY;
import X.C1601180rez;
import X.C1601250rf6;
import X.C1601290rfA;
import X.C1601340rfF;
import X.C1601800rfz;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1869107Dq;
import X.C270180Abd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1579420r5t;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1599280rbv;
import X.InterfaceC1599330rc0;
import X.InterfaceC1601960rgF;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.InterfaceC915640ZpH;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.barrage.view.CarnivalRenderEngineView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class CarnivalDanmakuWidget extends MiddlewareRoomWidget implements Observer<KVData>, InterfaceC1599280rbv {
    public static boolean P;
    public int F;
    public int H;
    public final C1600680reB I;

    /* renamed from: J, reason: collision with root package name */
    public C1600290rdY f6590J;
    public InterfaceC1599330rc0 K;
    public float L;
    public float M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f6591O;
    public BarrageWidgetContext a;
    public boolean f;
    public C1601800rfz<C1600910reY> k;
    public AbstractC1600840reR<C1600910reY> l;
    public CarnivalDanmakuPresenter n;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6593t;
    public boolean u;
    public Pair<Integer, Integer> v;
    public int b = UtilityKotlinExtentionsKt.LJIIJ(BalanceExecutionNormalLow.ID);
    public final int c = UtilityKotlinExtentionsKt.LJIIJ(30);
    public int d = C1601180rez.LIZ;
    public int e = C1601180rez.LIZJ;
    public final C1599150rbi g = new C1599150rbi();
    public final CompositeDisposable h = new CompositeDisposable();
    public final Boolean i = new SettingKey<Boolean>() { // from class: X.081l
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 227));

    /* renamed from: m, reason: collision with root package name */
    public final C1599540rcL f6592m = new InterfaceC1601960rgF<C1600910reY>() { // from class: X.0rcL
        @Override // X.InterfaceC1601960rgF
        public final void LIZ(Danmaku danmaku) {
            C1600910reY danmaku2 = (C1600910reY) danmaku;
            Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
            CarnivalDanmakuPresenter carnivalDanmakuPresenter = this.LIZ.n;
            if (carnivalDanmakuPresenter != null) {
                carnivalDanmakuPresenter.LJJLI(danmaku2);
            }
        }

        @Override // X.InterfaceC1601960rgF
        public final void LIZIZ(Danmaku danmaku) {
            Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            if (this.LIZ.n != null) {
                RenderEntity renderEntityLIZIZ = danmaku.LIZIZ();
                Intrinsics.checkNotNullParameter(renderEntityLIZIZ, "<this>");
                InterfaceC1599550rcM interfaceC1599550rcM = (InterfaceC1599550rcM) renderEntityLIZIZ.LJ(InterfaceC1599550rcM.class);
                if (interfaceC1599550rcM != null) {
                    interfaceC1599550rcM.LIZIZ(renderEntityLIZIZ);
                }
            }
        }
    };
    public boolean o = true;
    public boolean p = true;
    public float w = 1.0f;
    public float x = 1.0f;
    public float y = 1.0f;
    public float z = 1.0f;
    public float A = 1.0f;
    public final int B = UtilityKotlinExtentionsKt.LJIIJ(61);
    public final int C = UtilityKotlinExtentionsKt.LJIIJ(55);
    public final int D = UtilityKotlinExtentionsKt.LJIIJ(6);
    public final int E = UtilityKotlinExtentionsKt.LJIIJ(45);
    public final Boolean G = new SettingKey<Boolean>() { // from class: X.081h
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1b;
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
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            c1601800rfz.LJFF();
        }
    }

    @Override // X.InterfaceC1599280rbv
    public final void LLLFFI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            c1601800rfz.LIZIZ();
        }
    }

    @Override // X.InterfaceC1599280rbv
    public final void wg() {
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            c1601800rfz.LIZLLL();
        }
    }

    public final CarnivalRenderEngineView Jg() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CarnivalRenderEngineView) value;
    }

    @Override // X.InterfaceC1599280rbv
    public final int Jh0() {
        C1600330rdc c1600330rdc;
        C1600290rdY c1600290rdY = this.f6590J;
        if (c1600290rdY != null && (c1600330rdc = c1600290rdY.LJ) != null) {
            return c1600330rdc.LIZIZ;
        }
        return 0;
    }

    @Override // X.InterfaceC1599280rbv
    public final int LLIIJI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            return c1601800rfz.LIZJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1599280rbv
    public final int getFontSize() {
        C1600330rdc c1600330rdc;
        C1600290rdY c1600290rdY = this.f6590J;
        if (c1600290rdY != null && (c1600330rdc = c1600290rdY.LJ) != null) {
            return c1600330rdc.LIZ;
        }
        return 0;
    }

    public final IRoom getRoom() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    public final void Kg() {
        zh();
        xh();
        uh(this.F);
        Object obj = this.dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        th(((Number) obj).intValue());
        ALogger.i("CARNIVAL_MESSAGE", "widget notify start");
        CarnivalDanmakuPresenter carnivalDanmakuPresenter = this.n;
        if (carnivalDanmakuPresenter != null) {
            carnivalDanmakuPresenter.LJJLIIIIJ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.K = null;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            c1601800rfz.LJ();
        }
        this.h.dispose();
        CarnivalDanmakuPresenter carnivalDanmakuPresenter = this.n;
        if (carnivalDanmakuPresenter != null) {
            carnivalDanmakuPresenter.detachView();
        }
    }

    public final void wh() {
        int i;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtCl1;
        float f;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        boolean z = false;
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        boolean zLIZ = C270180Abd.LIZ(num.intValue(), 4);
        boolean zLIZ2 = C270180Abd.LIZ(num.intValue(), 64);
        if (!zLIZ && !zLIZ2 && !this.f6593t) {
            i = C1601180rez.LIZJ;
        } else {
            z = true;
            i = C1601180rez.LIZLLL;
        }
        this.e = i;
        BarrageWidgetContext barrageWidgetContext = this.a;
        if (barrageWidgetContext != null && (interfaceC1162204ZtCl1 = barrageWidgetContext.cl1()) != null) {
            if (z) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            interfaceC1162204ZtCl1.setValue(Float.valueOf(f));
        }
    }

    public final void xh() {
        int i;
        this.y = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Bc().LIZIZ;
        this.z = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Bc().LIZJ;
        this.A = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Bc().LIZ;
        ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Bc().getClass();
        float f = this.A;
        if (this.f) {
            i = this.r;
        } else {
            i = 0;
        }
        this.d = ((int) (f + i)) + this.c;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0rcL] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0reB] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0reN] */
    public CarnivalDanmakuWidget() {
        final ?? r1 = new InterfaceC1579420r5t<AbstractC1601100rer>() { // from class: X.0reN
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                ViewGroup viewGroup = this.LIZ.containerView;
                if (viewGroup != null) {
                    viewGroup.setAlpha(1.0f);
                }
                this.LIZ.Lg("carnival danmaku show");
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                ViewGroup viewGroup = this.LIZ.containerView;
                if (viewGroup != null) {
                    viewGroup.setAlpha(0.0f);
                }
                this.LIZ.Lg("carnival danmaku hide");
            }
        };
        this.I = new AbstractC1579410r5s<AbstractC1601100rer>(r1) { // from class: X.0reB
            public final Set<AbstractC1601100rer> LJFF = SetsKt__SetsKt.setOf((Object[]) new AbstractC1601100rer[]{new AbstractC1601100rer() { // from class: X.0rfG
                public static final String LIZJ = "HiBoard";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }, C1601290rfA.LIZIZ, new AbstractC1601100rer() { // from class: X.0rfB
                public static final String LIZJ = "PublicScreenStretch";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }, C1601340rfF.LIZIZ});
            public final Set<AbstractC1601100rer> LJI = SetsKt__SetsKt.emptySet();

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1601100rer> LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1601100rer> LIZJ() {
                return this.LJI;
            }
        };
        this.L = 1.0f;
        this.M = 1.0f;
        C1621630sBy.LJJI();
        C1621630sBy.LJIL();
    }

    public final void zh() {
        int width;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<WeakReference<ViewGroup>> interfaceC1162704ZyRa;
        WeakReference<ViewGroup> value;
        ViewGroup viewGroup;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162704Zy<WeakReference<ViewGroup>> interfaceC1162704ZyRa2;
        WeakReference<ViewGroup> value2;
        ViewGroup viewGroup2;
        float width2;
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        ILivePlayerClient iLivePlayerClientCurrentClient = null;
        if (iInteractivityInjectService != null && (iLivePlayerClientCurrentClient = iInteractivityInjectService.currentClient()) != null) {
            this.v = iLivePlayerClientCurrentClient.getVideoSize();
        }
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f = zBooleanValue;
        if (!zBooleanValue) {
            if (iLivePlayerClientCurrentClient != null && iLivePlayerClientCurrentClient.getRenderView() != null) {
                IRenderView renderView = iLivePlayerClientCurrentClient.getRenderView();
                float height = 1.0f;
                if (renderView != null) {
                    width2 = renderView.getWidth();
                } else {
                    width2 = 1.0f;
                }
                this.w = width2;
                IRenderView renderView2 = iLivePlayerClientCurrentClient.getRenderView();
                if (renderView2 != null) {
                    height = renderView2.getHeight();
                }
                this.x = height;
                return;
            }
            return;
        }
        BarrageWidgetContext barrageWidgetContext = this.a;
        int height2 = 0;
        if ((barrageWidgetContext != null && barrageWidgetContext.isCleared()) || this.a == null) {
            return;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162704ZyRa2 = roomDataContext2.Ra()) != null && (value2 = interfaceC1162704ZyRa2.getValue()) != null && (viewGroup2 = value2.get()) != null) {
            width = viewGroup2.getWidth();
        } else {
            width = 0;
        }
        this.w = width;
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162704ZyRa = roomDataContext.Ra()) != null && (value = interfaceC1162704ZyRa.getValue()) != null && (viewGroup = value.get()) != null) {
            height2 = viewGroup.getHeight();
        }
        this.x = height2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        int iLIZ;
        Disposable disposableSubscribe;
        IBaseStreamUrl streamUrl;
        super.onCreate();
        C1627510sLS roomContext = getRoomContext();
        if (roomContext == null || this.dataCenter == null) {
            return;
        }
        Boolean value = C1601250rf6.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.q = value.booleanValue();
        BarrageWidgetContext barrageWidgetContextLIZ = C1598590rao.LIZ(this.dataCenter, roomContext);
        this.a = barrageWidgetContextLIZ;
        if (barrageWidgetContextLIZ == null) {
            return;
        }
        this.r = C1503405np.LIZ(this.context);
        if (C1503405np.LIZJ()) {
            iLIZ = C1503405np.LIZ(this.context);
        } else {
            iLIZ = 0;
        }
        this.s = iLIZ;
        CarnivalDanmakuPresenter carnivalDanmakuPresenter = new CarnivalDanmakuPresenter(barrageWidgetContextLIZ);
        this.n = carnivalDanmakuPresenter;
        carnivalDanmakuPresenter.attachView(this);
        barrageWidgetContextLIZ.Zk1().setValue(this.g);
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        Intrinsics.checkNotNull(barrageSettingLIZ);
        this.f6590J = new C1600290rdY(barrageSettingLIZ.getBarrageArea(), barrageSettingLIZ.getFontSize(), barrageSettingLIZ.getAlpha());
        IRoom room = getRoom();
        if (room != null && ((streamUrl = room.getStreamUrl()) == null || streamUrl.getStreamOrientation() == 2)) {
            this.f6593t = true;
        }
        if (this.q) {
            Jg().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#34FFD200"));
            Jg().setDebug(Boolean.valueOf(this.q));
        }
        CarnivalRenderEngineView carnivalRenderEngineViewJg = Jg();
        Boolean value2 = new SettingKey<Boolean>() { // from class: X.0rf8
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        carnivalRenderEngineViewJg.setEnableEdgeBlur(value2.booleanValue());
        Jg().setClickable(false);
        this.dataCenter.observe("data_keyboard_status_douyin", this);
        this.dataCenter.observe("cmd_pk_state_change", this);
        this.dataCenter.observe("data_link_state", this);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("cmd_normal_gift_layout_after_adjust_pos", this);
        dataCenter.observe("cmd_change_interactivity_component_visibility", this);
        TimonTransmit.android_view_View_post(this.containerView, new Runnable() { // from class: X.0re9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CarnivalDanmakuWidget carnivalDanmakuWidget = this.a;
                carnivalDanmakuWidget.b = carnivalDanmakuWidget.Jg().getHeight();
                int i = (C1601180rez.LIZIZ + C1601180rez.LIZJ) * 3;
                CarnivalDanmakuWidget carnivalDanmakuWidget2 = this.a;
                int i2 = i + (-carnivalDanmakuWidget2.b);
                if (i2 > 0) {
                    ViewGroup.LayoutParams layoutParams = carnivalDanmakuWidget2.Jg().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.bottomMargin -= i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.Jg(), layoutParams2);
                    this.a.b += i2;
                }
            }
        });
        zh();
        Boolean value3 = C06C7.LIZ.getValue();
        if (!barrageWidgetContextLIZ.isCleared()) {
            Observable<Boolean> observableOnValueChanged = barrageWidgetContextLIZ.jZ0().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged = observableOnValueChanged.startWith((Observable<Boolean>) barrageWidgetContextLIZ.jZ0().getValue());
            }
            Disposable disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 526), 275));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            if (value3.booleanValue() && barrageWidgetContextLIZ.y2().getValue().booleanValue()) {
                Kg();
            }
            Disposable disposableSubscribe3 = barrageWidgetContextLIZ.y2().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 272));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            LJ(C1601340rfF.LIZIZ, true ^ barrageWidgetContextLIZ.xH().getValue().booleanValue());
            Disposable disposableSubscribe4 = barrageWidgetContextLIZ.xH().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 274));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
            Disposable disposableSubscribe5 = barrageWidgetContextLIZ.Nu().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 273));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
            if (this.G.booleanValue() && (disposableSubscribe = barrageWidgetContextLIZ.zD0().onValueChanged().map(new AFunctionS464S0100000_32((Function1) new ALambdaS890S0100000_6(barrageWidgetContextLIZ, 568), 22)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 770), 275))) != null) {
                this.h.add(disposableSubscribe);
            }
            this.h.add(disposableSubscribe2);
            this.h.add(disposableSubscribe3);
            this.h.add(disposableSubscribe4);
            this.h.add(disposableSubscribe5);
            barrageWidgetContextLIZ.uw0().LIZ(new ALambdaS916S0100000_32(this, 522));
        }
        Boolean value4 = new SettingKey<Boolean>() { // from class: X.0rf7
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        this.p = value4.booleanValue();
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null) {
            CompositeDisposable compositeDisposable = this.h;
            Observable<C1598090ra0> observableOnValueChanged2 = c1593530rSeLIZ.Zk1().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged2 = observableOnValueChanged2.startWith((Observable<C1598090ra0>) c1593530rSeLIZ.Zk1().getValue());
            }
            compositeDisposable.add(observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 523), 275)));
            CompositeDisposable compositeDisposable2 = this.h;
            Observable<C1598090ra0> observableOnValueChanged3 = c1593530rSeLIZ.fl1().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged3 = observableOnValueChanged3.startWith((Observable<C1598090ra0>) c1593530rSeLIZ.fl1().getValue());
            }
            compositeDisposable2.add(observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 524), 275)));
            this.h.add(c1593530rSeLIZ.kl1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 525), 275)));
            CompositeDisposable compositeDisposable3 = this.h;
            Observable<C1598090ra0> observableOnValueChanged4 = c1593530rSeLIZ.cl1().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged4 = observableOnValueChanged4.startWith((Observable<C1598090ra0>) c1593530rSeLIZ.cl1().getValue());
            }
            compositeDisposable3.add(observableOnValueChanged4.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 520), 275)));
            CompositeDisposable compositeDisposable4 = this.h;
            Observable<C1598090ra0> observableOnValueChanged5 = c1593530rSeLIZ.ml1().onValueChanged();
            if (value3.booleanValue()) {
                observableOnValueChanged5 = observableOnValueChanged5.startWith((Observable<C1598090ra0>) c1593530rSeLIZ.ml1().getValue());
            }
            compositeDisposable4.add(observableOnValueChanged5.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 521), 275)));
        }
        Object obj = this.dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        th(((Number) obj).intValue());
    }

    public final void Lg(String str) {
        if (PublicScreenStyleHelper.LJIILJJIL || C1869107Dq.LIZ().LIZ) {
            PublicScreenStyleHelper.LJII(str);
        }
    }

    @Override // X.InterfaceC1599280rbv
    public final void Om0(int i) {
        AbstractC1600840reR<C1600910reY> abstractC1600840reR;
        if (P && (abstractC1600840reR = this.l) != null) {
            abstractC1600840reR.LIZJ(i);
        }
    }

    public final void vh(final InterfaceC915640ZpH interfaceC915640ZpH) {
        if (interfaceC915640ZpH != null && this.l != null) {
            TimonTransmit.android_view_View_post(Jg(), new Runnable() { // from class: X.0rfg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float[] fArr;
                    boolean z;
                    RectF rectF = new RectF(0.0f, 0.0f, this.a.Jg().getWidth(), this.a.Jg().getHeight());
                    float fLJFF = interfaceC915640ZpH.LJFF();
                    Matrix matrix = C1601720rfr.LIZ;
                    if (fLJFF != 0.0f && rectF.width() != 0.0f && rectF.height() != 0.0f) {
                        Matrix matrix2 = C1601720rfr.LIZ;
                        matrix2.reset();
                        matrix2.setRotate(fLJFF);
                        float f = rectF.left;
                        float f2 = rectF.top;
                        float f3 = rectF.right;
                        float f4 = rectF.bottom;
                        matrix2.mapPoints(new float[]{f, f2, f3, f2, f3, f4, f, f4});
                        RectF rectF2 = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
                        int i = 1;
                        do {
                            float fRound = Math.round(r6[i - 1] * 10.0f) / 10.0f;
                            float fRound2 = Math.round(r6[i] * 10.0f) / 10.0f;
                            float f5 = rectF2.left;
                            if (fRound < f5) {
                                f5 = fRound;
                            }
                            rectF2.left = f5;
                            float f6 = rectF2.top;
                            if (fRound2 < f6) {
                                f6 = fRound2;
                            }
                            rectF2.top = f6;
                            float f7 = rectF2.right;
                            if (fRound <= f7) {
                                fRound = f7;
                            }
                            rectF2.right = fRound;
                            float f8 = rectF2.bottom;
                            if (fRound2 <= f8) {
                                fRound2 = f8;
                            }
                            rectF2.bottom = fRound2;
                            i += 2;
                        } while (i < 8);
                        rectF2.sort();
                        fArr = new float[]{rectF2.width() / (rectF.right - rectF.left), rectF2.height() / (rectF.bottom - rectF.top)};
                    } else {
                        fArr = new float[]{1.0f, 1.0f};
                    }
                    this.a.M = Math.max(1.0f, fArr[0]);
                    this.a.L = Math.max(1.0f, fArr[1]);
                    int width = (int) ((this.a.Jg().getWidth() / ((int) UtilityKotlinExtentionsKt.LJIIIZ(Math.max(interfaceC915640ZpH.LIZLLL(), 800L) / 10.0f))) * 1000);
                    float width2 = this.a.Jg().getWidth();
                    CarnivalDanmakuWidget carnivalDanmakuWidget = this.a;
                    int i2 = (int) (width2 * carnivalDanmakuWidget.M);
                    float height = carnivalDanmakuWidget.Jg().getHeight();
                    CarnivalDanmakuWidget carnivalDanmakuWidget2 = this.a;
                    int i3 = (int) (height * carnivalDanmakuWidget2.L);
                    int i4 = carnivalDanmakuWidget2.e;
                    int i5 = C1601180rez.LIZIZ;
                    if (interfaceC915640ZpH.LJIILIIL() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1600980ref c1600980ref = new C1600980ref(i2, i3, i4, i5, width, z);
                    AbstractC1600840reR<C1600910reY> abstractC1600840reR = this.a.l;
                    if (abstractC1600840reR != null) {
                        abstractC1600840reR.LIZIZ(c1600980ref);
                    }
                    this.a.Jg().setAngle(interfaceC915640ZpH.LJFF());
                    this.a.Jg().setRealWidth((int) (this.a.Jg().getWidth() * this.a.M));
                    this.a.Jg().setRealHeight((int) (this.a.Jg().getHeight() * this.a.L));
                }
            });
        }
    }

    public final void th(int i) {
        boolean z;
        boolean z2;
        InterfaceC1599330rc0 interfaceC1599330rc0;
        boolean z3 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZ = C270180Abd.LIZ(i, 4);
        boolean zLIZ2 = C270180Abd.LIZ(i, 2);
        if (z || ((zLIZ && this.p) || (zLIZ2 && (this.f || this.H == 0)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o = z2;
        Jg().setEnableMask(this.o);
        CarnivalRenderEngineView carnivalRenderEngineViewJg = Jg();
        if (!new SettingKey<Boolean>() { // from class: X.0rf5
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || ((interfaceC1599330rc0 = this.K) != null && interfaceC1599330rc0.LIZ())) {
            z3 = false;
        }
        carnivalRenderEngineViewJg.setCanDrawDanmakuEdge(z3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        C1577850r3M c1577850r3MLIZIZ;
        LinkCrossRoomEvent linkCrossRoomEvent;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            Object obj2 = null;
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change") && (linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData()) != null) {
                        if (linkCrossRoomEvent.LIZ == 0) {
                            xh();
                        }
                        wh();
                        break;
                    }
                    break;
                case -826138222:
                    if (key.equals("cmd_change_interactivity_component_visibility")) {
                        Object data = kVData.getData();
                        if (data instanceof C1577860r3N) {
                            obj2 = data;
                        }
                        C1577860r3N c1577860r3N = (C1577860r3N) obj2;
                        if (c1577860r3N != null && (c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1601100rer.class)) != null) {
                            LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
                            break;
                        }
                    }
                    break;
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin")) {
                        C1600680reB c1600680reB = this.I;
                        C1601290rfA c1601290rfA = C1601290rfA.LIZIZ;
                        Boolean bool = Boolean.FALSE;
                        Object data2 = kVData.getData();
                        if (data2 instanceof Boolean) {
                            obj2 = data2;
                        }
                        Boolean bool2 = (Boolean) obj2;
                        if (bool2 != null) {
                            bool = bool2;
                        }
                        c1600680reB.LJ(c1601290rfA, bool.booleanValue());
                        break;
                    }
                    break;
                case 872172481:
                    if (key.equals("data_link_state")) {
                        int iIntValue = 0;
                        Integer num2 = (Integer) kVData.getData(0);
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                        th(iIntValue);
                        break;
                    }
                    break;
                case 1357974048:
                    if (key.equals("cmd_normal_gift_layout_after_adjust_pos") && (num = (Integer) kVData.getData()) != null) {
                        uh(num.intValue());
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(int r9) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget.uh(int):void");
    }

    @Override // X.InterfaceC1599280rbv
    public final void LJLI(Object danmakuData, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuData, "danmakuData");
        C1601800rfz<C1600910reY> c1601800rfz = this.k;
        if (c1601800rfz != null) {
            c1601800rfz.LIZ(danmakuData, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair Ig(float r10, float r11, float r12, float r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget.Ig(float, float, float, float, int, int):kotlin.Pair");
    }
}
