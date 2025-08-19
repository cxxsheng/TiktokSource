package com.bytedance.android.livesdk.interactivity.zdanmaku.widget;

import X.C06RT;
import X.C077L;
import X.C078W;
import X.C0IS7;
import X.C1598410raW;
import X.C1598590rao;
import X.C1598610raq;
import X.C1598740rb3;
import X.C1598750rb4;
import X.C1599510rcI;
import X.C1600270rdW;
import X.C1600290rdY;
import X.C1600300rdZ;
import X.C1600350rde;
import X.C1600370rdg;
import X.C1600390rdi;
import X.C1600650re8;
import X.C1600880reV;
import X.C1600910reY;
import X.C1600930rea;
import X.C1601800rfz;
import X.C1603280riN;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1673506aA;
import X.C1722006hz;
import X.C944410aZg;
import X.C944420aZh;
import X.C951570alE;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1598520rah;
import X.InterfaceC1601960rgF;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IEnterAnimService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.Colorful;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.PrivilegeDanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.LandscapeZDanmakuWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class LandscapeZDanmakuWidget extends MiddlewareRoomWidget implements InterfaceC1598520rah, Observer<KVData> {
    public BarrageWidgetContext c;
    public C1600350rde d;
    public C1600390rdi e;
    public C1600290rdY f;
    public C1600270rdW g;
    public C1600370rdg h;
    public C1600300rdZ i;
    public C1601800rfz<C1600910reY> j;
    public C1600880reV k;

    /* renamed from: m, reason: collision with root package name */
    public C1598410raW f6671m;
    public int n;
    public int o;
    public Disposable q;
    public InterfaceC1144304Sw<C1600270rdW> r;
    public InterfaceC1144304Sw<C1600290rdY> s;
    public final C1598610raq a = new InterfaceC1601960rgF<C1600910reY>() { // from class: X.0raq
        @Override // X.InterfaceC1601960rgF
        public final void LIZ(Danmaku danmaku) {
            C1598820rbB danmaku2 = (C1598820rbB) danmaku;
            Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
            C1598410raW c1598410raW = this.LIZ.f6671m;
            if (c1598410raW != null) {
                if (danmaku2.LJIIIIZZ() == DanmakuType.Gift) {
                    c1598410raW.d.remove(danmaku2);
                } else if (danmaku2.LJIIIIZZ() == DanmakuType.Official) {
                    c1598410raW.f.remove(danmaku2);
                } else {
                    Object obj = Colorful.Single;
                    Object objLJ = danmaku2.LIZIZ().LJ(Colorful.class);
                    if (objLJ != null) {
                        obj = objLJ;
                    }
                    if (obj == Colorful.Multi) {
                        c1598410raW.e.remove(danmaku2);
                    }
                }
                c1598410raW.B.LJIIJ();
                c1598410raW.C.LJIIJJI();
                c1598410raW.x.LJIIJ();
                c1598410raW.y.LJIIJ();
                c1598410raW.A.LJIIJ();
                c1598410raW.z.LJIIJ();
                c1598410raW.D.LJIIJ();
                c1598410raW.v.LJIIJ();
                c1598410raW.w.LJIIJ();
            }
        }

        @Override // X.InterfaceC1601960rgF
        public final void LIZIZ(Danmaku danmaku) throws JSONException {
            C1598730rb2 c1598730rb2;
            INotifyEffectMessage iNotifyEffectMessage;
            IEnterAnimService iEnterAnimService;
            String str;
            String str2;
            String str3;
            InterfaceC1773006qD interfaceC1773006qDLJIIJ;
            C1598820rbB danmaku2 = (C1598820rbB) danmaku;
            Intrinsics.checkNotNullParameter(danmaku2, "danmaku");
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1598410raW c1598410raW = this.LIZ.f6671m;
            if (c1598410raW != null) {
                if (danmaku2.LJIIIIZZ() == DanmakuType.Gift) {
                    c1598410raW.d.add(danmaku2);
                } else if (danmaku2.LJIIIIZZ() == DanmakuType.Official) {
                    c1598410raW.f.add(danmaku2);
                } else {
                    Object obj = Colorful.Single;
                    Object objLJ = danmaku2.LIZIZ().LJ(Colorful.class);
                    if (objLJ != null) {
                        obj = objLJ;
                    }
                    if (obj == Colorful.Multi) {
                        c1598410raW.e.add(danmaku2);
                    }
                }
                if (danmaku2.LJIIIIZZ() == DanmakuType.Talent) {
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    HashMap map = new HashMap();
                    map.put("comment_id", String.valueOf(danmaku2.LJII().a));
                    map.put("vs_comment_type", "star");
                    middlewareLiveLoggerInst.sendLog("livesdk_vs_comment_show", map, new C274780Aj3(), IRoom.class);
                }
                if (danmaku2.LJIIIIZZ() == DanmakuType.Official && (interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ()) != null) {
                    interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_show", "official_danmu", null, null);
                }
                if (danmaku2.LJIIIIZZ() == DanmakuType.Business) {
                    C1598700raz c1598700raz = (C1598700raz) danmaku2.LIZIZ().LJ(C1598700raz.class);
                    Pair[] pairArr = new Pair[3];
                    String str4 = "";
                    if (c1598700raz == null || (str = c1598700raz.a) == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("business_id", str);
                    if (c1598700raz == null || (str2 = c1598700raz.b) == null) {
                        str2 = "";
                    }
                    pairArr[1] = TuplesKt.to("resource_id", str2);
                    if (c1598700raz != null && (str3 = c1598700raz.c) != null) {
                        str4 = str3;
                    }
                    pairArr[2] = TuplesKt.to("resource_scene", str4);
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    InterfaceC1773006qD interfaceC1773006qDLJIIJ2 = C1756906nc.LJIIJ();
                    if (interfaceC1773006qDLJIIJ2 != null) {
                        interfaceC1773006qDLJIIJ2.LIZLLL("activity_ad_show", "comment_screen", null, mapMapOf);
                    }
                }
                if (danmaku2.LJIIIIZZ() == DanmakuType.NotifyEffect && (c1598730rb2 = (C1598730rb2) danmaku2.LIZIZ().LJ(C1598730rb2.class)) != null && (iNotifyEffectMessage = c1598730rb2.a) != null && (iEnterAnimService = (IEnterAnimService) ServiceManager.getService(IEnterAnimService.class)) != null) {
                    iEnterAnimService.logCommonEnterShowEvent(iNotifyEffectMessage);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C1598900rbJ c1598900rbJ = (C1598900rbJ) danmaku2.LIZIZ().LJ(C1598900rbJ.class);
                if (c1598900rbJ != null && !c1598900rbJ.isSelfSendFake() && c1598900rbJ.LIZ() != 0) {
                    if (c1598900rbJ.isSendReview()) {
                        c1598410raW.j++;
                        c1598410raW.k += c1598900rbJ.getReceiveTime() - c1598900rbJ.LIZ();
                        c1598410raW.l += jCurrentTimeMillis2 - c1598900rbJ.getReceiveTime();
                    } else {
                        c1598410raW.f3487m++;
                        c1598410raW.n += c1598900rbJ.getReceiveTime() - c1598900rbJ.LIZ();
                        c1598410raW.o += jCurrentTimeMillis2 - c1598900rbJ.getReceiveTime();
                    }
                }
                if (danmaku2.LJI().a > 0) {
                    C1591380rPB.LIZ(PSRealtimeIndicatorNode.LandscapeDanmakuDispatchAndShowDelay, System.currentTimeMillis() - danmaku2.LJI().a);
                }
                if (danmaku2.LJI().b > 0) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - danmaku2.LJI().b;
                    c1598410raW.p++;
                    c1598410raW.q += jCurrentTimeMillis3 / 1000;
                }
                if (danmaku2.LJI().c > 0) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - danmaku2.LJI().c;
                    C1591380rPB.LIZ(PSRealtimeIndicatorNode.LandscapeDanmakuShowDelay, jCurrentTimeMillis4);
                    int i = C1598880rbH.LIZ[danmaku2.LJIIIIZZ().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            C1591380rPB.LIZ(PSRealtimeIndicatorNode.LandscapeGiftDanmakuShowDelay, jCurrentTimeMillis4);
                        }
                    } else {
                        C1591380rPB.LIZ(PSRealtimeIndicatorNode.LandscapeChatDanmakuShowDelay, jCurrentTimeMillis4);
                    }
                }
                C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuShowCount);
                if (danmaku2.LIZIZ().LJ(PrivilegeDanmakuType.class) != null) {
                    C1591370rPA.LIZJ(PSRoomStatValueNode.PaidDanmakuShowCount);
                }
            }
            if (danmaku2.LJIIIIZZ() == DanmakuType.Privilege) {
                DanmakuMonitor.LIZLLL(2, Long.valueOf(danmaku2.LJII().a));
            }
            C1594010rTQ c1594010rTQ = (C1594010rTQ) danmaku2.LIZIZ().LJ(C1594010rTQ.class);
            if (c1594010rTQ != null) {
                C1578360r4B.LIZ(System.currentTimeMillis() - c1594010rTQ.b, c1594010rTQ.c - c1594010rTQ.b, c1594010rTQ.a, "danmaku");
                C1593990rTO.LIZ(c1594010rTQ, jCurrentTimeMillis);
                if (c1594010rTQ.g && danmaku2.LJIIIIZZ() == DanmakuType.Chat) {
                    C1591070rOg.LIZIZ(InputValueNode.LandscapeSelfChatShowCount);
                }
            }
        }
    };
    public final C1598750rb4 b = C1598740rb3.LIZ.getValue();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 355));
    public final CompositeDisposable p = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e5e;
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

    @Override // X.InterfaceC1598520rah
    public final C1600880reV m60() {
        return this.k;
    }

    @Override // X.InterfaceC1598520rah
    public final void LLJJJJJIL() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LJFF();
        }
    }

    @Override // X.InterfaceC1598520rah
    public final void LLLFFI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LIZIZ();
        }
    }

    @Override // X.InterfaceC1598520rah
    public final void wg() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LIZLLL();
        }
    }

    public final View Ah() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.InterfaceC1598520rah
    public final int LLIIJI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            return c1601800rfz.LIZJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1598520rah
    public final int Od0() {
        C1600930rea c1600930rea;
        C1600880reV c1600880reV = this.k;
        if (c1600880reV != null && (c1600930rea = c1600880reV.LIZJ) != null) {
            return c1600930rea.LJI;
        }
        return 0;
    }

    @Override // X.InterfaceC1598520rah
    public final int Oh1() {
        C1600930rea c1600930rea;
        C1600880reV c1600880reV = this.k;
        if (c1600880reV != null && (c1600930rea = c1600880reV.LIZJ) != null) {
            return c1600930rea.LIZJ;
        }
        return 0;
    }

    @Override // X.InterfaceC1598520rah
    public final boolean q70() {
        C1600350rde c1600350rde = this.d;
        if (c1600350rde == null || !c1600350rde.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1598520rah
    public final C1600290rdY Y20() {
        C1600290rdY c1600290rdY = this.f;
        if (c1600290rdY == null) {
            BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
            Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ, "getValue(...)");
            return uh(barrageSettingLIZ);
        }
        return c1600290rdY;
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

    @Override // X.InterfaceC1598520rah
    public final boolean isScreenPortrait() {
        InterfaceC1591810rPs roomDataContext;
        Boolean boolLJJJJZI;
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (boolLJJJJZI = roomDataContext.LJJJJZI()) != null) {
            return boolLJJJJZI.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1598520rah
    public final boolean y2() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        BarrageWidgetContext barrageWidgetContext = this.c;
        if (barrageWidgetContext == null || (interfaceC1162204ZtJZ0 = barrageWidgetContext.jZ0()) == null || !interfaceC1162204ZtJZ0.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1598520rah
    public final boolean isEnableLandscapeChat() {
        IRoomAuthStatus roomAuthStatus;
        IRoom room;
        IRoomAuthStatus roomAuthStatus2;
        IRoom room2 = getRoom();
        if (room2 != null && (roomAuthStatus = room2.getRoomAuthStatus()) != null && roomAuthStatus.isEnableLandscapeChat() && (room = getRoom()) != null && (roomAuthStatus2 = room.getRoomAuthStatus()) != null && roomAuthStatus2.isEnableChat()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1162704Zy<View> interfaceC1162704ZyDl1;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LJ();
        }
        C1598410raW c1598410raW = this.f6671m;
        if (c1598410raW != null) {
            c1598410raW.detachView();
        }
        this.p.clear();
        BarrageWidgetContext barrageWidgetContext = this.c;
        if (barrageWidgetContext != null && (interfaceC1162704ZyDl1 = barrageWidgetContext.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(null);
        }
    }

    public final void Ch() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJb;
        InterfaceC1162204Zt<Boolean> landscapeDialogState;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext2 = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtHa = roomDataContext2.Ha()) != null) {
            zBooleanValue = interfaceC1162204ZtHa.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null && (landscapeDialogState = iInteractivityInjectService.getLandscapeDialogState(this.dataContext)) != null) {
            zBooleanValue2 = landscapeDialogState.getValue().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        IRoomContextService roomContextService2 = getRoomContextService();
        if (roomContextService2 != null && (roomDataContext = roomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtJb = roomDataContext.Jb()) != null) {
            zBooleanValue3 = interfaceC1162204ZtJb.getValue().booleanValue();
        } else {
            zBooleanValue3 = false;
        }
        if (!zBooleanValue && !zBooleanValue2 && !zBooleanValue3) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setAlpha(1.0f);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setAlpha(0.0f);
    }

    public final C1600930rea xh() {
        int iMax = Math.max(this.o, Math.max(Ah().getWidth(), C1621630sBy.LJJI()));
        this.o = iMax;
        float f = 1000;
        int iMax2 = (int) ((iMax / Math.max(this.b.LIZ(), 1)) * f);
        C1600350rde c1600350rdeKg = this.d;
        if (c1600350rdeKg == null) {
            BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
            Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ, "getValue(...)");
            c1600350rdeKg = Kg(barrageSettingLIZ);
        }
        return new C1600930rea(this.b.LIZ() / f, this.o, this.n, c1600350rdeKg.LJ.LIZ, UtilityKotlinExtentionsKt.LJIIJ(2), iMax2);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zAreEqual;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTb;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        Observable<Boolean> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        InterfaceC1591810rPs roomDataContext3;
        IRoomContextService roomContextService;
        InterfaceC1591810rPs roomDataContext4;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        C1598410raW c1598410raW;
        boolean z;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        C1627510sLS roomContext = getRoomContext();
        if (roomContext == null) {
            return;
        }
        this.c = C1598590rao.LIZ(this.dataCenter, roomContext);
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        Intrinsics.checkNotNull(barrageSettingLIZ);
        this.d = Kg(barrageSettingLIZ);
        this.e = Jg(barrageSettingLIZ);
        this.h = Ig(barrageSettingLIZ);
        C1600270rdW c1600270rdWTh = th(barrageSettingLIZ);
        this.g = c1600270rdWTh;
        c1600270rdWTh.LJ = new int[]{0, 1};
        this.i = Lg(barrageSettingLIZ);
        this.f = uh(barrageSettingLIZ);
        BarrageWidgetContext barrageWidgetContext = this.c;
        int i = 0;
        if (barrageWidgetContext != null) {
            C951570alE c951570alE = barrageWidgetContext.d;
            KProperty<?>[] kPropertyArr = BarrageWidgetContext.B;
            ((InterfaceC1162304Zu) c951570alE.LIZ(barrageWidgetContext, kPropertyArr[2])).setValue(this.d);
            ((InterfaceC1162304Zu) barrageWidgetContext.e.LIZ(barrageWidgetContext, kPropertyArr[3])).setValue(this.e);
            ((InterfaceC1162304Zu) barrageWidgetContext.c.LIZ(barrageWidgetContext, kPropertyArr[1])).setValue(this.h);
            ((InterfaceC1162304Zu) barrageWidgetContext.f.LIZ(barrageWidgetContext, kPropertyArr[4])).setValue(this.g);
            ((InterfaceC1162304Zu) barrageWidgetContext.b.LIZ(barrageWidgetContext, kPropertyArr[0])).setValue(this.f);
            barrageWidgetContext.bl1().setValue(this.i);
            C1599510rcI value2 = barrageWidgetContext.al1().getValue();
            if (value2 != null) {
                value2.a = (int) ((barrageSettingLIZ.getAlpha() / 100) * 255);
            }
            barrageWidgetContext.dl1().setValue(this.contentView);
        }
        C1598410raW c1598410raW2 = new C1598410raW();
        this.f6671m = c1598410raW2;
        c1598410raW2.attachView(this);
        C1598410raW c1598410raW3 = this.f6671m;
        if (c1598410raW3 != null) {
            if (!C944420aZh.LIZ() && barrageSettingLIZ.isLotteryOpen()) {
                z = true;
            } else {
                z = false;
            }
            c1598410raW3.LJJJLZIJ(z);
        }
        C1600350rde c1600350rde = this.d;
        if (c1600350rde != null && (c1598410raW = this.f6671m) != null) {
            c1598410raW.LJJJLL(c1600350rde.LIZ, c1600350rde.LIZIZ);
        }
        TimonTransmit.android_view_View_post(Ah(), new Runnable() { // from class: X.0re5
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r10v1, types: [X.04Sw, X.0reH] */
            /* JADX WARN: Type inference failed for: r12v1, types: [X.0reG] */
            /* JADX WARN: Type inference failed for: r9v1, types: [X.0reF] */
            @Override // java.lang.Runnable
            public final void run() {
                int iLJIL;
                boolean zBooleanValue;
                int i2;
                InterfaceC1162304Zu interfaceC1162304Zu;
                float f;
                InterfaceC1591810rPs roomDataContext5;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJb;
                Observable<Boolean> observableOnValueChanged3;
                Disposable disposableSubscribe;
                InterfaceC1162204Zt<Boolean> landscapeDialogState;
                Disposable disposableLIZ;
                InterfaceC1591810rPs roomDataContext6;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
                Observable<Boolean> observableOnValueChanged4;
                InterfaceC918970Zue interfaceC918970Zue3;
                C06XK c06xkProvideVSPlayerViewControlService;
                C06YB c06ybProvideContext;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
                Disposable disposableLIZ2;
                InterfaceC1591810rPs roomDataContext7;
                Observable<Boolean> observableOnValueChanged5;
                InterfaceC918970Zue interfaceC918970Zue4;
                InterfaceC1591810rPs roomDataContext8;
                Boolean boolIsAnchor;
                InterfaceC1591810rPs roomDataContext9;
                Boolean boolIsAnchor2;
                final LandscapeZDanmakuWidget landscapeZDanmakuWidget = this.a;
                if (landscapeZDanmakuWidget.isViewValid) {
                    C1600350rde c1600350rdeKg = landscapeZDanmakuWidget.d;
                    if (c1600350rdeKg == null) {
                        BarrageSetting barrageSettingLIZ2 = InterfaceC1584170rDY.LIZLLL.LIZ();
                        Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ2, "getValue(...)");
                        c1600350rdeKg = LandscapeZDanmakuWidget.Kg(barrageSettingLIZ2);
                    }
                    if (landscapeZDanmakuWidget.containerView.getHeight() > 0) {
                        iLJIL = landscapeZDanmakuWidget.containerView.getHeight();
                    } else {
                        iLJIL = C1621630sBy.LJIL();
                    }
                    landscapeZDanmakuWidget.n = iLJIL;
                    int iBh = landscapeZDanmakuWidget.Bh(c1600350rdeKg);
                    landscapeZDanmakuWidget.n = iBh;
                    landscapeZDanmakuWidget.zh(iBh, true);
                    int iMax = Math.max(landscapeZDanmakuWidget.o, Math.max(landscapeZDanmakuWidget.Ah().getWidth(), C1621630sBy.LJJI()));
                    landscapeZDanmakuWidget.o = iMax;
                    float f2 = 1000;
                    C1600930rea c1600930rea = new C1600930rea(landscapeZDanmakuWidget.b.LIZ() / f2, landscapeZDanmakuWidget.o, landscapeZDanmakuWidget.n, c1600350rdeKg.LJ.LIZ, UtilityKotlinExtentionsKt.LJIIJ(2), (int) ((iMax / Math.max(landscapeZDanmakuWidget.b.LIZ(), 1)) * f2));
                    C1601170rey c1601170rey = new C1601170rey(c1600930rea, C1621630sBy.LJIL());
                    BarrageSetting barrageSettingLIZ3 = InterfaceC1584170rDY.LIZLLL.LIZ();
                    Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ3, "getValue(...)");
                    C1600270rdW c1600270rdWTh2 = LandscapeZDanmakuWidget.th(barrageSettingLIZ3);
                    landscapeZDanmakuWidget.g = c1600270rdWTh2;
                    c1600270rdWTh2.LIZ(c1600930rea.LJI);
                    C1600290rdY c1600290rdY = landscapeZDanmakuWidget.f;
                    if (c1600290rdY != null) {
                        c1600290rdY.LIZ(c1600930rea.LJI, landscapeZDanmakuWidget.isScreenPortrait());
                    }
                    landscapeZDanmakuWidget.s = new InterfaceC1144304Sw() { // from class: X.0reC
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            LandscapeZDanmakuWidget landscapeZDanmakuWidget2 = landscapeZDanmakuWidget;
                            C1600290rdY c1600290rdY2 = landscapeZDanmakuWidget2.f;
                            if (c1600290rdY2 == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return landscapeZDanmakuWidget2.uh(barrageSettingLIZ4);
                            }
                            return c1600290rdY2;
                        }
                    };
                    ?? r12 = new InterfaceC1144304Sw() { // from class: X.0reG
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            C1600350rde c1600350rde2 = landscapeZDanmakuWidget.d;
                            if (c1600350rde2 == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return LandscapeZDanmakuWidget.Kg(barrageSettingLIZ4);
                            }
                            return c1600350rde2;
                        }
                    };
                    ?? r9 = new InterfaceC1144304Sw() { // from class: X.0reF
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            C1600390rdi c1600390rdi = landscapeZDanmakuWidget.e;
                            if (c1600390rdi == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return LandscapeZDanmakuWidget.Jg(barrageSettingLIZ4);
                            }
                            return c1600390rdi;
                        }
                    };
                    InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.0reE
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            C1600370rdg c1600370rdg = landscapeZDanmakuWidget.h;
                            if (c1600370rdg == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return LandscapeZDanmakuWidget.Ig(barrageSettingLIZ4);
                            }
                            return c1600370rdg;
                        }
                    };
                    ?? r10 = new InterfaceC1144304Sw() { // from class: X.0reH
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            C1600300rdZ c1600300rdZ = landscapeZDanmakuWidget.i;
                            if (c1600300rdZ == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return LandscapeZDanmakuWidget.Lg(barrageSettingLIZ4);
                            }
                            return c1600300rdZ;
                        }
                    };
                    landscapeZDanmakuWidget.r = new InterfaceC1144304Sw() { // from class: X.0reD
                        @Override // X.InterfaceC1144304Sw
                        public final Object get() {
                            C1600270rdW c1600270rdW = landscapeZDanmakuWidget.g;
                            if (c1600270rdW == null) {
                                BarrageSetting barrageSettingLIZ4 = InterfaceC1584170rDY.LIZLLL.LIZ();
                                Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ4, "getValue(...)");
                                return LandscapeZDanmakuWidget.th(barrageSettingLIZ4);
                            }
                            return c1600270rdW;
                        }
                    };
                    IRoomContextService roomContextService2 = landscapeZDanmakuWidget.getRoomContextService();
                    if (roomContextService2 != null && (roomDataContext9 = roomContextService2.getRoomDataContext(landscapeZDanmakuWidget.dataCenter, 0L)) != null && (boolIsAnchor2 = roomDataContext9.isAnchor()) != null) {
                        zBooleanValue = boolIsAnchor2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    InterfaceC1144304Sw<C1600270rdW> interfaceC1144304Sw2 = landscapeZDanmakuWidget.r;
                    if (interfaceC1144304Sw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("privilegeDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw2 = null;
                    }
                    InterfaceC1144304Sw<C1600290rdY> interfaceC1144304Sw3 = landscapeZDanmakuWidget.s;
                    if (interfaceC1144304Sw3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw3 = null;
                    }
                    C1600880reV c1600880reV = new C1600880reV(c1601170rey, interfaceC1144304Sw2, interfaceC1144304Sw3, C1600950rec.LIZ(landscapeZDanmakuWidget.getRoom(), zBooleanValue), 8);
                    landscapeZDanmakuWidget.k = c1600880reV;
                    InterfaceC1601310rfC<C1600910reY> interfaceC1601310rfC = new InterfaceC1601310rfC<C1600910reY>() { // from class: X.0rex
                        @Override // X.InterfaceC1601310rfC
                        public final C1600910reY LIZ() {
                            return new C1600910reY();
                        }
                    };
                    C1600820reP c1600820reP = new C1600820reP();
                    c1600820reP.LIZ(C1950107dg.class, InterfaceC1594020rTR.class);
                    c1600820reP.LIZ(C1906807Sd.class, InterfaceC1594020rTR.class);
                    c1600820reP.LIZ(C07TG.class, InterfaceC1594020rTR.class);
                    c1600820reP.LIZ(C07TA.class, InterfaceC1594020rTR.class);
                    c1600820reP.LIZ(C1577510r2o.class, InterfaceC1594020rTR.class);
                    c1600820reP.LIZ(C1577360r2Z.class, InterfaceC1594020rTR.class);
                    C1600630re6 c1600630re6 = new C1600630re6();
                    Object value3 = DanmakuCacheProviders.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    View view = (View) value3;
                    InterfaceC1144304Sw<C1600290rdY> interfaceC1144304Sw4 = landscapeZDanmakuWidget.s;
                    if (interfaceC1144304Sw4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw4 = null;
                    }
                    c1600630re6.LIZIZ(InterfaceC1594020rTR.class, new AbstractC1601670rfm<InterfaceC1594020rTR>(view, interfaceC1144304Sw4, landscapeZDanmakuWidget.c) { // from class: X.0rd5
                        public final InterfaceC1144304Sw<C1600290rdY> LIZ;
                        public final BarrageWidgetContext LIZIZ;
                        public final C1600120rdH LIZJ;

                        @Override // X.AbstractC1601670rfm
                        public final List LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
                            InterfaceC1594020rTR data = interfaceC1594020rTR;
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullExpressionValue(this.LIZ.get(), "get(...)");
                            ((ArrayList) C1585130rF6.LJ(data.getChatContent())).isEmpty();
                            return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZJ));
                        }

                        @Override // X.AbstractC1601670rfm
                        public final void LIZ(RenderEntity entity, InterfaceC1594020rTR interfaceC1594020rTR) {
                            ICommonChatMessage iCommonChatMessage;
                            long jStartSendTime;
                            long httpSuccessTimestamps;
                            boolean zIsSelfClickSend;
                            ICommonChatMessage iCommonChatMessage2;
                            ICommonChatMessage iCommonChatMessage3;
                            ICommonChatMessage iCommonChatMessage4;
                            BarrageWidgetContext barrageWidgetContext2;
                            InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
                            C1599510rcI value4;
                            InterfaceC1594020rTR data = interfaceC1594020rTR;
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            Intrinsics.checkNotNullParameter(data, "data");
                            entity.LIZIZ(DanmakuType.Chat);
                            if (data.LJII()) {
                                entity.LIZIZ(Colorful.Multi);
                            }
                            BarrageWidgetContext barrageWidgetContext3 = this.LIZIZ;
                            if (barrageWidgetContext3 != null && !barrageWidgetContext3.isPortrait() && (barrageWidgetContext2 = this.LIZIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext2.al1()) != null && (value4 = interfaceC1702406epAl1.getValue()) != null) {
                                entity.LIZ(C1599510rcI.class, value4);
                            }
                            if (data instanceof InterfaceC1598910rbK) {
                                entity.LIZ(C1598900rbJ.class, new C1598900rbJ((InterfaceC1598910rbK) data));
                            }
                            IBaseLiveMessage message = data.getMessage();
                            long danmakuReceiveTime = 0;
                            if (message.isInsert() && message.getHttpSendTime() > 0 && message.getReceiveTime() > message.getHttpSendTime()) {
                                String strLIZ = C1578240r3z.LIZ(message);
                                long httpSendTime = message.getHttpSendTime();
                                long receiveTime = message.getReceiveTime();
                                boolean z2 = message instanceof ICommonChatMessage;
                                if (z2 && (iCommonChatMessage4 = (ICommonChatMessage) message) != null) {
                                    jStartSendTime = iCommonChatMessage4.startSendTime();
                                } else {
                                    jStartSendTime = 0;
                                }
                                if (z2 && (iCommonChatMessage3 = (ICommonChatMessage) message) != null) {
                                    httpSuccessTimestamps = iCommonChatMessage3.getHttpSuccessTimestamps();
                                } else {
                                    httpSuccessTimestamps = 0;
                                }
                                String messageMethod = message.getMessageMethod();
                                Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
                                if (z2 && (iCommonChatMessage2 = (ICommonChatMessage) message) != null) {
                                    zIsSelfClickSend = iCommonChatMessage2.isSelfClickSend();
                                } else {
                                    zIsSelfClickSend = false;
                                }
                                entity.LIZ(C1594010rTQ.class, new C1594010rTQ(strLIZ, httpSendTime, receiveTime, zIsSelfClickSend, jStartSendTime, httpSuccessTimestamps, messageMethod));
                            }
                            long receiveTime2 = message.getReceiveTime();
                            long consumeTime = message.getConsumeTime();
                            if ((message instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) message) != null) {
                                danmakuReceiveTime = iCommonChatMessage.getDanmakuReceiveTime();
                            }
                            entity.LIZ(C1598680rax.class, new C1598680rax(receiveTime2, consumeTime, danmakuReceiveTime));
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdH] */
                        {
                            Intrinsics.checkNotNullParameter(view, "templateView");
                            Intrinsics.checkNotNullParameter(interfaceC1144304Sw4, "danmakuSettingConfigSupplier");
                            this.LIZ = interfaceC1144304Sw4;
                            this.LIZIZ = barrageWidgetContext;
                            this.LIZJ = new AbstractC1601810rg0<InterfaceC1594020rTR, View>(view, interfaceC1144304Sw4) { // from class: X.0rdH
                                public final InterfaceC1144304Sw<C1600290rdY> LJ;
                                public final StrokeColorTextView LJFF;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(interfaceC1144304Sw4, "danmakuSettingConfigSupplier");
                                    this.LJ = interfaceC1144304Sw4;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._13c_res_0x7f0ab65f);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    this.LJFF = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                }

                                @Override // X.InterfaceC1601690rfo
                                public final void LIZIZ(RenderEntity entity, Object obj) {
                                    InterfaceC1594020rTR data = (InterfaceC1594020rTR) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    C1600290rdY c1600290rdY2 = this.LJ.get();
                                    Intrinsics.checkNotNullExpressionValue(c1600290rdY2, "get(...)");
                                    C1600290rdY c1600290rdY3 = c1600290rdY2;
                                    boolean zIsSelfSendFake = data.isSelfSendFake();
                                    List<String> listLIZJ = data.LIZJ();
                                    if (listLIZJ == null) {
                                        listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    int iLJI = data.LJI();
                                    if (data.LJII() && listLIZJ.size() > 1) {
                                        this.LJFF.LJIJJLI(C1593990rTO.LIZJ(listLIZJ.get(0)), C1593990rTO.LIZJ(listLIZJ.get(1)));
                                    } else {
                                        this.LJFF.setTextColor(iLJI);
                                    }
                                    C1600460rdp c1600460rdpLIZ = C1600320rdb.LIZ(data);
                                    StrokeColorTextView strokeColorTextView = this.LJFF;
                                    strokeColorTextView.LJIJJ(c1600460rdpLIZ.LIZ, c1600460rdpLIZ.LIZIZ);
                                    float f3 = c1600460rdpLIZ.LIZ;
                                    strokeColorTextView.setShadowLayer(f3, f3, f3, c1600460rdpLIZ.LIZJ);
                                    if (zIsSelfSendFake) {
                                        LayoutParamExtensionsKt.LJIIJ(this.LJFF, c1600290rdY3.LJ.LIZIZ);
                                        this.LJFF.setBackground(new C836370Wki(iLJI, null, 2));
                                    } else {
                                        this.LJFF.setBackground(null);
                                    }
                                    this.LJFF.setTextSize(0, c1600290rdY3.LJ.LIZ);
                                    StrokeColorTextView strokeColorTextView2 = this.LJFF;
                                    Boolean bool = C1593980rTN.LIZ;
                                    data.isSelfSendFake();
                                    strokeColorTextView2.setText(C1593980rTN.LIZIZ(data, c1600290rdY3.LJ.LIZ, false));
                                }
                            };
                        }
                    });
                    Object value4 = DanmakuCacheProviders.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    c1600630re6.LIZIZ(C1598860rbF.class, new AbstractC1601670rfm<C1598860rbF>((View) value4, r12, landscapeZDanmakuWidget.c) { // from class: X.0rdS
                        public final BarrageWidgetContext LIZ;
                        public final C1600240rdT LIZIZ;

                        @Override // X.AbstractC1601670rfm
                        public final List LIZIZ(C1598860rbF c1598860rbF) {
                            final C1598860rbF data = c1598860rbF;
                            Intrinsics.checkNotNullParameter(data, "data");
                            final C1600240rdT c1600240rdT = this.LIZIZ;
                            return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj<C1598860rbF>(c1600240rdT) { // from class: X.0rdn
                                @Override // X.C1601650rfk, X.AbstractC1601660rfl
                                public final void LIZLLL() {
                                    super.LIZLLL();
                                    this.LJI.LJIIIIZZ = null;
                                }

                                {
                                    super(this.LJI, c1600240rdT);
                                }
                            });
                        }

                        @Override // X.AbstractC1601670rfm
                        public final void LIZ(RenderEntity entity, C1598860rbF c1598860rbF) {
                            BarrageWidgetContext barrageWidgetContext2;
                            InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
                            C1599510rcI value5;
                            C1598860rbF data = c1598860rbF;
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            Intrinsics.checkNotNullParameter(data, "data");
                            entity.LIZIZ(DanmakuType.Gift);
                            BarrageWidgetContext barrageWidgetContext3 = this.LIZ;
                            if (barrageWidgetContext3 != null && !barrageWidgetContext3.isPortrait() && (barrageWidgetContext2 = this.LIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext2.al1()) != null && (value5 = interfaceC1702406epAl1.getValue()) != null) {
                                entity.LIZ(C1599510rcI.class, value5);
                            }
                            entity.LIZ(C1598680rax.class, new C1598680rax(0L, 0L, data.LJIIIZ, 3));
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdT] */
                        {
                            Intrinsics.checkNotNullParameter(giftTemplateView, "giftTemplateView");
                            Intrinsics.checkNotNullParameter(r12, "giftDanmakuSettingConfigSupplier");
                            this.LIZ = barrageWidgetContext;
                            this.LIZIZ = new AbstractC1601810rg0<C1598860rbF, View>(giftTemplateView, r12) { // from class: X.0rdT
                                public final InterfaceC1144304Sw<C1600350rde> LJ;
                                public final View LJFF;
                                public final ImageView LJI;
                                public final TextView LJII;
                                public final TextView LJIIIIZZ;
                                public final View LJIIIZ;
                                public final TextView LJIIJ;
                                public final View LJIIJJI;
                                public final TextView LJIIL;
                                public final TextView LJIILIIL;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(giftTemplateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                                    Intrinsics.checkNotNullParameter(giftTemplateView, "itemView");
                                    Intrinsics.checkNotNullParameter(r12, "giftDanmakuSettingConfigSupplier");
                                    this.LJ = r12;
                                    this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id.jy__res_0x7f0a43c4);
                                    this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id.m3x);
                                    this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id._2ce_res_0x7f0ab86b);
                                    this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id._2cb_res_0x7f0ab868);
                                    this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id.jz_);
                                    this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id._2cf_res_0x7f0ab86c);
                                    this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id.jy0);
                                    this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id._2cc_res_0x7f0ab869);
                                    this.LJIILIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(giftTemplateView, R.id._2cg_res_0x7f0ab86d);
                                }

                                @Override // X.InterfaceC1601690rfo
                                public final void LIZIZ(RenderEntity entity, Object obj) {
                                    int i3;
                                    int iLIZJ;
                                    Bitmap bitmap;
                                    C1598860rbF data = (C1598860rbF) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    C1600350rde c1600350rde2 = this.LJ.get();
                                    this.LJFF.setBackgroundResource(data.LJ);
                                    this.LJII.setText(data.LIZLLL);
                                    TextView textView = this.LJIIIIZZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(data.LJI);
                                    sb.append(' ');
                                    textView.setText(StringBuilderCache.release(sb));
                                    if (data.LJFF <= 1) {
                                        UIUtils.setViewVisibility(this.LJIIIZ, 8);
                                    } else {
                                        UIUtils.setViewVisibility(this.LJIIIZ, 0);
                                        this.LJIIJ.setText(String.valueOf(data.LJFF));
                                    }
                                    LayoutParamExtensionsKt.LJIIJ(this.LJIIIZ, c1600350rde2.LJ.LJI);
                                    LayoutParamExtensionsKt.LJIIJ(this.LJI, c1600350rde2.LJ.LIZIZ);
                                    LayoutParamExtensionsKt.LJIILL(this.LJI, c1600350rde2.LJ.LIZIZ);
                                    this.LJFF.setPadding(c1600350rde2.LJ.LIZIZ, -3, -3, -3);
                                    LayoutParamExtensionsKt.LJIIJ(this.LJFF, c1600350rde2.LJ.LIZJ);
                                    this.LJII.setTextSize(0, c1600350rde2.LJ.LIZLLL);
                                    this.LJIIL.setTextSize(0, c1600350rde2.LJ.LJ);
                                    this.LJIIIIZZ.setTextSize(0, c1600350rde2.LJ.LJFF);
                                    this.LJIILIIL.setTextSize(0, c1600350rde2.LJ.LJII);
                                    this.LJIIJ.setTextSize(0, c1600350rde2.LJ.LJII);
                                    BarrageSettingFont barrageSettingFont = c1600350rde2.LIZIZ;
                                    if (barrageSettingFont == null) {
                                        i3 = -1;
                                    } else {
                                        i3 = C1600250rdU.LIZ[barrageSettingFont.ordinal()];
                                        if (i3 != 1) {
                                            if (i3 == 2) {
                                                iLIZJ = C1621630sBy.LIZJ(12.0f);
                                            }
                                        } else {
                                            iLIZJ = C1621630sBy.LIZJ(15.0f);
                                        }
                                        LayoutParamExtensionsKt.LJIIL(this.LJIIIZ, iLIZJ);
                                        bitmap = data.LJIIIIZZ;
                                        if (bitmap == null && !bitmap.isRecycled()) {
                                            this.LJI.setImageBitmap(bitmap);
                                            return;
                                        } else {
                                            this.LJI.setImageDrawable(null);
                                        }
                                    }
                                    if (i3 != 3) {
                                        iLIZJ = C1621630sBy.LIZJ(9.0f);
                                    } else {
                                        iLIZJ = C1621630sBy.LIZJ(9.0f);
                                    }
                                    LayoutParamExtensionsKt.LJIIL(this.LJIIIZ, iLIZJ);
                                    bitmap = data.LJIIIIZZ;
                                    if (bitmap == null) {
                                    }
                                    this.LJI.setImageDrawable(null);
                                }
                            };
                        }
                    });
                    c1600630re6.LIZIZ(BusinessConfigure.class, new C1600500rdt(r9, landscapeZDanmakuWidget.c));
                    Object value5 = DanmakuCacheProviders.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    c1600630re6.LIZIZ(C1598170ra8.class, new C1599980rd3((View) value5, interfaceC1144304Sw, landscapeZDanmakuWidget.c));
                    Object value6 = DanmakuCacheProviders.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    c1600630re6.LIZIZ(C1598800rb9.class, new C1600220rdR((View) value6, r10, landscapeZDanmakuWidget.c));
                    Object value7 = DanmakuCacheProviders.LJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                    View view2 = (View) value7;
                    InterfaceC1144304Sw<C1600290rdY> interfaceC1144304Sw5 = landscapeZDanmakuWidget.s;
                    if (interfaceC1144304Sw5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw5 = null;
                    }
                    c1600630re6.LIZIZ(C1594040rTT.class, new AbstractC1601670rfm<C1594040rTT>(view2, interfaceC1144304Sw5, landscapeZDanmakuWidget.c) { // from class: X.0rdI
                        public final BarrageWidgetContext LIZ;
                        public final C1600080rdD LIZIZ;

                        @Override // X.AbstractC1601670rfm
                        public final List LIZIZ(C1594040rTT data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZIZ));
                        }

                        @Override // X.AbstractC1601670rfm
                        public final void LIZ(RenderEntity entity, C1594040rTT c1594040rTT) {
                            BarrageWidgetContext barrageWidgetContext2;
                            InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
                            C1599510rcI value8;
                            C1594040rTT data = c1594040rTT;
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            Intrinsics.checkNotNullParameter(data, "data");
                            entity.LIZIZ(DanmakuType.Talent);
                            entity.LIZ(C1598830rbC.class, new C1598830rbC(data.getMessageId()));
                            if (data.LJII()) {
                                entity.LIZIZ(Colorful.Multi);
                            }
                            BarrageWidgetContext barrageWidgetContext3 = this.LIZ;
                            if (barrageWidgetContext3 != null && !barrageWidgetContext3.isPortrait() && (barrageWidgetContext2 = this.LIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext2.al1()) != null && (value8 = interfaceC1702406epAl1.getValue()) != null) {
                                entity.LIZ(C1599510rcI.class, value8);
                            }
                            IBaseLiveMessage message = data.getMessage();
                            if (message.isInsert() && message.getHttpSendTime() > 0 && message.getReceiveTime() > message.getHttpSendTime()) {
                                entity.LIZ(C1594010rTQ.class, new C1594010rTQ(C1578240r3z.LIZ(message), message.getHttpSendTime(), message.getReceiveTime(), 0L, 0L, (String) null, 120));
                            }
                            entity.LIZ(C1598680rax.class, new C1598680rax(message.getReceiveTime(), message.getConsumeTime(), 0L, 4));
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdD] */
                        {
                            Intrinsics.checkNotNullParameter(view2, "templateView");
                            Intrinsics.checkNotNullParameter(interfaceC1144304Sw5, "danmakuSettingConfigSupplier");
                            this.LIZ = barrageWidgetContext;
                            this.LIZIZ = new AbstractC1601810rg0<C1594040rTT, View>(view2, interfaceC1144304Sw5) { // from class: X.0rdD
                                public final InterfaceC1144304Sw<C1600290rdY> LJ;
                                public final View LJFF;
                                public final HSImageView LJI;
                                public final HSImageView LJII;
                                public final HSImageView LJIIIIZZ;
                                public final StrokeColorTextView LJIIIZ;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view2, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                                    Intrinsics.checkNotNullParameter(view2, "itemView");
                                    Intrinsics.checkNotNullParameter(interfaceC1144304Sw5, "danmakuSettingConfigSupplier");
                                    this.LJ = interfaceC1144304Sw5;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.container);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z0x);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                    this.LJI = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z0y);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                    this.LJII = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z02);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                                    this.LJIIIIZZ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._13c_res_0x7f0ab65f);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                                    this.LJIIIZ = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                }

                                @Override // X.InterfaceC1601690rfo
                                public final void LIZIZ(RenderEntity entity, Object obj) {
                                    String customVerify;
                                    IAuthenticationInfo authenticationInfo;
                                    C1594040rTT data = (C1594040rTT) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    C1600290rdY c1600290rdY2 = this.LJ.get();
                                    IBaseUser userInfo = data.getUserInfo();
                                    if (userInfo != null && (authenticationInfo = userInfo.getAuthenticationInfo()) != null) {
                                        customVerify = authenticationInfo.getCustomVerify();
                                    } else {
                                        customVerify = null;
                                    }
                                    boolean z2 = !TextUtils.isEmpty(customVerify);
                                    int iLIZJ = c1600290rdY2.LJ.LIZJ;
                                    if (z2) {
                                        iLIZJ -= C1621630sBy.LIZJ(2.0f);
                                        ViewGroup.LayoutParams layoutParams = this.LJII.getLayoutParams();
                                        if (layoutParams != null) {
                                            int i3 = c1600290rdY2.LJ.LIZJ;
                                            layoutParams.height = i3;
                                            layoutParams.width = i3;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJII, layoutParams);
                                        }
                                        ViewGroup.LayoutParams layoutParams2 = this.LJIIIIZZ.getLayoutParams();
                                        if (layoutParams2 != null) {
                                            int i4 = c1600290rdY2.LJ.LJ;
                                            layoutParams2.height = i4;
                                            layoutParams2.width = i4;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams2);
                                        }
                                    } else {
                                        this.LJII.setVisibility(8);
                                    }
                                    ViewGroup.LayoutParams layoutParams3 = this.LJI.getLayoutParams();
                                    if (layoutParams3 != null) {
                                        layoutParams3.height = iLIZJ;
                                        layoutParams3.width = iLIZJ;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, layoutParams3);
                                    }
                                    this.LJIIIZ.setText(C1593990rTO.LIZIZ(data, c1600290rdY2.LJ.LIZ));
                                    List<String> listLIZJ = data.LIZJ();
                                    if (listLIZJ == null) {
                                        listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    int iLJI = data.LJI();
                                    if (data.LJII() && listLIZJ.size() > 1) {
                                        this.LJIIIZ.LJIJJLI(C1593990rTO.LIZJ(listLIZJ.get(0)), C1593990rTO.LIZJ(listLIZJ.get(1)));
                                    } else {
                                        this.LJIIIZ.setTextColor(iLJI);
                                    }
                                    C1600460rdp c1600460rdpLIZ = C1600320rdb.LIZ(data);
                                    StrokeColorTextView strokeColorTextView = this.LJIIIZ;
                                    strokeColorTextView.LJIJJ(c1600460rdpLIZ.LIZ, c1600460rdpLIZ.LIZIZ);
                                    float f3 = c1600460rdpLIZ.LIZ;
                                    strokeColorTextView.setShadowLayer(f3, f3, f3, c1600460rdpLIZ.LIZJ);
                                    this.LJIIIZ.setTextSize(0, c1600290rdY2.LJ.LIZLLL);
                                    if (data.isSelfSendFake()) {
                                        if (listLIZJ != null && !listLIZJ.isEmpty()) {
                                            this.LJFF.setBackground(new C836370Wki(0, listLIZJ, 1));
                                        } else {
                                            this.LJFF.setBackgroundResource(R.drawable.__res_0x7f086d9b);
                                        }
                                    } else {
                                        this.LJFF.setBackground(null);
                                    }
                                    LayoutParamExtensionsKt.LJIIJ(this.LJFF, c1600290rdY2.LJ.LJFF);
                                    Bitmap bitmap = data.b;
                                    if (bitmap != null) {
                                        this.LJI.setImageBitmap(bitmap);
                                        if (z2) {
                                            UtilityKotlinExtentionsKt.LJIL(this.LJII);
                                        }
                                    } else {
                                        this.LJI.setImageDrawable(null);
                                        UtilityKotlinExtentionsKt.LJIJI(this.LJII);
                                    }
                                    Bitmap bitmap2 = data.c;
                                    if (bitmap2 != null && z2) {
                                        this.LJIIIIZZ.setImageBitmap(bitmap2);
                                    } else {
                                        this.LJIIIIZZ.setImageBitmap(null);
                                    }
                                }
                            };
                        }
                    });
                    Object value8 = DanmakuCacheProviders.LJII.getValue();
                    Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                    View view3 = (View) value8;
                    InterfaceC1144304Sw<C1600290rdY> interfaceC1144304Sw6 = landscapeZDanmakuWidget.s;
                    if (interfaceC1144304Sw6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw6 = null;
                    }
                    c1600630re6.LIZIZ(C1594050rTU.class, new C1600140rdJ(view3, interfaceC1144304Sw6, landscapeZDanmakuWidget.c));
                    Object value9 = DanmakuCacheProviders.LJIILIIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                    View view4 = (View) value9;
                    Object value10 = DanmakuCacheProviders.LJIIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                    View view5 = (View) value10;
                    InterfaceC1144304Sw<C1600270rdW> interfaceC1144304Sw7 = landscapeZDanmakuWidget.r;
                    if (interfaceC1144304Sw7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("privilegeDanmakuSettingConfigSupplier");
                        interfaceC1144304Sw7 = null;
                    }
                    c1600630re6.LIZIZ(C1598160ra7.class, new C1600010rd6(view4, view5, interfaceC1144304Sw7, landscapeZDanmakuWidget.c));
                    Object value11 = DanmakuCacheProviders.LJIILJJIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                    c1600630re6.LIZIZ(C1599840rcp.class, new AbstractC1601670rfm<C1599840rcp>((View) value11, r10, landscapeZDanmakuWidget.c) { // from class: X.0rdQ
                        public final InterfaceC1144304Sw<C1600300rdZ> LIZ;
                        public final BarrageWidgetContext LIZIZ;
                        public final C1599970rd2 LIZJ;

                        @Override // X.AbstractC1601670rfm
                        public final List LIZIZ(C1599840rcp data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZJ));
                        }

                        @Override // X.AbstractC1601670rfm
                        public final void LIZ(RenderEntity entity, C1599840rcp c1599840rcp) {
                            BarrageWidgetContext barrageWidgetContext2;
                            InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
                            C1599510rcI value12;
                            C1599840rcp data = c1599840rcp;
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            Intrinsics.checkNotNullParameter(data, "data");
                            entity.LIZIZ(DanmakuType.NotifyEffect);
                            entity.LIZ(C1598730rb2.class, new C1598730rb2(data));
                            BarrageWidgetContext barrageWidgetContext3 = this.LIZIZ;
                            if (barrageWidgetContext3 != null && !barrageWidgetContext3.isPortrait() && (barrageWidgetContext2 = this.LIZIZ) != null && (interfaceC1702406epAl1 = barrageWidgetContext2.al1()) != null && (value12 = interfaceC1702406epAl1.getValue()) != null) {
                                entity.LIZ(C1599510rcI.class, value12);
                            }
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [X.0rd2] */
                        {
                            Intrinsics.checkNotNullParameter(templateView, "templateView");
                            Intrinsics.checkNotNullParameter(r10, "textDanmakuSettingConfigSupplier");
                            this.LIZ = r10;
                            this.LIZIZ = barrageWidgetContext;
                            this.LIZJ = new AbstractC1601810rg0<C1599840rcp, View>(templateView, r10) { // from class: X.0rd2
                                public final InterfaceC1144304Sw<C1600300rdZ> LJ;
                                public final ViewGroup LJFF;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(templateView, DanmakuCacheProviders.LIZ, (SnapType) null, 12);
                                    Intrinsics.checkNotNullParameter(templateView, "view");
                                    Intrinsics.checkNotNullParameter(r10, "settingSupplier");
                                    this.LJ = r10;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.container);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    this.LJFF = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                }

                                @Override // X.InterfaceC1601690rfo
                                public final void LIZIZ(RenderEntity entity, Object obj) {
                                    C1599840rcp data = (C1599840rcp) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJFF);
                                    AbstractC1599830rco abstractC1599830rco = data.LIZJ;
                                    if (abstractC1599830rco != null) {
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                        layoutParams.gravity = 80;
                                        this.LJFF.addView(abstractC1599830rco, layoutParams);
                                    }
                                }
                            };
                        }
                    });
                    c1600630re6.LIZIZ = c1600820reP;
                    Executor THREAD_POOL_EXECUTOR = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
                    Intrinsics.checkNotNullExpressionValue(THREAD_POOL_EXECUTOR, "THREAD_POOL_EXECUTOR");
                    c1600630re6.LIZLLL = THREAD_POOL_EXECUTOR;
                    c1600630re6.LIZ = new C1601020rej("Landscape");
                    KeyEvent.Callback callbackAh = landscapeZDanmakuWidget.Ah();
                    Intrinsics.checkNotNull(callbackAh, "null cannot be cast to non-null type com.bytedance.live.artist.render.RenderEngine");
                    C1601800rfz<C1600910reY> c1601800rfzLIZ = c1600630re6.LIZ((InterfaceC1636200sZT) callbackAh, interfaceC1601310rfC, c1600880reV);
                    landscapeZDanmakuWidget.j = c1601800rfzLIZ;
                    c1601800rfzLIZ.LJI.LJII = landscapeZDanmakuWidget.a;
                    BarrageWidgetContext barrageWidgetContext2 = landscapeZDanmakuWidget.c;
                    if (barrageWidgetContext2 != null && !barrageWidgetContext2.isCleared()) {
                        InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) barrageWidgetContext2.i.LIZ(barrageWidgetContext2, BarrageWidgetContext.B[7]);
                        landscapeZDanmakuWidget.isScreenPortrait();
                        IRoomContextService roomContextService3 = landscapeZDanmakuWidget.getRoomContextService();
                        if (roomContextService3 != null && (roomDataContext8 = roomContextService3.getRoomDataContext(landscapeZDanmakuWidget.dataCenter, 0L)) != null && (boolIsAnchor = roomDataContext8.isAnchor()) != null) {
                            boolIsAnchor.booleanValue();
                        }
                        interfaceC1162304Zu2.setValue(new C1601480rfT());
                    }
                    View view6 = landscapeZDanmakuWidget.contentView;
                    if (InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
                        i2 = 4;
                    } else {
                        i2 = 0;
                    }
                    view6.setVisibility(i2);
                    if (!landscapeZDanmakuWidget.isEnableLandscapeChat()) {
                        landscapeZDanmakuWidget.contentView.setVisibility(4);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init widget,visiable:");
                    sb.append(landscapeZDanmakuWidget.contentView.getVisibility());
                    ALogger.w("ToolbarLandscapeBlockEvent", StringBuilderCache.release(sb));
                    if (LandscapeNewStyleUtils.LIZIZ() || (!landscapeZDanmakuWidget.isScreenPortrait())) {
                        C07F3.LIZLLL().LIZ.observe(landscapeZDanmakuWidget, new AObjectS169S0100000_32(landscapeZDanmakuWidget, 62));
                    }
                    IRoomContextService roomContextService4 = landscapeZDanmakuWidget.getRoomContextService();
                    if (roomContextService4 != null && (roomDataContext7 = roomContextService4.getRoomDataContext(landscapeZDanmakuWidget.dataCenter, 0L)) != null) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH2 = roomDataContext7.H2();
                        if (interfaceC1162204ZtH2 != null && (observableOnValueChanged5 = interfaceC1162204ZtH2.onValueChanged()) != null && (interfaceC918970Zue4 = (InterfaceC918970Zue) observableOnValueChanged5.as(landscapeZDanmakuWidget.autoDispose())) != null) {
                            interfaceC918970Zue4.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(landscapeZDanmakuWidget, 926), 414));
                        }
                        landscapeZDanmakuWidget.dataCenter.observe("data_is_hiding_landscape_buttons", new AbstractC1600830reQ<Boolean>() { // from class: X.0reL
                            @Override // X.AbstractC1600830reQ
                            public final Boolean LIZ(KVData kvData) {
                                boolean zBooleanValue2;
                                Intrinsics.checkNotNullParameter(kvData, "kvData");
                                Boolean bool = (Boolean) kvData.getData();
                                if (bool != null) {
                                    zBooleanValue2 = bool.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                return Boolean.valueOf(zBooleanValue2);
                            }

                            @Override // X.AbstractC1600830reQ
                            public final void LIZJ(Boolean bool) {
                                float f3;
                                if (bool.booleanValue()) {
                                    if (LandscapeNewStyleUtils.LIZIZ()) {
                                        f3 = 0.7f;
                                    } else {
                                        f3 = 1.0f;
                                    }
                                } else {
                                    f3 = 0.3f;
                                }
                                landscapeZDanmakuWidget.vh(f3);
                            }

                            @Override // X.AbstractC1600830reQ
                            public final boolean LIZIZ(Boolean bool, Boolean bool2) {
                                if (bool.booleanValue() == bool2.booleanValue()) {
                                    return true;
                                }
                                return false;
                            }
                        });
                        landscapeZDanmakuWidget.dataCenter.observe("data_is_hiding_landscape_buttons_in_preview", new AbstractC1600830reQ<Boolean>() { // from class: X.0reM
                            @Override // X.AbstractC1600830reQ
                            public final Boolean LIZ(KVData kvData) {
                                boolean zBooleanValue2;
                                Intrinsics.checkNotNullParameter(kvData, "kvData");
                                Boolean bool = (Boolean) kvData.getData();
                                if (bool != null) {
                                    zBooleanValue2 = bool.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                return Boolean.valueOf(zBooleanValue2);
                            }

                            @Override // X.AbstractC1600830reQ
                            public final void LIZJ(Boolean bool) {
                                float f3;
                                if (bool.booleanValue()) {
                                    if (LandscapeNewStyleUtils.LIZIZ()) {
                                        f3 = 0.7f;
                                    } else {
                                        f3 = 1.0f;
                                    }
                                } else {
                                    f3 = 0.3f;
                                }
                                landscapeZDanmakuWidget.vh(f3);
                            }

                            @Override // X.AbstractC1600830reQ
                            public final boolean LIZIZ(Boolean bool, Boolean bool2) {
                                if (bool.booleanValue() == bool2.booleanValue()) {
                                    return true;
                                }
                                return false;
                            }
                        });
                    }
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(landscapeZDanmakuWidget.dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204ZtCl1, new ALambdaS916S0100000_32(landscapeZDanmakuWidget, 927))) != null) {
                        RxUtilKt.LIZIZ(disposableLIZ2, landscapeZDanmakuWidget.p);
                    }
                    IRoomContextService roomContextService5 = landscapeZDanmakuWidget.getRoomContextService();
                    if (roomContextService5 != null && (roomDataContext6 = roomContextService5.getRoomDataContext(landscapeZDanmakuWidget.dataCenter, 0L)) != null && (interfaceC1162204ZtHa = roomDataContext6.Ha()) != null && (observableOnValueChanged4 = interfaceC1162204ZtHa.onValueChanged()) != null && (interfaceC918970Zue3 = (InterfaceC918970Zue) observableOnValueChanged4.as(landscapeZDanmakuWidget.autoDispose())) != null) {
                        interfaceC918970Zue3.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(landscapeZDanmakuWidget, 922), 414));
                    }
                    IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                    if (iInteractivityInjectService != null && (landscapeDialogState = iInteractivityInjectService.getLandscapeDialogState(landscapeZDanmakuWidget.dataContext)) != null && (disposableLIZ = DataContextExtensionKt.LIZ(landscapeDialogState, new ALambdaS916S0100000_32(landscapeZDanmakuWidget, 923))) != null) {
                        RxUtilKt.LIZIZ(disposableLIZ, landscapeZDanmakuWidget.p);
                    }
                    IRoomContextService roomContextService6 = landscapeZDanmakuWidget.getRoomContextService();
                    if (roomContextService6 != null && (roomDataContext5 = roomContextService6.getRoomDataContext(landscapeZDanmakuWidget.dataCenter, 0L)) != null && (interfaceC1162204ZtJb = roomDataContext5.Jb()) != null && (observableOnValueChanged3 = interfaceC1162204ZtJb.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(landscapeZDanmakuWidget, 924), 414))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, landscapeZDanmakuWidget.p);
                    }
                    BarrageWidgetContext barrageWidgetContext3 = landscapeZDanmakuWidget.c;
                    if (barrageWidgetContext3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) barrageWidgetContext3.A.LIZ(barrageWidgetContext3, BarrageWidgetContext.B[25])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                        if (LandscapeNewStyleUtils.LIZIZ()) {
                            f = 0.7f;
                        } else {
                            f = 1.0f;
                        }
                        landscapeZDanmakuWidget.vh(f);
                    }
                }
                C1598410raW c1598410raW4 = this.a.f6671m;
                if (c1598410raW4 != null) {
                    C1598990rbS c1598990rbS = c1598410raW4.C;
                    c1598990rbS.getClass();
                    if (C07OK.LIZ.getValue().getEnableBusinessBarrage()) {
                        c1598990rbS.LJIIJJI();
                        MutableLiveData<Boolean> mutableLiveData = c1598990rbS.LIZLLL;
                        if (mutableLiveData != null) {
                            mutableLiveData.observeForever(c1598990rbS.LJ);
                        }
                    }
                }
            }
        });
        if (!isScreenPortrait() && C077L.LIZ.getValue().booleanValue() && (roomContextService = getRoomContextService()) != null && (roomDataContext4 = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext4.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.isEnableLandscapeChat()) {
            C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(c06rtLIZLLL, "landscapeTop(...)");
            c06rtLIZLLL.LIZJ(new C078W() { // from class: X.06aN
                public InterfaceC1674906aO a;
                public View b;
                public DataCenter c;

                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z2) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
                }

                @Override // X.C078W
                public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final /* synthetic */ boolean showRedDot() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                }

                @Override // X.C078W
                public final RedDot q() {
                    IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                    if (iInteractivityInjectService == null) {
                        return null;
                    }
                    return iInteractivityInjectService.audienceRoomBarrageSetting();
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1674806aN.class.getName());
                        LIZ(this, view);
                    }
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view, DataCenter dataCenter) {
                    this.b = view;
                    this.c = dataCenter;
                }

                @Override // X.C078W
                public final void j0(View view, DataCenter dataCenter) {
                    InterfaceC1674906aO interfaceC1674906aO = this.a;
                    if (interfaceC1674906aO != null) {
                        interfaceC1674906aO.dismiss();
                    }
                    this.a = null;
                }

                public static void LIZ(C1674806aN c1674806aN, View view) {
                    String strLIZ;
                    c1674806aN.getClass();
                    IBarrageService iBarrageService = (IBarrageService) ServiceManager.getService(IBarrageService.class);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("position", "in");
                    IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                    if (iRoomContextService != null && iRoomContextService.getRoomDataContext(c1674806aN.c, 0L).LLFZ() == Boolean.TRUE) {
                        strLIZ = "vs";
                    } else {
                        strLIZ = C0C7G.LIZ(DataCenterMiddlewareExKt.middlewareRoom(c1674806aN.c).getStreamType());
                    }
                    map.put("live_type", strLIZ);
                    if (view.getContext() != null && c1674806aN.c != null) {
                        c1674806aN.a = iBarrageService.showLandscapeBarrageSettingDialog(view.getContext(), c1674806aN.c, map);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1674806aN.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.w.ToolbarBarrageSettingBehavior", "com_bytedance_android_livesdk_interactivity_barrage_widget_ToolbarBarrageSettingBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }, ToolbarButton.BARRAGE_SETTING);
        }
        if (!isEnableLandscapeChat()) {
            this.contentView.setVisibility(4);
        }
        Context context = getContext();
        boolean zIsScreenPortrait = isScreenPortrait();
        IRoomContextService roomContextService2 = getRoomContextService();
        if (roomContextService2 != null && (roomDataContext3 = roomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null) {
            zAreEqual = Intrinsics.areEqual(roomDataContext3.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (DigHoleScreenUtil.LIZIZ(context, zIsScreenPortrait, zAreEqual)) {
            UIUtils.updateLayoutMargin(Ah(), -UIUtils.getStatusBarHeight(getContext()), -3, -3, -3);
        }
        this.dataCenter.observe("data_room_comment_status", this);
        registerRxBus(C1722006hz.class, new AConsumerS119S0100000_32(this, 412));
        registerRxBus(C1603280riN.class, new AConsumerS119S0100000_32(this, 413));
        registerRxBus(C944410aZg.class, new AConsumerS109S0100000_22(this, 108));
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null && iInteractivityInjectService.isInVrLandscape(this.dataCenter)) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 928), 414));
            View view = this.contentView;
            if (view != null) {
                IRoomContextService dataService = getDataService();
                if (dataService != null && (roomDataContext2 = dataService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtI5 = roomDataContext2.i5()) != null && interfaceC1162204ZtI5.getValue().booleanValue()) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
        BarrageWidgetContext barrageWidgetContext2 = this.c;
        if (barrageWidgetContext2 != null && (interfaceC1162204ZtJZ0 = barrageWidgetContext2.jZ0()) != null && (observableOnValueChanged2 = interfaceC1162204ZtJZ0.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 929), 414));
        }
        IRoomContextService roomContextService3 = getRoomContextService();
        if (roomContextService3 != null && (roomDataContext = roomContextService3.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtTb = roomDataContext.tb()) != null && (observableOnValueChanged = interfaceC1162204ZtTb.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 930), 414));
        }
        this.p.add(Observable.interval(60L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 925), 414)));
    }

    public static C1600370rdg Ig(BarrageSetting barrageSetting) {
        return new C1600370rdg(barrageSetting.getBarrageArea(), barrageSetting.getFontSize(), barrageSetting.getAlpha());
    }

    public static C1600390rdi Jg(BarrageSetting barrageSetting) {
        BarrageSettingArea barrageArea = barrageSetting.getBarrageArea();
        Intrinsics.checkNotNullExpressionValue(barrageArea, "getBarrageArea(...)");
        BarrageSettingFont fontSize = barrageSetting.getFontSize();
        Intrinsics.checkNotNullExpressionValue(fontSize, "getFontSize(...)");
        return new C1600390rdi(barrageArea, fontSize, barrageSetting.getAlpha());
    }

    public static C1600350rde Kg(BarrageSetting barrageSetting) {
        BarrageSettingArea barrageArea = barrageSetting.getBarrageArea();
        Intrinsics.checkNotNullExpressionValue(barrageArea, "getBarrageArea(...)");
        BarrageSettingFont fontSize = barrageSetting.getFontSize();
        Intrinsics.checkNotNullExpressionValue(fontSize, "getFontSize(...)");
        return new C1600350rde(barrageArea, fontSize, barrageSetting.getAlpha(), barrageSetting.isGiftOpen());
    }

    public static C1600300rdZ Lg(BarrageSetting barrageSetting) {
        return new C1600300rdZ(barrageSetting.getBarrageArea(), barrageSetting.getFontSize(), barrageSetting.getAlpha());
    }

    public static C1600270rdW th(BarrageSetting barrageSetting) {
        return new C1600270rdW(barrageSetting.getBarrageArea(), barrageSetting.getFontSize(), barrageSetting.getAlpha());
    }

    public final void onLotterySettingChangeEvent(boolean z) {
        boolean z2;
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        C1598410raW c1598410raW = this.f6671m;
        if (c1598410raW != null) {
            if (z && barrageSettingLIZ.isLotteryOpen()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1598410raW.LJJJLZIJ(z2);
        }
    }

    public final C1600290rdY uh(BarrageSetting barrageSetting) {
        return new C1600290rdY(barrageSetting.getBarrageArea(), barrageSetting.getFontSize(), barrageSetting.getAlpha());
    }

    public final int Bh(C1600350rde c1600350rde) {
        int iLJIL;
        if (this.containerView.getHeight() > 0) {
            iLJIL = this.containerView.getHeight();
        } else {
            iLJIL = C1621630sBy.LJIL();
        }
        BarrageSettingArea barrageSettingArea = c1600350rde.LIZ;
        if (barrageSettingArea == null) {
            return iLJIL;
        }
        int i = C1600650re8.LIZ[barrageSettingArea.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i == 4) {
                    return 0;
                }
                return iLJIL;
            }
            return iLJIL / 2;
        }
        return iLJIL / 4;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        KVData kVData = (KVData) obj;
        if (kVData != null && TextUtils.equals("data_room_comment_status", kVData.getKey())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room_comment_status_change, visible:");
            sb.append(isEnableLandscapeChat());
            ALogger.w("ToolbarLandscapeBlockEvent", StringBuilderCache.release(sb));
            View view = this.contentView;
            if (isEnableLandscapeChat()) {
                i = 0;
            } else {
                i = 8;
            }
            UIUtils.setViewVisibility(view, i);
        }
    }

    public final void onEvent(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        View view;
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        int i = 0;
        if (iInteractivityInjectService != null && iInteractivityInjectService.isInVrLandscape(this.dataCenter) && (view = this.contentView) != null) {
            if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public final void vh(float f) {
        BarrageWidgetContext barrageWidgetContext;
        InterfaceC1702406ep<C1599510rcI> interfaceC1702406epAl1;
        C1599510rcI value;
        if (this.contentView != null && (barrageWidgetContext = this.c) != null && (interfaceC1702406epAl1 = barrageWidgetContext.al1()) != null && (value = interfaceC1702406epAl1.getValue()) != null) {
            value.a = (int) (f * (InterfaceC1584170rDY.LIZLLL.LIZ().getAlpha() / 100) * 255);
        }
    }

    public final void wh(int i) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("landscape danmuku changeRenderViewHeight:");
        sb.append(i);
        ALogger.d("dirtyRegionOpt", StringBuilderCache.release(sb));
        ViewGroup viewGroup = (ViewGroup) Ah().getParent();
        if (viewGroup != null) {
            boolValueOf = Boolean.valueOf(viewGroup.getClipChildren());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            viewGroup.setClipChildren(true);
        }
        View viewAh = Ah();
        ViewGroup.LayoutParams layoutParams = viewAh.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewAh, layoutParams);
    }

    public final void onBarrageSettingChangedEvent(BarrageSetting barrageSetting) {
        C1598410raW c1598410raW;
        C1600350rde c1600350rdeKg = Kg(barrageSetting);
        this.d = c1600350rdeKg;
        int iBh = Bh(c1600350rdeKg);
        this.n = iBh;
        zh(iBh, false);
        C1600930rea c1600930reaXh = xh();
        C1600880reV c1600880reV = this.k;
        if (c1600880reV != null) {
            c1600880reV.LJII(c1600930reaXh);
        }
        C1600270rdW c1600270rdWTh = th(barrageSetting);
        this.g = c1600270rdWTh;
        c1600270rdWTh.LIZ(c1600930reaXh.LJI);
        this.h = Ig(barrageSetting);
        this.i = Lg(barrageSetting);
        this.e = Jg(barrageSetting);
        C1600290rdY c1600290rdYUh = uh(barrageSetting);
        this.f = c1600290rdYUh;
        c1600290rdYUh.LIZ(c1600930reaXh.LJI, isScreenPortrait());
        BarrageWidgetContext barrageWidgetContext = this.c;
        if (barrageWidgetContext != null) {
            C951570alE c951570alE = barrageWidgetContext.d;
            KProperty<?>[] kPropertyArr = BarrageWidgetContext.B;
            ((InterfaceC1162304Zu) c951570alE.LIZ(barrageWidgetContext, kPropertyArr[2])).setValue(this.d);
            ((InterfaceC1162304Zu) barrageWidgetContext.e.LIZ(barrageWidgetContext, kPropertyArr[3])).setValue(this.e);
            ((InterfaceC1162304Zu) barrageWidgetContext.c.LIZ(barrageWidgetContext, kPropertyArr[1])).setValue(this.h);
            ((InterfaceC1162304Zu) barrageWidgetContext.f.LIZ(barrageWidgetContext, kPropertyArr[4])).setValue(this.g);
            ((InterfaceC1162304Zu) barrageWidgetContext.b.LIZ(barrageWidgetContext, kPropertyArr[0])).setValue(this.f);
            barrageWidgetContext.bl1().setValue(this.i);
            C1599510rcI value = barrageWidgetContext.al1().getValue();
            if (value != null) {
                value.a = (int) ((barrageSetting.getAlpha() / 100) * 255);
            }
        }
        C1600350rde c1600350rde = this.d;
        if (c1600350rde != null && (c1598410raW = this.f6671m) != null) {
            c1598410raW.LJJJLL(c1600350rde.LIZ, c1600350rde.LIZIZ);
        }
        C1598410raW c1598410raW2 = this.f6671m;
        if (c1598410raW2 != null) {
            c1598410raW2.LJJJLZIJ(barrageSetting.isLotteryOpen());
        }
    }

    public final void onToolbarLandscapeBlockEvent(C1722006hz c1722006hz) {
        boolean zBooleanValue;
        IRoomContextService dataService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        View view;
        BarrageSettingArea barrageSettingArea;
        int iLJIL;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("byte_cast_danmaku_mode", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!c1722006hz.LIZ && !zBooleanValue) {
            View view2 = this.contentView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
            Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ, "getValue(...)");
            C1600350rde c1600350rdeKg = Kg(barrageSettingLIZ);
            this.d = c1600350rdeKg;
            this.n = Bh(c1600350rdeKg);
            C1600350rde c1600350rde = this.d;
            if (c1600350rde != null) {
                barrageSettingArea = c1600350rde.LIZ;
            } else {
                barrageSettingArea = null;
            }
            if (barrageSettingArea == BarrageSettingArea.CLOSE) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null && viewGroup.getHeight() > 0) {
                    ViewGroup viewGroup2 = this.containerView;
                    if (viewGroup2 != null) {
                        iLJIL = viewGroup2.getHeight();
                    } else {
                        iLJIL = 0;
                    }
                } else {
                    iLJIL = C1621630sBy.LJIL();
                }
                this.n = iLJIL / 2;
            }
            zh(this.n, false);
            C1600880reV c1600880reV = this.k;
            if (c1600880reV != null) {
                c1600880reV.LJII(xh());
            }
        } else {
            this.contentView.setVisibility(4);
        }
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null && iInteractivityInjectService.isInVrLandscape(this.dataCenter) && (dataService = getDataService()) != null && (roomDataContext = dataService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtI5 = roomDataContext.i5()) != null && interfaceC1162204ZtI5.getValue().booleanValue() && (view = this.contentView) != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1598520rah
    public final void LJLI(Object danmakuData, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuData, "danmakuData");
        C1601800rfz<C1600910reY> c1601800rfz = this.j;
        if (c1601800rfz != null) {
            c1601800rfz.LIZ(danmakuData, z);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void zh(int i, boolean z) {
        IRoom room;
        C0IS7 value = new SettingKey<C0IS7>() { // from class: X.0rf9
            {
                new C0IS7(false, 60000L);
                new C0IS7(false, 60000L);
            }
        }.getValue();
        IRoom room2 = getRoom();
        if (room2 != null && room2.isVsRoom()) {
            return;
        }
        IRoom room3 = getRoom();
        if ((room3 != null && room3.isMergeVSRoom()) || (room = getRoom()) == null || room.isGameRoom() != 1 || !value.LIZIZ() || value.LIZ() <= 0 || i <= 0) {
            return;
        }
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        if (z) {
            wh(i);
            return;
        }
        int height = Ah().getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("landscape danmuku height from:");
        sb.append(height);
        sb.append(",to:");
        sb.append(i);
        ALogger.d("dirtyRegionOpt", StringBuilderCache.release(sb));
        if (height > i) {
            this.q = Observable.timer(value.LIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS132S0101000_32(this, i, 20), 414));
        } else {
            wh(i);
        }
    }
}
