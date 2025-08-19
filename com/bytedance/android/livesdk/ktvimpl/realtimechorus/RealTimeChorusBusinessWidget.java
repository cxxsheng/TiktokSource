package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.AbstractC19783912Ly;
import X.AbstractC650230PVq;
import X.C0AZF;
import X.C0AZG;
import X.C0BQL;
import X.C0C07;
import X.C0C58;
import X.C0C8G;
import X.C0C8V;
import X.C0C8W;
import X.C0C8X;
import X.C0C8Z;
import X.C0CBI;
import X.C0CC2;
import X.C0CC3;
import X.C0CF1;
import X.C0CIM;
import X.C0CJY;
import X.C0CL3;
import X.C0CP7;
import X.C0CP9;
import X.C0PQ2;
import X.C0PQE;
import X.C0PQF;
import X.C0PQG;
import X.C0PQH;
import X.C0PQJ;
import X.C0PQK;
import X.C0PQL;
import X.C0PQW;
import X.C0PQX;
import X.C0PQY;
import X.C0PR2;
import X.C0PRJ;
import X.C0PSH;
import X.C0PV8;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C0PWE;
import X.C0PWP;
import X.C0PWW;
import X.C0PXP;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C1987007jd;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C2529609ox;
import X.C2566809ux;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269290AaC;
import X.C269920AbD;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C311420C2n;
import X.C313100C8z;
import X.C313670CBe;
import X.C314320CDr;
import X.C315100CGr;
import X.C506080JmF;
import X.C641020OyP;
import X.C648770PQa;
import X.C648810PQe;
import X.C648850PQi;
import X.C648950PQs;
import X.C649690PTo;
import X.C650040PUx;
import X.C650160PVj;
import X.C650240PVr;
import X.C650330PWa;
import X.C654710PfO;
import X.C668970Q5s;
import X.C918490Zts;
import X.C936650aNA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC270610AcK;
import X.InterfaceC271070Ad4;
import X.InterfaceC313400CAd;
import X.InterfaceC315710CJa;
import X.InterfaceC648780PQb;
import X.InterfaceC648860PQj;
import X.InterfaceC648870PQk;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC650530PWu;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.config.RTChorusNetCellularConfig;
import com.bytedance.android.livesdk.config.RTChorusPublishDictConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.log.RTChorusJoinChorusMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.ChorusFollowCDNStartContent;
import com.bytedance.android.livesdk.message.model.KtvChorusActionMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.PlayerState;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class RealTimeChorusBusinessWidget extends C0PR2 implements InterfaceC648780PQb, C0PXP {
    public C1987007jd A;
    public int B;
    public Config.MixStreamType C;
    public boolean D;
    public MusicPanel E;
    public Disposable F;
    public Disposable G;
    public long H;
    public final C0PQF H0;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f6782J;
    public boolean K;
    public boolean L;
    public final C269290AaC L0;
    public int M;
    public final RTChorusNetCellularConfig N;

    /* renamed from: O, reason: collision with root package name */
    public ValueAnimator f6783O;
    public ValueAnimator P;
    public final C648810PQe P0;
    public String Q;
    public String R;
    public boolean S;
    public boolean T;
    public boolean U;
    public final C0AZF V;
    public C2566809ux W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f6784X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0PQE f6785Y;
    public final RealTimeChorusBusinessWidget$mExtRtcListener$1 Z;
    public RealTimeChorusViewModel d;
    public C0PQ2 e;
    public InterfaceC649360PSh h;
    public Disposable p;
    public Disposable q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f6787t;
    public PlayerState u;
    public final C0PQH v;
    public long w;
    public long x;
    public long y;
    public long z;
    public final C0PRJ f = new C0PRJ();
    public final RTChorusJoinChorusMonitor g = new RTChorusJoinChorusMonitor();
    public final CompositeDisposable i = new CompositeDisposable();
    public final long j = KtvSettingHelper.LJIIL().LIZ();
    public final long k = KtvSettingHelper.LJIIL().LIZIZ();
    public final long l = KtvSettingHelper.LJIIL().LJIILJJIL();

    /* renamed from: m, reason: collision with root package name */
    public final long f6786m = KtvSettingHelper.LJIIL().LIZJ();
    public final long n = KtvSettingHelper.LJIIL().LJ();
    public final boolean o = KtvSettingHelper.LJIIL().LIZLLL();

    @Override // X.C0PR2, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC648780PQb
    public final C1987007jd D0() {
        return this.A;
    }

    @Override // X.InterfaceC648780PQb
    public final C0PRJ Md() {
        return this.f;
    }

    @Override // X.InterfaceC648780PQb
    public final String W5() {
        return this.R;
    }

    @Override // X.InterfaceC648780PQb
    public final RTChorusJoinChorusMonitor wb() {
        return this.g;
    }

    public final C648950PQs wh() {
        int i = C648950PQs.g;
        return C269920AbD.LIZ();
    }

    @Override // X.InterfaceC648780PQb
    public final boolean B6() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return realTimeChorusViewModel.jl1();
    }

    @Override // X.InterfaceC648780PQb
    public final int LJJJJI() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return realTimeChorusViewModel.bl1();
    }

    public final void Lg() {
        Disposable disposable = this.F;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC648780PQb
    public final int X9() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return realTimeChorusViewModel.al1();
    }

    @Override // X.InterfaceC648780PQb
    public final boolean Y() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return realTimeChorusViewModel.r;
    }

    @Override // X.InterfaceC648780PQb
    public final long Y5() {
        C0PQ2 c0pq2 = this.e;
        if (c0pq2 != null) {
            return c0pq2.LIZIZ();
        }
        return 0L;
    }

    @Override // X.InterfaceC648780PQb
    public final String da() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return realTimeChorusViewModel.e;
    }

    public final C0C8G vh() {
        return (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    @Override // X.InterfaceC648780PQb
    public final long z0() {
        KtvCoreController ktvCoreController;
        C0PQ2 c0pq2 = this.e;
        if (c0pq2 != null && (ktvCoreController = c0pq2.LIZ) != null) {
            return ktvCoreController.LIZIZ();
        }
        return 0L;
    }

    @Override // X.InterfaceC648780PQb
    public final int L0() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        Integer value = realTimeChorusViewModel.l.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public final Client LJLLLLLL() {
        C0CBI c0cbiLJLJLJ;
        C0C8G c0c8gVh = vh();
        if (c0c8gVh != null && (c0cbiLJLJLJ = c0c8gVh.LJLJLJ()) != null) {
            return c0cbiLJLJLJ.getClient();
        }
        return null;
    }

    @Override // X.InterfaceC648780PQb
    public final boolean O0() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.getClass();
        return KtvSettingHelper.LJIIL().LJIILL();
    }

    public final boolean isEngineOn() {
        C0CF1.LLLIIIIL.getClass();
        C0CF1 c0cf1LIZ = C0CC3.LIZ();
        if ((c0cf1LIZ == null || !c0cf1LIZ.isEngineOn()) && !C270760AcZ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC648780PQb
    public final boolean isPlaying() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        return Intrinsics.areEqual(realTimeChorusViewModel.q.getValue(), Boolean.TRUE);
    }

    public static int zh() {
        Integer numValueOf;
        KtvContext.L1.getClass();
        InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
        if (value != null && (numValueOf = Integer.valueOf(value.LIZJ())) != null) {
            return numValueOf.intValue();
        }
        return C315100CGr.LIZ();
    }

    @Override // X.InterfaceC648780PQb
    public final void J9() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.getClass();
        realTimeChorusViewModel.il1();
        C648950PQs c648950PQsEl1 = realTimeChorusViewModel.el1();
        if (c648950PQsEl1 != null) {
            c648950PQsEl1.kl1(this, true, new AConsumerS102S0100000_15(realTimeChorusViewModel, 308));
        }
    }

    public final void Jg() {
        if (!this.p.isDisposed()) {
            return;
        }
        C0AZG.LIZ("RealTimeChorusBusinessWidget", "beginSendStreamSyncInfo");
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, this.j, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "interval(...)");
        Disposable disposableSubscribe = observableLIZIZ.subscribeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 665), 298));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.p = disposableSubscribe;
    }

    public final void Kg() {
        if (!this.q.isDisposed()) {
            return;
        }
        C0AZG.LIZ("RealTimeChorusBusinessWidget", "beginSendSyncRTS");
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, this.j, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "interval(...)");
        Disposable disposableSubscribe = observableLIZIZ.subscribeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 666), 298));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.q = disposableSubscribe;
    }

    public final float xh() {
        int iLJIIIIZZ;
        if (((Boolean) KtvSettingHelper.LJJIIZI.getValue()).booleanValue()) {
            RealTimeChorusViewModel realTimeChorusViewModel = this.d;
            RealTimeChorusViewModel realTimeChorusViewModel2 = null;
            if (realTimeChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel = null;
            }
            if (realTimeChorusViewModel.al1() != 0) {
                RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
                if (realTimeChorusViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    realTimeChorusViewModel2 = realTimeChorusViewModel3;
                }
                if (realTimeChorusViewModel2.jl1()) {
                    iLJIIIIZZ = KtvSettingHelper.LIZJ().LIZ();
                } else {
                    iLJIIIIZZ = KtvSettingHelper.LIZJ().LJIIIIZZ();
                }
                return iLJIIIIZZ;
            }
            InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL != null) {
                return interfaceC650530PWuLIZLLL.LIZJ();
            }
            return 0.0f;
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL2 != null) {
            return interfaceC650530PWuLIZLLL2.LIZJ();
        }
        return 0.0f;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0AZF] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget$mExtRtcListener$1] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0PQF] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0AaC] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0PQe] */
    public RealTimeChorusBusinessWidget() {
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.p = emptyDisposable;
        this.q = emptyDisposable;
        this.u = PlayerState.IDLE;
        this.v = new C0PQH();
        this.I = ((Boolean) C668970Q5s.LIZIZ.getValue(null, C668970Q5s.LIZ[0])).booleanValue();
        this.N = (RTChorusNetCellularConfig) KtvSettingHelper.LJJIIJ.getValue();
        this.Q = "";
        this.R = "";
        this.V = new OnMessageListener() { // from class: X.0AZF
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) throws JSONException {
                Long lValueOf;
                String str;
                C2529609ox c2529609ox;
                long roomId;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                if (iMessage instanceof KtvChorusActionMessage) {
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.a;
                    KtvChorusActionMessage ktvChorusActionMessage = (KtvChorusActionMessage) iMessage;
                    realTimeChorusBusinessWidget.getClass();
                    Integer msgType = ktvChorusActionMessage.getMsgType();
                    Long lValueOf2 = null;
                    if (msgType != null) {
                        if (msgType.intValue() == 4) {
                            Integer msgType2 = ktvChorusActionMessage.getMsgType();
                            ChorusFollowCDNStartContent startContent = ktvChorusActionMessage.getStartContent();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("msgType", msgType2);
                            if (startContent != null) {
                                lValueOf = Long.valueOf(startContent.b);
                            } else {
                                lValueOf = null;
                            }
                            jSONObject.put("roomId", lValueOf);
                            if (startContent != null) {
                                str = startContent.c;
                            } else {
                                str = null;
                            }
                            jSONObject.put("taskId", str);
                            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "ReceiverChorusActionMessage", 0, null, jSONObject, 88);
                            ChorusFollowCDNStartContent startContent2 = ktvChorusActionMessage.getStartContent();
                            if (startContent2 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onActionMessage CHORUS_FOLLOW_CDN_START: ");
                                sb.append(startContent2.c);
                                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                                C2566809ux c2566809ux = realTimeChorusBusinessWidget.W;
                                if (c2566809ux != null && (c2529609ox = c2566809ux.d) != null && c2529609ox.c != null) {
                                    realTimeChorusBusinessWidget.S = true;
                                    String str2 = startContent2.c;
                                    if ((str2 == null || str2.length() == 0) && ((Boolean) KtvSettingHelper.LJJLIIIIJ.getValue()).booleanValue()) {
                                        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C313670CBe.LJFF(realTimeChorusBusinessWidget);
                                        if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null) {
                                            roomId = value.getRoomId();
                                        } else {
                                            roomId = 0;
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mass_chorus-");
                                        sb2.append(roomId);
                                        startContent2.c = StringBuilderCache.release(sb2);
                                    }
                                    String str3 = startContent2.c;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    realTimeChorusBusinessWidget.Q = str3;
                                    realTimeChorusBusinessWidget.Fh("actionMessage");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (msgType.intValue() != 5) {
                            return;
                        }
                        Integer msgType3 = ktvChorusActionMessage.getMsgType();
                        C2499509k6 stopContent = ktvChorusActionMessage.getStopContent();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("msgType", msgType3);
                        if (stopContent != null) {
                            lValueOf2 = Long.valueOf(stopContent.b);
                        }
                        jSONObject2.put("roomId", lValueOf2);
                        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "ReceiverChorusActionMessage", 0, null, jSONObject2, 88);
                        if (ktvChorusActionMessage.getStopContent() == null) {
                            return;
                        }
                        realTimeChorusBusinessWidget.S = false;
                        realTimeChorusBusinessWidget.Hh("actionMessage");
                    }
                }
            }
        };
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0PQE
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    this.r.Ih(true);
                    return;
                }
                if (i != 2) {
                    return;
                }
                RealTimeChorusViewModel realTimeChorusViewModel = null;
                if (this.r.isEngineOn()) {
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.r;
                    RealTimeChorusViewModel realTimeChorusViewModel2 = realTimeChorusBusinessWidget.d;
                    if (realTimeChorusViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel2 = null;
                    }
                    realTimeChorusBusinessWidget.Mh(realTimeChorusViewModel2.bl1());
                }
                RealTimeChorusBusinessWidget realTimeChorusBusinessWidget2 = this.r;
                RealTimeChorusViewModel realTimeChorusViewModel3 = realTimeChorusBusinessWidget2.d;
                if (realTimeChorusViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    realTimeChorusViewModel = realTimeChorusViewModel3;
                }
                realTimeChorusBusinessWidget2.Dh(realTimeChorusViewModel.bl1());
            }
        };
        QmiHandler.setName2(transmitHandler, "RealTimeChorusBusinessWidget_<init>_mHandler");
        this.f6785Y = (C0PQE) transmitHandler;
        this.Z = new C0CIM() { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget$mExtRtcListener$1
            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void C7() {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.C0CIM, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.a;
                if (i != realTimeChorusBusinessWidget.f6787t) {
                    realTimeChorusBusinessWidget.getClass();
                }
                this.a.f6787t = i;
            }

            @Override // X.C0CIM, X.C0CL2
            public void LLIZLLLIL(String rtcRoomId, String interactId) throws JSONException {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onJoinExtRoomResult rtcRoomId ");
                sb.append(rtcRoomId);
                sb.append(" interactId ");
                sb.append(interactId);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtcRoomId", rtcRoomId);
                jSONObject.put("interactId", interactId);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "JoinExRoomEvent", 0, null, jSONObject, 88);
                this.a.U = true;
                if (C270760AcZ.LJIIIIZZ()) {
                    this.a.Fh("onJoinExtRoomResult");
                }
            }

            @Override // X.C0CIM, X.C0CL2
            public void LLLLLZ(String rtcRoomId, String interactId) throws JSONException {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExRtcRoomLocalUserLeaved rtcRoomId ");
                sb.append(rtcRoomId);
                sb.append(" interactId ");
                sb.append(interactId);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtcRoomId", rtcRoomId);
                jSONObject.put("interactId", interactId);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "LeaveExRoomEvent", 0, null, jSONObject, 88);
                this.a.U = false;
            }

            @Override // X.C0CIM, X.C0CL2
            public void LLLI(String from, String message) throws JSONException {
                long j;
                long jLIZIZ;
                long chorusID;
                List<MusicPanel> listFl1;
                MusicPanel musicPanel;
                RealTimeChorusInfo realTimeChorusInfo;
                NetworkTimeInfo networkTimeInfoLLIIIZ;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(message, "message");
                RealTimeChorusViewModel realTimeChorusViewModel = this.a.d;
                if (realTimeChorusViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel = null;
                }
                if (realTimeChorusViewModel.bl1() == 2) {
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.a;
                    realTimeChorusBusinessWidget.getClass();
                    if (StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "br_st", false, 2, (Object) null) && System.currentTimeMillis() - realTimeChorusBusinessWidget.r >= KtvSettingHelper.LJIIL().LJIIL()) {
                        JSONObject jSONObject = new JSONObject(message);
                        long j2 = JSONObjectProtectorUtils.getLong(jSONObject, "pos");
                        long j3 = JSONObjectProtectorUtils.getLong(jSONObject, "ntp");
                        if (C918490Zts.LIZLLL(JSONObjectProtectorUtils.getString(jSONObject, "br_st")) == 1) {
                            C0PQ2 c0pq2 = realTimeChorusBusinessWidget.e;
                            if (c0pq2 != null) {
                                c0pq2.LJFF();
                                return;
                            }
                            return;
                        }
                        C0PQ2 c0pq22 = realTimeChorusBusinessWidget.e;
                        if (c0pq22 != null) {
                            c0pq22.LJI("handleRoomRtsMessage");
                        }
                        Client clientLJLLLLLL = realTimeChorusBusinessWidget.LJLLLLLL();
                        if (clientLJLLLLLL != null && (networkTimeInfoLLIIIZ = clientLJLLLLLL.LLIIIZ()) != null) {
                            j = networkTimeInfoLLIIIZ.timestamp;
                        } else {
                            j = 0;
                        }
                        C0PQ2 c0pq23 = realTimeChorusBusinessWidget.e;
                        if (c0pq23 != null) {
                            jLIZIZ = c0pq23.LIZIZ();
                        } else {
                            jLIZIZ = 0;
                        }
                        long j4 = jLIZIZ - realTimeChorusBusinessWidget.y;
                        long j5 = j - realTimeChorusBusinessWidget.z;
                        realTimeChorusBusinessWidget.y = jLIZIZ;
                        realTimeChorusBusinessWidget.z = j;
                        long j6 = j - j3;
                        long j7 = j2 + j6 + realTimeChorusBusinessWidget.f6787t;
                        long j8 = jLIZIZ - j7;
                        long jCurrentTimeMillis = System.currentTimeMillis() - realTimeChorusBusinessWidget.x;
                        C648950PQs c648950PQsWh = realTimeChorusBusinessWidget.wh();
                        if (c648950PQsWh != null && (listFl1 = c648950PQsWh.fl1()) != null && (musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1)) != null && (realTimeChorusInfo = musicPanel.getRealTimeChorusInfo()) != null) {
                            chorusID = realTimeChorusInfo.getChorusID();
                        } else {
                            chorusID = 0;
                        }
                        if (j <= 0 && chorusID != 0 && chorusID != realTimeChorusBusinessWidget.H) {
                            String strValueOf = String.valueOf(chorusID);
                            RealTimeChorusViewModel realTimeChorusViewModel2 = realTimeChorusBusinessWidget.d;
                            if (realTimeChorusViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                                realTimeChorusViewModel2 = null;
                            }
                            C0PQK.LJJIIJZLJL(realTimeChorusViewModel2.bl1(), j, strValueOf, realTimeChorusBusinessWidget.isEngineOn());
                            realTimeChorusBusinessWidget.H = chorusID;
                        }
                        if (Math.abs(j8) < realTimeChorusBusinessWidget.k || jCurrentTimeMillis < realTimeChorusBusinessWidget.l) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleRoomRtsMessage localProgressDiff : ");
                        sb.append(j4);
                        sb.append(" localNtpDiff : ");
                        sb.append(j5);
                        sb.append("  audioDeviceLoopDelay : ");
                        sb.append(realTimeChorusBusinessWidget.f6787t);
                        sb.append(" curNtp : ");
                        sb.append(j);
                        sb.append(" curProgress : ");
                        sb.append(jLIZIZ);
                        sb.append(" ntpDiff : ");
                        sb.append(j6);
                        sb.append(" progressDiff : ");
                        sb.append(j8);
                        sb.append(" seekDiff : ");
                        sb.append(jCurrentTimeMillis);
                        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                        realTimeChorusBusinessWidget.x = System.currentTimeMillis();
                        C0PQ2 c0pq24 = realTimeChorusBusinessWidget.e;
                        if (c0pq24 != null) {
                            c0pq24.LJII(j7);
                        }
                        String strValueOf2 = String.valueOf(chorusID);
                        RealTimeChorusViewModel realTimeChorusViewModel3 = realTimeChorusBusinessWidget.d;
                        if (realTimeChorusViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel3 = null;
                        }
                        C0PQK.LJJIIJ(j, jLIZIZ, realTimeChorusViewModel3.bl1(), j8, strValueOf2, jCurrentTimeMillis, realTimeChorusBusinessWidget.f6787t);
                        String strValueOf3 = String.valueOf(chorusID);
                        RealTimeChorusViewModel realTimeChorusViewModel4 = realTimeChorusBusinessWidget.d;
                        if (realTimeChorusViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel4 = null;
                        }
                        C0PQL.LIZ(j, jLIZIZ, realTimeChorusViewModel4.bl1(), j8, strValueOf3, jCurrentTimeMillis, realTimeChorusBusinessWidget.f6787t);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:78:0x0235  */
            @Override // X.C0CIM, X.C0CL2
            /* renamed from: if */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void mo7if(com.ss.bytertc.engine.type.NetworkQualityStats r15, com.ss.bytertc.engine.type.NetworkQualityStats[] r16) {
                /*
                    Method dump skipped, instructions count: 903
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget$mExtRtcListener$1.mo7if(com.ss.bytertc.engine.type.NetworkQualityStats, com.ss.bytertc.engine.type.NetworkQualityStats[]):void");
            }

            @Override // X.C0CIM, X.C0CL2
            public void Yd(int i, int i2, String taskId) throws JSONException {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExtraStreamMixFailed ");
                sb.append(i);
                sb.append(' ');
                sb.append(i2);
                sb.append(' ');
                sb.append(taskId);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                jSONObject.put("mixType", i2);
                jSONObject.put("taskId", taskId);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "ChorusMixStreamFailed", 0, null, jSONObject, 88);
            }

            @Override // X.C0CIM, X.C0CL2
            public void U5(RemoteStreamKey key, StreamSycnInfoConfig.SyncInfoStreamType type, ByteBuffer data) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                super.U5(key, type, data);
                C0PQH c0pqh = this.a.v;
                c0pqh.getClass();
                if (data.remaining() != 0) {
                    String string = Charset.defaultCharset().decode(data.duplicate()).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        if (jSONObject.has("br_st")) {
                            C0PQG c0pqg = new C0PQG(jSONObject.optLong("ntp"), jSONObject.optLong("pos"), jSONObject.optLong("br_st"), jSONObject.optLong("index"));
                            Iterator<C0PQJ> it = c0pqh.LIZ.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                C0PQJ next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LIZ(c0pqg);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.str58", "ini", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // X.C0CIM, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                String idStr;
                Long chorusID;
                String idStr2;
                Long chorusID2;
                IRoom value;
                String idStr3;
                Long chorusID3;
                IRoom value2;
                IRoom value3;
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Lazy lazy = KtvSettingHelper.LJJIIJZLJL;
                if (!((C0BQL) lazy.getValue()).LIZ()) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioDeviceWarning : deviceType:");
                sb.append(i);
                sb.append(" / deviceId:");
                sb.append(deviceId);
                sb.append(" / deviceWarning:");
                sb.append(i2);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                InterfaceC1162204Zt<IRoom> room = C313670CBe.LJFF(this.a).getRoom();
                RealTimeChorusViewModel realTimeChorusViewModel = null;
                if (room != null && (value3 = room.getValue()) != null) {
                    idStr = value3.getIdStr();
                } else {
                    idStr = null;
                }
                RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.a;
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                String strUh = realTimeChorusBusinessWidget.uh(currentUserIdStr);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deviceWarning:");
                sb2.append(i2);
                String strRelease = StringBuilderCache.release(sb2);
                RealTimeChorusViewModel realTimeChorusViewModel2 = this.a.d;
                if (realTimeChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel2 = null;
                }
                RealTimeChorusUIInfo realTimeChorusUIInfo = realTimeChorusViewModel2.s;
                if (realTimeChorusUIInfo != null) {
                    chorusID = realTimeChorusUIInfo.getChorusID();
                } else {
                    chorusID = null;
                }
                C0PQL.LIZLLL(chorusID, idStr, strUh, strRelease);
                C0PQK.LJJIIZI("warning", "audio_squeal");
                RealTimeChorusViewModel realTimeChorusViewModel3 = this.a.d;
                if (realTimeChorusViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel3 = null;
                }
                Boolean value4 = realTimeChorusViewModel3.f.getValue();
                boolean zLJIIIIZZ = C270760AcZ.LJIIIIZZ();
                RealTimeChorusViewModel realTimeChorusViewModel4 = this.a.d;
                if (realTimeChorusViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel4 = null;
                }
                C648850PQi.LJIILIIL(realTimeChorusViewModel4.bl1(), value4, "device_warning", zLJIIIIZZ);
                if (i2 == 16 && !C270760AcZ.LJIIIIZZ() && this.a.LJJJJI() == 2) {
                    if (((C0BQL) lazy.getValue()).LIZIZ() > 0) {
                        Disposable disposable = this.a.G;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                        RealTimeChorusBusinessWidget realTimeChorusBusinessWidget2 = this.a;
                        realTimeChorusBusinessWidget2.L = true;
                        realTimeChorusBusinessWidget2.th(true);
                        InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJFF(this.a).getRoom();
                        if (room2 != null && (value2 = room2.getValue()) != null) {
                            idStr3 = value2.getIdStr();
                        } else {
                            idStr3 = null;
                        }
                        RealTimeChorusBusinessWidget realTimeChorusBusinessWidget3 = this.a;
                        String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr2, "getCurrentUserIdStr(...)");
                        String strUh2 = realTimeChorusBusinessWidget3.uh(currentUserIdStr2);
                        RealTimeChorusViewModel realTimeChorusViewModel5 = this.a.d;
                        if (realTimeChorusViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel5 = null;
                        }
                        RealTimeChorusUIInfo realTimeChorusUIInfo2 = realTimeChorusViewModel5.s;
                        if (realTimeChorusUIInfo2 != null) {
                            chorusID3 = realTimeChorusUIInfo2.getChorusID();
                        } else {
                            chorusID3 = null;
                        }
                        C0PQL.LIZLLL(chorusID3, idStr3, strUh2, "AudioSqueal make UnPublish");
                        C0PQK.LJJIIZI("unpublish", "audio_squeal");
                        RealTimeChorusViewModel realTimeChorusViewModel6 = this.a.d;
                        if (realTimeChorusViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel6 = null;
                        }
                        Boolean value5 = realTimeChorusViewModel6.f.getValue();
                        boolean zLJIIIIZZ2 = C270760AcZ.LJIIIIZZ();
                        RealTimeChorusViewModel realTimeChorusViewModel7 = this.a.d;
                        if (realTimeChorusViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        } else {
                            realTimeChorusViewModel = realTimeChorusViewModel7;
                        }
                        C648850PQi.LJIILIIL(realTimeChorusViewModel.bl1(), value5, "unpublish", zLJIIIIZZ2);
                        RealTimeChorusBusinessWidget realTimeChorusBusinessWidget4 = this.a;
                        Observable<Long> observableTimer = Observable.timer(((C0BQL) lazy.getValue()).LIZIZ(), TimeUnit.MILLISECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this.a, 667), 298));
                        RxUtilKt.LIZIZ(disposableSubscribe, this.a.i);
                        realTimeChorusBusinessWidget4.G = disposableSubscribe;
                        return;
                    }
                    InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJFF(this.a).getRoom();
                    if (room3 != null && (value = room3.getValue()) != null) {
                        idStr2 = value.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget5 = this.a;
                    String currentUserIdStr3 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(currentUserIdStr3, "getCurrentUserIdStr(...)");
                    String strUh3 = realTimeChorusBusinessWidget5.uh(currentUserIdStr3);
                    RealTimeChorusViewModel realTimeChorusViewModel8 = this.a.d;
                    if (realTimeChorusViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel8 = null;
                    }
                    RealTimeChorusUIInfo realTimeChorusUIInfo3 = realTimeChorusViewModel8.s;
                    if (realTimeChorusUIInfo3 != null) {
                        chorusID2 = realTimeChorusUIInfo3.getChorusID();
                    } else {
                        chorusID2 = null;
                    }
                    C0PQL.LIZLLL(chorusID2, idStr2, strUh3, "AudioSqueal Do Nothing");
                    C0PQK.LJJIIZI("only record", "audio_squeal");
                    RealTimeChorusViewModel realTimeChorusViewModel9 = this.a.d;
                    if (realTimeChorusViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel9 = null;
                    }
                    Boolean value6 = realTimeChorusViewModel9.f.getValue();
                    boolean zLJIIIIZZ3 = C270760AcZ.LJIIIIZZ();
                    RealTimeChorusViewModel realTimeChorusViewModel10 = this.a.d;
                    if (realTimeChorusViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    } else {
                        realTimeChorusViewModel = realTimeChorusViewModel10;
                    }
                    C648850PQi.LJIILIIL(realTimeChorusViewModel.bl1(), value6, "audio_squeal", zLJIIIIZZ3);
                }
            }

            @Override // X.C0CIM, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNetworkDetectionResult rtt ");
                sb.append(i2);
                sb.append(" lostRate ");
                sb.append(d);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                if (KtvSettingHelper.LJIJI().LIZ()) {
                    this.a.A = new C1987007jd(KtvSettingHelper.LJIJI().LIZJ(), KtvSettingHelper.LJIJI().LIZIZ());
                } else {
                    this.a.A = new C1987007jd(i2, d);
                }
            }
        };
        this.H0 = new C0PQJ() { // from class: X.0PQF
            @Override // X.C0PQJ
            public final void LIZ(C0PQG info) throws JSONException {
                long j;
                long jLIZIZ;
                long chorusID;
                List<MusicPanel> listFl1;
                MusicPanel musicPanel;
                RealTimeChorusInfo realTimeChorusInfo;
                NetworkTimeInfo networkTimeInfoLLIIIZ;
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.r = System.currentTimeMillis();
                RealTimeChorusViewModel realTimeChorusViewModel = this.LIZ.d;
                if (realTimeChorusViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel = null;
                }
                if (realTimeChorusViewModel.bl1() == 2) {
                    this.LIZ.Lg();
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.LIZ;
                    C0PQ2 c0pq2 = realTimeChorusBusinessWidget.e;
                    if (c0pq2 != null && c0pq2.LIZIZ != null) {
                        realTimeChorusBusinessWidget.g.LIZJ(System.currentTimeMillis(), "seek_sync_info_time");
                    }
                    if (info.LIZLLL() == 1) {
                        C0PQ2 c0pq22 = this.LIZ.e;
                        if (c0pq22 != null) {
                            c0pq22.LJFF();
                            return;
                        }
                        return;
                    }
                    C0PQ2 c0pq23 = this.LIZ.e;
                    if (c0pq23 != null) {
                        c0pq23.LJI("onReceivedSyncInfo");
                    }
                    Client clientLJLLLLLL = this.LIZ.LJLLLLLL();
                    if (clientLJLLLLLL != null && (networkTimeInfoLLIIIZ = clientLJLLLLLL.LLIIIZ()) != null) {
                        j = networkTimeInfoLLIIIZ.timestamp;
                    } else {
                        j = 0;
                    }
                    C0PQ2 c0pq24 = this.LIZ.e;
                    if (c0pq24 != null) {
                        jLIZIZ = c0pq24.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget2 = this.LIZ;
                    long j2 = jLIZIZ - realTimeChorusBusinessWidget2.y;
                    long j3 = j - realTimeChorusBusinessWidget2.z;
                    realTimeChorusBusinessWidget2.y = jLIZIZ;
                    realTimeChorusBusinessWidget2.z = j;
                    long jLIZ = j - info.LIZ();
                    long jLIZJ = info.LIZJ() + jLIZ + this.LIZ.f6787t;
                    long j4 = jLIZIZ - jLIZJ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget3 = this.LIZ;
                    long j5 = jCurrentTimeMillis - realTimeChorusBusinessWidget3.w;
                    C648950PQs c648950PQsWh = realTimeChorusBusinessWidget3.wh();
                    if (c648950PQsWh != null && (listFl1 = c648950PQsWh.fl1()) != null && (musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1)) != null && (realTimeChorusInfo = musicPanel.getRealTimeChorusInfo()) != null) {
                        chorusID = realTimeChorusInfo.getChorusID();
                    } else {
                        chorusID = 0;
                    }
                    if (j <= 0 && chorusID != 0 && chorusID != this.LIZ.H) {
                        String strValueOf = String.valueOf(chorusID);
                        RealTimeChorusViewModel realTimeChorusViewModel2 = this.LIZ.d;
                        if (realTimeChorusViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel2 = null;
                        }
                        C0PQK.LJJIIJZLJL(realTimeChorusViewModel2.bl1(), j, strValueOf, this.LIZ.isEngineOn());
                        this.LIZ.H = chorusID;
                    }
                    long jAbs = Math.abs(j4);
                    RealTimeChorusBusinessWidget realTimeChorusBusinessWidget4 = this.LIZ;
                    if (jAbs < realTimeChorusBusinessWidget4.k || j5 < realTimeChorusBusinessWidget4.l) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceivedSyncInfo localProgressDiff : ");
                    sb.append(j2);
                    sb.append(" localNtpDiff : ");
                    sb.append(j3);
                    sb.append("  audioDeviceLoopDelay : ");
                    sb.append(this.LIZ.f6787t);
                    sb.append(" curNtp : ");
                    sb.append(j);
                    sb.append(" curProgress : ");
                    sb.append(jLIZIZ);
                    sb.append(" ntpDiff : ");
                    sb.append(jLIZ);
                    sb.append(" progressDiff : ");
                    sb.append(j4);
                    sb.append(" seekDiff : ");
                    sb.append(j5);
                    C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                    this.LIZ.w = System.currentTimeMillis();
                    C0PQ2 c0pq25 = this.LIZ.e;
                    if (c0pq25 != null) {
                        c0pq25.LJII(jLIZJ);
                    }
                    String strValueOf2 = String.valueOf(chorusID);
                    RealTimeChorusViewModel realTimeChorusViewModel3 = this.LIZ.d;
                    if (realTimeChorusViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel3 = null;
                    }
                    C0PQK.LJJIIJ(j, jLIZIZ, realTimeChorusViewModel3.bl1(), j4, strValueOf2, j5, this.LIZ.f6787t);
                    String strValueOf3 = String.valueOf(chorusID);
                    RealTimeChorusViewModel realTimeChorusViewModel4 = this.LIZ.d;
                    if (realTimeChorusViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel4 = null;
                    }
                    C0PQL.LIZ(j, jLIZIZ, realTimeChorusViewModel4.bl1(), j4, strValueOf3, j5, this.LIZ.f6787t);
                }
            }
        };
        this.L0 = new InterfaceC271070Ad4() { // from class: X.0AaC
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel musicPanel) {
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i, String str) {
                String strLJIJJ;
                KtvMusic music;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download music ");
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    strLJIJJ = music.LJIJJ();
                } else {
                    strLJIJJ = null;
                }
                sb.append(strLJIJJ);
                sb.append(" failed errorCode: ");
                sb.append(i);
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                String strLJIJJ;
                KtvMusic music;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download music ");
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    strLJIJJ = music.LJIJJ();
                } else {
                    strLJIJJ = null;
                }
                sb.append(strLJIJJ);
                sb.append(" successed");
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            }
        };
        this.P0 = new C649690PTo() { // from class: X.0PQe
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final boolean LIZJ() {
                C311420C2n.c.getClass();
                return C648770PQa.LJI();
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.AbstractC650250PVs r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "sideEffect"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    boolean r0 = r6 instanceof X.C650280PVv
                    if (r0 == 0) goto L3b
                    X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
                    r0.getClass()
                    com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
                    X.04Zy r0 = r0.nl1()
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
                    r3 = 0
                    if (r0 == 0) goto L3c
                    long r1 = r0.LIZIZ()
                    java.lang.Long r0 = r0.LJFF()
                    if (r0 == 0) goto L2e
                    long r3 = r0.longValue()
                L2e:
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 >= 0) goto L3c
                    java.lang.String r1 = "cut"
                L34:
                    com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = r5.LIZ
                    com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.E
                    com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget.Bh(r0, r1)
                L3b:
                    return
                L3c:
                    java.lang.String r1 = "normal"
                    goto L34
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C648810PQe.LIZIZ(X.0PVs):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
                MusicPanel musicPanelLIZIZ;
                Integer value;
                KtvMusic music;
                InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
                InterfaceC649360PSh value2;
                C0PVZ curState;
                Intrinsics.checkNotNullParameter(transition, "transition");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKtvStateChange ");
                sb.append(((C0PVZ) transition.LIZJ).LIZ);
                sb.append(" role :");
                RealTimeChorusViewModel realTimeChorusViewModel = this.LIZ.d;
                KtvMusic music2 = null;
                if (realTimeChorusViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel = null;
                }
                sb.append(Integer.valueOf(realTimeChorusViewModel.fl1()));
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                MusicPanel musicPanelLIZIZ2 = ((C0PVZ) transition.LIZJ).LIZIZ();
                if (musicPanelLIZIZ2 != null) {
                    this.LIZ.E = musicPanelLIZIZ2;
                }
                RealTimeChorusViewModel realTimeChorusViewModel2 = this.LIZ.d;
                if (realTimeChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel2 = null;
                }
                if (realTimeChorusViewModel2.fl1() == 2) {
                    this.LIZ.Jh((C0PVZ) transition.LIZJ);
                } else {
                    STATE state = transition.LIZJ;
                    if (state instanceof C0PWE) {
                        this.LIZ.u = PlayerState.PLAYING;
                    } else if (state instanceof C0PWA) {
                        RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = this.LIZ;
                        realTimeChorusBusinessWidget.u = PlayerState.PLAYING;
                        RealTimeChorusViewModel realTimeChorusViewModel3 = realTimeChorusBusinessWidget.d;
                        if (realTimeChorusViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel3 = null;
                        }
                        if (realTimeChorusViewModel3.bl1() == 1) {
                            this.LIZ.Jg();
                            this.LIZ.Kg();
                        }
                    } else if (state instanceof C0PWB) {
                        this.LIZ.u = PlayerState.PAUSED;
                    } else if (state instanceof C650160PVj) {
                        RealTimeChorusBusinessWidget realTimeChorusBusinessWidget2 = this.LIZ;
                        realTimeChorusBusinessWidget2.u = PlayerState.IDLE;
                        realTimeChorusBusinessWidget2.p.dispose();
                        realTimeChorusBusinessWidget2.q.dispose();
                        realTimeChorusBusinessWidget2.B = 0;
                        RealTimeChorusViewModel realTimeChorusViewModel4 = this.LIZ.d;
                        if (realTimeChorusViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            realTimeChorusViewModel4 = null;
                        }
                        realTimeChorusViewModel4.s = null;
                        C648850PQi.LJIIIZ();
                        C310600Bzj.LIZ = false;
                        C310600Bzj.LIZIZ = false;
                    }
                }
                STATE state2 = transition.LIZ;
                if ((state2 instanceof C0PWB) && (transition.LIZJ instanceof C0PWA)) {
                    this.LIZ.Lh("resume");
                } else if ((state2 instanceof C0PWA) && (transition.LIZJ instanceof C0PWB)) {
                    this.LIZ.Lh("pause");
                }
                RealTimeChorusViewModel realTimeChorusViewModel5 = this.LIZ.d;
                if (realTimeChorusViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel5 = null;
                }
                realTimeChorusViewModel5.getClass();
                if (transition.LIZJ instanceof C0PWA) {
                    C0AZG.LIZ("RealTimeChorusViewModel", "handleSingingState need check local leave status ");
                    KtvContext.L1.getClass();
                    KtvContext ktvContextLJI = C0PWP.LJI();
                    if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value2 = interfaceC1162704ZyOl1.getValue()) != null && (curState = value2.getCurState()) != null) {
                        musicPanelLIZIZ = curState.LIZIZ();
                    } else {
                        musicPanelLIZIZ = null;
                    }
                    C648820PQf c648820PQf = realTimeChorusViewModel5.i;
                    if (c648820PQf.LIZIZ) {
                        MusicPanel musicPanel = c648820PQf.LIZ;
                        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                            if (musicPanelLIZIZ != null) {
                                music2 = musicPanelLIZIZ.getMusic();
                            }
                            if (KtvUtilsKt.LJIJJLI(music, music2)) {
                                return;
                            }
                        }
                        if (!realTimeChorusViewModel5.kl1() && (realTimeChorusViewModel5.bl1() != 2 || (value = realTimeChorusViewModel5.l.getValue()) == null || value.intValue() != 2)) {
                            return;
                        }
                        C0AZG.LIZ("RealTimeChorusViewModel", "handleSingingState music not match so need leave");
                        realTimeChorusViewModel5.ol1(0.0d, 2, -1L, AFLambdaS369S0000000_15.get$arr$(248));
                    }
                }
            }
        };
    }

    public final void Ah() {
        Client clientLJLLLLLL;
        C0C8G c0c8gVh;
        C0CBI c0cbiLJLJLJ;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        Client clientLJLLLLLL2;
        C0PQ2 c0pq2;
        Client clientLJLLLLLL3 = LJLLLLLL();
        RealTimeChorusViewModel realTimeChorusViewModel = null;
        if (clientLJLLLLLL3 != null) {
            RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
            if (realTimeChorusViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel2 = null;
            }
            clientLJLLLLLL3.LLIFFJFJJ(realTimeChorusViewModel2.g.getValue(), KtvSettingHelper.LJJ());
        }
        RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
        if (realTimeChorusViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel3 = null;
        }
        realTimeChorusViewModel3.il1();
        Client clientLJLLLLLL4 = LJLLLLLL();
        if (clientLJLLLLLL4 != null) {
            clientLJLLLLLL4.LLIIIZ();
        }
        if (((Boolean) KtvSettingHelper.LJJLIIIJ.getValue()).booleanValue() && (c0pq2 = this.e) != null) {
            c0pq2.LIZLLL();
        }
        QmiHandler.removeMessages2(this.f6785Y, 2);
        QmiHandler.removeMessages2(this.f6785Y, 1);
        sendEmptyMessage(1);
        sendEmptyMessageDelayed(2, 600L);
        RealTimeChorusViewModel realTimeChorusViewModel4 = this.d;
        if (realTimeChorusViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            realTimeChorusViewModel = realTimeChorusViewModel4;
        }
        if (realTimeChorusViewModel.a && (clientLJLLLLLL2 = LJLLLLLL()) != null) {
            clientLJLLLLLL2.LLIIL(false);
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            C0AZG.LIZ("RealTimeChorusBusinessWidget", "tryUnMuteSelf join chorus need open audio capture");
            C0C8G c0c8gVh2 = vh();
            if (c0c8gVh2 != null && (interfaceC313400CAdMw = c0c8gVh2.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
                iLinkMediaManagerLIZ.LJJJJL("join chorus need open audio capture");
            }
        } else if (this.S && (clientLJLLLLLL = LJLLLLLL()) != null) {
            clientLJLLLLLL.LJZL();
        }
        if (((Boolean) KtvSettingHelper.LJJII.getValue()).booleanValue() && (c0c8gVh = vh()) != null && (c0cbiLJLJLJ = c0c8gVh.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJJJI();
        }
        if (KtvSettingHelper.LJIIL().LJII()) {
            Ch(this, true, (int) KtvSettingHelper.LJIIL().LJI());
        } else {
            Ch(this, false, 0);
        }
    }

    public final void Nh() {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        RealTimeChorusViewModel realTimeChorusViewModel2 = null;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        boolean zJl1 = realTimeChorusViewModel.jl1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updateVolumeByLeadMode isChorusLeader : ");
        sb.append(zJl1);
        sb.append("  currentChorusMode ");
        RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
        if (realTimeChorusViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel3 = null;
        }
        sb.append(realTimeChorusViewModel3.al1());
        sb.append(" updateVoiceVolume");
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
        if (((Boolean) KtvSettingHelper.LJJIIZ.getValue()).booleanValue()) {
            RealTimeChorusViewModel realTimeChorusViewModel4 = this.d;
            if (realTimeChorusViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel4 = null;
            }
            if (realTimeChorusViewModel4.al1() != 0) {
                RealTimeChorusViewModel realTimeChorusViewModel5 = this.d;
                if (realTimeChorusViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    realTimeChorusViewModel2 = realTimeChorusViewModel5;
                }
                if (realTimeChorusViewModel2.jl1()) {
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL != null) {
                        interfaceC650530PWuLIZLLL.LJJIJIIJIL(KtvSettingHelper.LIZJ().LIZ(), false, true);
                    }
                } else {
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL2 != null) {
                        interfaceC650530PWuLIZLLL2.LJJIJIIJIL(KtvSettingHelper.LIZJ().LJIIIIZZ(), false, true);
                    }
                }
            } else {
                float fFloatValue = C0C07.LJJLIIIJLLLLLLLZ.LIZ().floatValue() * KtvSettingHelper.LIZJ().getMaxVoiceVolume();
                InterfaceC650530PWu interfaceC650530PWuLIZLLL3 = KSongTuningPanelHelperKt.LIZLLL();
                if (interfaceC650530PWuLIZLLL3 != null) {
                    interfaceC650530PWuLIZLLL3.LJJIJIIJIL(fFloatValue, false, true);
                }
            }
        }
        C310600Bzj.LIZIZ = zJl1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String subRoomToken;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        IRoom value2;
        ILinkInitResult linkInitResult;
        IRoom value3;
        ILinkInitResult linkInitResult2;
        C0PQ2 c0pq2;
        Client clientLJLLLLLL;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(RealTimeChorusBusinessWidget$initDataContext$pair$1.INSTANCE);
        C311420C2n c311420C2n = (C311420C2n) pairLIZ.getFirst();
        c311420C2n.Zk1().LIZLLL(this);
        C183Q.LIZ(C311420C2n.class, c311420C2n);
        this.i.add((Disposable) pairLIZ.getSecond());
        C654710PfO c654710PfO = C654710PfO.LIZ;
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory(context, dataCenter) { // from class: X.0BMG
            public final Context a;
            public final DataCenter b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(RealTimeChorusViewModel.class)) {
                    return new RealTimeChorusViewModel(this.a, this.b);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown model ");
                sb.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = context;
                this.b = dataCenter;
            }
        };
        c654710PfO.getClass();
        RealTimeChorusViewModel realTimeChorusViewModel = (RealTimeChorusViewModel) C654710PfO.LIZ(this, factory).get(RealTimeChorusViewModel.class);
        this.d = realTimeChorusViewModel;
        C2566809ux chorusCDNInfo = null;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        AObjectS145S0100000_5 aObjectS145S0100000_5 = new AObjectS145S0100000_5(this, 28);
        realTimeChorusViewModel.getClass();
        realTimeChorusViewModel.p.observe(this, aObjectS145S0100000_5);
        RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
        if (realTimeChorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel2 = null;
        }
        NextLiveData<Integer> nextLiveData = realTimeChorusViewModel2.l;
        if (nextLiveData != null) {
            nextLiveData.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 673)));
        }
        RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
        if (realTimeChorusViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel3 = null;
        }
        realTimeChorusViewModel3.f.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 674)));
        RealTimeChorusViewModel realTimeChorusViewModel4 = this.d;
        if (realTimeChorusViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel4 = null;
        }
        realTimeChorusViewModel4.d.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 675)));
        RealTimeChorusViewModel realTimeChorusViewModel5 = this.d;
        if (realTimeChorusViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel5 = null;
        }
        realTimeChorusViewModel5.k.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 676)));
        RealTimeChorusViewModel realTimeChorusViewModel6 = this.d;
        if (realTimeChorusViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel6 = null;
        }
        realTimeChorusViewModel6.n.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 677)));
        RealTimeChorusViewModel realTimeChorusViewModel7 = this.d;
        if (realTimeChorusViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel7 = null;
        }
        realTimeChorusViewModel7.g.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 678)));
        RealTimeChorusViewModel realTimeChorusViewModel8 = this.d;
        if (realTimeChorusViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel8 = null;
        }
        realTimeChorusViewModel8.f6796m.observe(this, new C506080JmF(new ALambdaS899S0100000_15(this, 679)));
        KtvContext.L1.getClass();
        this.h = C0PWP.LJI().ol1().getValue();
        RxUtilKt.LIZIZ(C0PWP.LJI().ol1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 680), 298)), this.i);
        InterfaceC649360PSh interfaceC649360PSh = this.h;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "effect"), this.P0, false);
        }
        if (LJLLLLLL() != null && (clientLJLLLLLL = LJLLLLLL()) != null) {
            clientLJLLLLLL.LLIIIZ();
        }
        C0PQW.LLLIIII.getClass();
        C0PQW c0pqwLIZ = C0CC2.LIZ();
        if (c0pqwLIZ != null) {
            c0pqwLIZ.G(this.Z);
        }
        InterfaceC648860PQj.LLLIIIL.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            interfaceC648860PQjLIZ.G(this.Z);
        }
        this.e = new C0PQ2();
        if (((Boolean) KtvSettingHelper.LJJLIIIJ.getValue()).booleanValue() && (c0pq2 = this.e) != null) {
            c0pq2.LIZLLL();
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0C8X.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 668), 298)), this.i);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0C8V.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 669), 298)), this.i);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C313100C8z.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 670), 298)), this.i);
        if (this.I && LJLLLLLL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate client is not null  ");
            RealTimeChorusViewModel realTimeChorusViewModel9 = this.d;
            if (realTimeChorusViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel9 = null;
            }
            sb.append(uh(realTimeChorusViewModel9.dl1()));
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            Ah();
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0C8W.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 671), 298)), this.i);
        C0PQH c0pqh = this.v;
        C0PQF listener = this.H0;
        c0pqh.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!c0pqh.LIZ.contains(listener)) {
            c0pqh.LIZ.add(listener);
        }
        if (C270760AcZ.LJIIIIZZ()) {
            RealTimeChorusViewModel realTimeChorusViewModel10 = this.d;
            if (realTimeChorusViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel10 = null;
            }
            NextLiveData<String> nextLiveData2 = realTimeChorusViewModel10.g;
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJFF(this).getRoom();
            if (room != null && (value3 = room.getValue()) != null && (linkInitResult2 = value3.getLinkInitResult()) != null) {
                subRoomToken = linkInitResult2.getSubRoomToken();
            } else {
                subRoomToken = null;
            }
            nextLiveData2.setValue(subRoomToken);
            InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJFF(this).getRoom();
            if (room2 != null && (value2 = room2.getValue()) != null && (linkInitResult = value2.getLinkInitResult()) != null) {
                chorusCDNInfo = linkInitResult.getChorusCDNInfo();
            }
            this.W = chorusCDNInfo;
            if (chorusCDNInfo == null) {
                this.W = C0C58.LJIIL().LJIIJJI;
            }
            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C313670CBe.LJFF(this);
            if (interfaceC1591810rPsLJFF != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJFF.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                value.addMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this.V);
            }
        }
        C648950PQs c648950PQsWh = wh();
        if (c648950PQsWh != null) {
            c648950PQsWh.kl1(this, true, new AConsumerS93S0100000_5(this, 51));
        }
        C0PWP.LJI().Cl1().getValue().LIZJ(this, 5.0f);
        if (((Boolean) KtvSettingHelper.LLF.getValue()).booleanValue()) {
            RxUtilKt.LIZIZ(C0PWP.LJI().nl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 672), 298)), this.i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget.onDestroy():void");
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    @Override // X.InterfaceC648780PQb
    public final void setChorusCDNInfo(C2566809ux cdnInfo) {
        Intrinsics.checkNotNullParameter(cdnInfo, "cdnInfo");
        this.W = cdnInfo;
    }

    @Override // X.InterfaceC648780PQb
    public final void N8(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.g.setValue(token);
    }

    @Override // X.InterfaceC648780PQb
    public final void o3(boolean z) {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.q.setValue(Boolean.valueOf(z));
    }

    public final void Dh(int i) {
        C0PVZ curState;
        MusicPanel musicPanel;
        if (i != 2) {
            if (i != 3 && i != 4) {
                return;
            }
            C0PQ2 c0pq2 = this.e;
            RealTimeChorusViewModel realTimeChorusViewModel = null;
            if (c0pq2 != null) {
                musicPanel = c0pq2.LIZIZ;
            } else {
                musicPanel = null;
            }
            if (musicPanel == null) {
                RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
                if (realTimeChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    realTimeChorusViewModel = realTimeChorusViewModel2;
                }
                if (realTimeChorusViewModel.h != 2) {
                    return;
                }
            }
            C0AZG.LIZ("RealTimeChorusBusinessWidget", "lastRole is vice now stop Music");
            this.s = 0L;
            C0PQ2 c0pq22 = this.e;
            if (c0pq22 != null) {
                c0pq22.LJIIIIZZ();
            }
            this.f6784X = false;
            return;
        }
        InterfaceC649360PSh interfaceC649360PSh = this.h;
        if (interfaceC649360PSh == null || (curState = interfaceC649360PSh.getCurState()) == null) {
            return;
        }
        Jh(curState);
    }

    public final void Hh(String str) {
        C0CBI c0cbiLJLJLJ;
        Client client;
        if (!this.T) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPushChorusCDN failed isChorusCDNStreamPushing: ");
            sb.append(this.T);
            sb.append(' ');
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            return;
        }
        this.T = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopPushChorusCDN lastPushTaskId ");
        sb2.append(this.Q);
        sb2.append("  source ");
        sb2.append(str);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb2));
        C0C8G c0c8gVh = vh();
        if (c0c8gVh != null && (c0cbiLJLJLJ = c0c8gVh.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.LLLIL(this.Q);
        }
    }

    public final void Lh(String str) {
        long musicId;
        Number numberValueOf;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRealTimeChorusDuration ;; source: ");
        sb.append(str);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value == null) {
            return;
        }
        MusicPanel musicPanel = this.E;
        if (musicPanel != null) {
            musicId = musicPanel.getMusicId();
        } else {
            musicId = 0;
        }
        InterfaceC649360PSh interfaceC649360PSh = this.h;
        if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            numberValueOf = Long.valueOf(musicPanelLIZIZ.getMusicId());
        } else {
            numberValueOf = -1;
        }
        if ((numberValueOf instanceof Long) && musicId == numberValueOf.longValue()) {
            if (value.LJIILL) {
                if (C648850PQi.LIZ != 0) {
                    C648850PQi.LIZIZ += System.currentTimeMillis() - C648850PQi.LIZ;
                    return;
                }
                return;
            }
            C648850PQi.LIZ = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.android.livelinksdk.Client] */
    public final void th(final boolean z) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.P;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            return;
        }
        ValueAnimator valueAnimator3 = this.f6783O;
        if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator = this.f6783O) != null) {
            valueAnimator.cancel();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LJLLLLLL();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(xh(), 0.0f);
        this.P = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration((long) (((RTChorusPublishDictConfig) KtvSettingHelper.LJJJJZ.getValue()).getDuration() * 1000));
        }
        ValueAnimator valueAnimator4 = this.P;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0PQU
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL != null) {
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        interfaceC650530PWuLIZLLL.LJJIJIIJIL(((Float) animatedValue).floatValue(), false, false);
                    }
                }
            });
        }
        ValueAnimator valueAnimator5 = this.P;
        if (valueAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator5, new AnimatorListenerAdapter() { // from class: X.0PQT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Client client;
                    Client client2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    Client client3 = objectRef.element;
                    if (client3 != null) {
                        client3.LJLJLJ(true, "chorus_stop_push");
                    }
                    if (KtvSettingHelper.LJIIL().getRoomExNeedMute() && this.LJJJJI() == 1 && (client2 = objectRef.element) != null) {
                        client2.LLIZ();
                    }
                    if (!KtvSettingHelper.LJIIL().LJIIJ() && z && (client = objectRef.element) != null) {
                        client.LLIIL(false);
                    }
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL != null) {
                        interfaceC650530PWuLIZLLL.LJJIJIIJIL(this.xh(), false, true);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z2) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z2);
                }
            });
        }
        ValueAnimator valueAnimator6 = this.P;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040 A[EDGE_INSN: B:35:0x0040->B:19:0x0040 BREAK  A[LOOP:0: B:11:0x0022->B:36:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String uh(java.lang.String r5) {
        /*
            r4 = this;
            X.0CC2 r0 = X.C0PQW.LLLIIII
            r0.getClass()
            X.0PQW r0 = X.C0CC2.LIZ()
            r3 = 0
            if (r0 == 0) goto L4f
            X.0PQW r0 = X.C0CC2.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
        L16:
            if (r0 == 0) goto L4a
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L4a
            java.util.Iterator r2 = r0.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.getIdString()
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L22
            r3 = r1
        L40:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r3 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r3
            if (r3 == 0) goto L4a
            java.lang.String r0 = r3.getInteractId()
            if (r0 != 0) goto L4c
        L4a:
            java.lang.String r0 = ""
        L4c:
            return r0
        L4d:
            r0 = r3
            goto L39
        L4f:
            X.0CC3 r0 = X.C0CF1.LLLIIIIL
            r0.getClass()
            X.0CF1 r0 = X.C0CC3.LIZ()
            if (r0 == 0) goto L65
            X.0CF1 r0 = X.C0CC3.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            goto L16
        L65:
            X.0CDr r0 = X.InterfaceC648860PQj.LLLIIIL
            r0.getClass()
            X.0PQj r0 = X.C314320CDr.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget.uh(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Eh(com.bytedance.android.livesdk.message.model.MusicPanel r11) {
        /*
            r10 = this;
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            r2.element = r11
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJJIJIIJIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 == 0) goto L4b
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIII(r11)
            if (r0 != 0) goto Laa
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJIIJIL(r11)
            if (r0 != 0) goto Laa
            X.0PQs r0 = r10.wh()
            r1 = 0
            if (r0 == 0) goto Laa
            java.util.List r0 = r0.fl1()
            if (r0 == 0) goto Laa
            java.lang.Object r1 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJLIJ(r1, r0)
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = (com.bytedance.android.livesdk.message.model.MusicPanel) r1
            if (r1 == 0) goto Laa
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r1.getMusic()
            if (r0 == 0) goto Laa
            long r7 = r0.LJIILIIL()
            long r5 = r11.getMusicId()
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto Laa
        L49:
            r2.element = r1
        L4b:
            com.bytedance.android.livesdk.config.RealTimeChorusDownloadOptConfig r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIIZILJ()
            boolean r0 = r0.getEnableOptimize()
            if (r0 == 0) goto L9a
            T r0 = r2.element
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            boolean r3 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIILIIL(r0)
        L5d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startPlayMusic，"
            r1.append(r0)
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r11.getMusic()
            if (r0 == 0) goto L70
            java.lang.String r4 = r0.LJIJJ()
        L70:
            r1.append(r4)
            java.lang.String r0 = "，canSetBgm："
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RealTimeChorusBusinessWidget"
            X.C0AZG.LIZ(r0, r1)
            if (r3 == 0) goto Lac
            X.0PQ2 r0 = r10.e
            if (r0 == 0) goto L99
            T r1 = r2.element
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = (com.bytedance.android.livesdk.message.model.MusicPanel) r1
            int r2 = zh()
            r3 = 0
            r5 = 0
            r6 = 0
            r0.LIZ(r1, r2, r3, r5, r6)
        L99:
            return
        L9a:
            com.bytedance.android.live.ktv.common.music.download.KtvMusicManager r0 = com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LIZ
            T r1 = r2.element
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = (com.bytedance.android.livesdk.message.model.MusicPanel) r1
            java.lang.String r0 = "panel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r3 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIL(r1)
            goto L5d
        Laa:
            r1 = r11
            goto L49
        Lac:
            com.bytedance.android.livesdk.config.RealTimeChorusDownloadOptConfig r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIIZILJ()
            boolean r0 = r0.getEnableOptimize()
            if (r0 == 0) goto Ld1
            X.0PRJ r3 = r10.f
            T r2 = r2.element
            com.bytedance.android.livesdk.message.model.MusicPanel r2 = (com.bytedance.android.livesdk.message.model.MusicPanel) r2
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIIJJI
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            X.0PQO r0 = new X.0PQO
            r0.<init>()
            X.C0PRJ.LIZ(r3, r2, r0, r1)
            return
        Ld1:
            com.bytedance.android.live.ktv.common.music.download.KtvMusicManager r3 = com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LIZ
            T r4 = r2.element
            com.bytedance.android.livesdk.message.model.MusicPanel r4 = (com.bytedance.android.livesdk.message.model.MusicPanel) r4
            X.0PQN r5 = new X.0PQN
            r5.<init>()
            r6 = 0
            r7 = 0
            r9 = 28
            r8 = r6
            com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LJ(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget.Eh(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public final void Fh(String str) throws JSONException {
        String str2;
        long roomId;
        IRoom value;
        C2529609ox c2529609ox;
        boolean z = true;
        if (!this.T && LJLLLLLL() != null && this.U && this.S) {
            this.T = true;
            C2566809ux c2566809ux = this.W;
            if (c2566809ux != null && (c2529609ox = c2566809ux.d) != null) {
                str2 = c2529609ox.c;
            } else {
                str2 = null;
            }
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJFF(this).getRoom();
            if (room != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPushChorusCDNStream roomId ");
            sb.append(roomId);
            sb.append(",taskId ");
            sb.append(this.Q);
            sb.append(" streamUrl ");
            sb.append(str2);
            sb.append(" source ");
            sb.append(str);
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            String taskId = this.Q;
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("roomId", roomId);
            jSONObject.put("taskId", taskId);
            jSONObject.put("streamUrl", str2);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "StartPushCDNStream", 0, null, jSONObject, 88);
            if (str2 != null) {
                C0PQW.LLLIIII.getClass();
                C0PQW c0pqwLIZ = C0CC2.LIZ();
                if (c0pqwLIZ != null) {
                    c0pqwLIZ.Lf(roomId, this.Q, str2);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startPushChorusCDN failed isChorusCDNStreamPushing:  ");
        sb2.append(this.T);
        sb2.append(" client == null: ");
        if (LJLLLLLL() != null) {
            z = false;
        }
        sb2.append(z);
        sb2.append("  isExRoomJoined : ");
        sb2.append(this.U);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb2));
    }

    public final void Ih(boolean z) throws JSONException {
        C0CBI c0cbiLJLJLJ;
        C0CL3 c0cl3LJJJJIZL;
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        IRoom value;
        boolean z2;
        Client clientLJLLLLLL;
        Client.ChorusSpatialAudioLayout chorusSpatialAudioLayout;
        Config.MixStreamType mixStreamType2;
        C641020OyP config2;
        IRoom value2;
        C641020OyP config3;
        C0CBI c0cbiLJLJLJ2;
        C0CL3 c0cl3LJJJJIZL2;
        C641020OyP config4;
        long roomId = 0;
        boolean z3 = true;
        boolean z4 = false;
        RealTimeChorusViewModel realTimeChorusViewModel = null;
        C641020OyP config5 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRealTimeChorus --------------- client == null : ");
            if (LJLLLLLL() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            Client clientLJLLLLLL2 = LJLLLLLL();
            if (clientLJLLLLLL2 != null) {
                clientLJLLLLLL2.LJZL();
            }
            Client clientLJLLLLLL3 = LJLLLLLL();
            if (clientLJLLLLLL3 != null && (config4 = clientLJLLLLLL3.getConfig()) != null) {
                z4 = config4.LJJIZ;
            }
            this.D = z4;
            if (((Boolean) KtvSettingHelper.LJJJJIZL.getValue()).booleanValue()) {
                C0C8G c0c8gVh = vh();
                if (c0c8gVh != null && (c0cbiLJLJLJ2 = c0c8gVh.LJLJLJ()) != null && (c0cl3LJJJJIZL2 = c0cbiLJLJLJ2.LJJJJIZL()) != null) {
                    c0cl3LJJJJIZL2.LJI(true);
                }
                Client clientLJLLLLLL4 = LJLLLLLL();
                if (clientLJLLLLLL4 != null) {
                    clientLJLLLLLL4.LLIIIILZ(true);
                }
            }
            if (C270760AcZ.LJIIIIZZ()) {
                Client clientLJLLLLLL5 = LJLLLLLL();
                if (clientLJLLLLLL5 != null && (config3 = clientLJLLLLLL5.getConfig()) != null) {
                    mixStreamType2 = config3.LJJIJIIJI;
                } else {
                    mixStreamType2 = null;
                }
                this.C = mixStreamType2;
                Client clientLJLLLLLL6 = LJLLLLLL();
                if (clientLJLLLLLL6 != null) {
                    config2 = clientLJLLLLLL6.getConfig();
                } else {
                    config2 = null;
                }
                if ((config2 instanceof C641020OyP) && config2 != null) {
                    config2.LJJLIL = ((Boolean) C668970Q5s.LJI.getValue(null, C668970Q5s.LIZ[5])).booleanValue();
                }
                Client clientLJLLLLLL7 = LJLLLLLL();
                if (clientLJLLLLLL7 != null) {
                    config5 = clientLJLLLLLL7.getConfig();
                }
                if ((config5 instanceof C641020OyP) && config5 != null) {
                    config5.LJJLJ = MixedStreamPushMode.ON_START_REQUEST;
                }
                Client clientLJLLLLLL8 = LJLLLLLL();
                if (clientLJLLLLLL8 != null) {
                    clientLJLLLLLL8.LLLFZ(Config.MixStreamType.SERVER_MIX);
                }
                InterfaceC1162204Zt<IRoom> room = C313670CBe.LJFF(this).getRoom();
                if (room != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                }
                C0PQL.LJIIIIZZ(Config.MixStreamType.SERVER_MIX.ordinal(), roomId, "startRealTimeChorus");
            }
            if (C270760AcZ.LJIIIIZZ()) {
                C311420C2n.c.getClass();
                if (C648770PQa.LJII() && (clientLJLLLLLL = LJLLLLLL()) != null) {
                    C0PQX c0pqx = C0PQX.LIZ;
                    if (c0pqx.getValue().LIZJ() == 0) {
                        chorusSpatialAudioLayout = Client.ChorusSpatialAudioLayout.HORIZONTAL_LAYOUT;
                    } else {
                        chorusSpatialAudioLayout = Client.ChorusSpatialAudioLayout.RING_LAYOUT;
                    }
                    clientLJLLLLLL.LLJIJIL(chorusSpatialAudioLayout, c0pqx.getValue().LIZIZ());
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopRealTimeChorus ---------------lastMixStreamType ");
        sb2.append(this.C);
        sb2.append(" client == null : ");
        if (LJLLLLLL() != null) {
            z3 = false;
        }
        sb2.append(z3);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb2));
        this.p.dispose();
        this.q.dispose();
        this.B = 0;
        if (C270760AcZ.LJIIIIZZ() && (mixStreamType = this.C) != null) {
            Client clientLJLLLLLL9 = LJLLLLLL();
            if (clientLJLLLLLL9 != null) {
                config = clientLJLLLLLL9.getConfig();
            } else {
                config = null;
            }
            if ((config instanceof C641020OyP) && config != null) {
                config.LJJLIL = false;
            }
            Client clientLJLLLLLL10 = LJLLLLLL();
            if (clientLJLLLLLL10 != null) {
                clientLJLLLLLL10.LLLFZ(mixStreamType);
            }
            InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJFF(this).getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                roomId = value.getRoomId();
            }
            C0PQL.LJIIIIZZ(mixStreamType.ordinal(), roomId, "stopRealTimeChorus");
        }
        if (((Boolean) KtvSettingHelper.LJJJJIZL.getValue()).booleanValue()) {
            C0C8G c0c8gVh2 = vh();
            if (c0c8gVh2 != null && (c0cbiLJLJLJ = c0c8gVh2.LJLJLJ()) != null && (c0cl3LJJJJIZL = c0cbiLJLJLJ.LJJJJIZL()) != null) {
                c0cl3LJJJJIZL.LJI(this.D);
            }
            Client clientLJLLLLLL11 = LJLLLLLL();
            if (clientLJLLLLLL11 != null) {
                clientLJLLLLLL11.LLIIIILZ(this.D);
            }
        }
        RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
        if (realTimeChorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            realTimeChorusViewModel = realTimeChorusViewModel2;
        }
        realTimeChorusViewModel.tl1(3, "stopRealTimeChorus");
        Client clientLJLLLLLL12 = LJLLLLLL();
        if (clientLJLLLLLL12 == null) {
            return;
        }
        clientLJLLLLLL12.LLILLIZIL();
    }

    public final void Jh(C0PVZ c0pvz) {
        MusicPanel musicPanelCl1;
        C0PQ2 c0pq2;
        MusicPanel musicPanelCl12;
        long jG5;
        InterfaceC648870PQk interfaceC648870PQkLLJJIII;
        MusicPanel musicPanelCl13;
        RealTimeChorusViewModel realTimeChorusViewModel = null;
        if (c0pvz instanceof C650160PVj) {
            if (!((Boolean) KtvSettingHelper.LJJJ.getValue()).booleanValue()) {
                RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
                if (realTimeChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    realTimeChorusViewModel = realTimeChorusViewModel2;
                }
                realTimeChorusViewModel.tl1(3, "Idle");
                return;
            }
            return;
        }
        if (c0pvz instanceof C0PWE) {
            C648950PQs c648950PQsWh = wh();
            if (c648950PQsWh == null || (musicPanelCl13 = c648950PQsWh.cl1()) == null) {
                return;
            }
            Eh(musicPanelCl13);
            return;
        }
        if (c0pvz instanceof C0PWA) {
            C648950PQs c648950PQsWh2 = wh();
            if (c648950PQsWh2 != null && (musicPanelCl12 = c648950PQsWh2.cl1()) != null) {
                C0PQ2 c0pq22 = this.e;
                if (c0pq22 != null && !c0pq22.LJ(musicPanelCl12)) {
                    Eh(musicPanelCl12);
                } else {
                    RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
                    if (realTimeChorusViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel3 = null;
                    }
                    if (realTimeChorusViewModel3.kl1()) {
                        InterfaceC648860PQj.LLLIIIL.getClass();
                        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
                        if (interfaceC648860PQjLIZ != null && (interfaceC648870PQkLLJJIII = interfaceC648860PQjLIZ.LLJJIII()) != null) {
                            jG5 = interfaceC648870PQkLLJJIII.G5();
                        } else {
                            jG5 = 0;
                        }
                        if (!this.f6784X) {
                            if (jG5 != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("hasReciveredSei is false so need to seek before resume ");
                                sb.append(jG5);
                                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                                C0PQ2 c0pq23 = this.e;
                                if (c0pq23 != null) {
                                    c0pq23.LJII(jG5);
                                }
                                C0PQ2 c0pq24 = this.e;
                                if (c0pq24 != null) {
                                    c0pq24.LJI("Singing");
                                }
                            }
                        } else {
                            C0PQ2 c0pq25 = this.e;
                            if (c0pq25 != null) {
                                c0pq25.LJI("Singing");
                            }
                        }
                    }
                }
            }
            if (!KtvSettingHelper.LJIIL().LJFF()) {
                return;
            }
            RealTimeChorusViewModel realTimeChorusViewModel4 = this.d;
            if (realTimeChorusViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                realTimeChorusViewModel = realTimeChorusViewModel4;
            }
            Boolean value = realTimeChorusViewModel.f.getValue();
            if (value == null) {
                return;
            }
            Kh("on singing state", value.booleanValue(), false);
            return;
        }
        if (!(c0pvz instanceof C0PWB)) {
            return;
        }
        C648950PQs c648950PQsWh3 = wh();
        if (c648950PQsWh3 != null && (musicPanelCl1 = c648950PQsWh3.cl1()) != null && (c0pq2 = this.e) != null && !c0pq2.LJ(musicPanelCl1)) {
            Eh(musicPanelCl1);
        }
        C0PQ2 c0pq26 = this.e;
        if (c0pq26 != null) {
            c0pq26.LJFF();
        }
        if (!KtvSettingHelper.LJIIL().LJFF()) {
            return;
        }
        Kh("on paused state", true, false);
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        C0PQ2 c0pq2;
        long jLIZIZ;
        C0PVZ curState;
        C0PQ2 c0pq22;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C0PV8) {
            C0PV8 c0pv8 = (C0PV8) abstractC650230PVq;
            long jLJJI = (long) ((c0pv8.LJJI() + c0pv8.LJIIL()) * 1000.0f);
            if (this.s < jLJJI && (c0pq2 = this.e) != null && c0pq2.LIZIZ != null) {
                this.s = jLJJI;
                RealTimeChorusViewModel realTimeChorusViewModel = this.d;
                if (realTimeChorusViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel = null;
                }
                if (realTimeChorusViewModel.kl1() && jLJJI != 0) {
                    C0PQ2 c0pq23 = this.e;
                    if (c0pq23 != null) {
                        jLIZIZ = c0pq23.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    long j = jLIZIZ - jLJJI;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.w;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curProgress ");
                    sb.append(jLIZIZ);
                    sb.append(" seiProgress ");
                    sb.append(jLJJI);
                    sb.append(' ');
                    sb.append(this.f6784X);
                    C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                    if (Math.abs(j) >= this.f6786m && jCurrentTimeMillis >= this.n) {
                        if (!this.o && j > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onSeiResult ");
                            sb2.append(this.o);
                            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb2));
                            return;
                        }
                        this.w = System.currentTimeMillis();
                        C0PQ2 c0pq24 = this.e;
                        if (c0pq24 != null) {
                            c0pq24.LJII(jLJJI);
                        }
                        this.f6784X = true;
                        InterfaceC649360PSh interfaceC649360PSh = this.h;
                        if (interfaceC649360PSh != null) {
                            curState = interfaceC649360PSh.getCurState();
                        } else {
                            curState = null;
                        }
                        if ((curState instanceof C0PWA) && (c0pq22 = this.e) != null) {
                            c0pq22.LJI("onSeiResult");
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("isCDNViceSinger onSingProgressChange seek seekDiff: ");
                        sb3.append(jCurrentTimeMillis);
                        sb3.append("  progressDiff: ");
                        sb3.append(j);
                        sb3.append("  sendUser ");
                        sb3.append(c0pv8.LJJII());
                        sb3.append(" seiProgress ");
                        sb3.append(jLJJI);
                        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb3));
                        return;
                    }
                    return;
                }
                RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
                if (realTimeChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel2 = null;
                }
                if (!realTimeChorusViewModel2.kl1()) {
                    C0AZG.LIZ("RealTimeChorusBusinessWidget", "onSeiResult set  hasReciveredSei false");
                    this.f6784X = false;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    public final void Mh(int i) throws JSONException {
        boolean z;
        long chorusID;
        String str;
        Client clientLJLLLLLL;
        Client clientLJLLLLLL2;
        Client clientLJLLLLLL3;
        List<MusicPanel> listFl1;
        MusicPanel musicPanel;
        RealTimeChorusInfo realTimeChorusInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoleForRtc ");
        sb.append(i);
        sb.append(" chorusUserType ");
        sb.append(L0());
        sb.append(" leadSingerID : ");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        sb.append(uh(realTimeChorusViewModel.dl1()));
        sb.append(" getRtcClient == null : ");
        if (LJLLLLLL() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" token= ");
        RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
        if (realTimeChorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel2 = null;
        }
        sb.append(realTimeChorusViewModel2.g.getValue());
        sb.append(" config : ");
        sb.append(KtvSettingHelper.LJJ());
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
        if (realTimeChorusViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel3 = null;
        }
        objectRef.element = uh(realTimeChorusViewModel3.dl1());
        Ref.LongRef longRef = new Ref.LongRef();
        C648950PQs c648950PQsWh = wh();
        if (c648950PQsWh != null && (listFl1 = c648950PQsWh.fl1()) != null && (musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1)) != null && (realTimeChorusInfo = musicPanel.getRealTimeChorusInfo()) != null) {
            chorusID = realTimeChorusInfo.getChorusID();
        } else {
            chorusID = 0;
        }
        longRef.element = chorusID;
        if (i == 3) {
            RealTimeChorusViewModel realTimeChorusViewModel4 = this.d;
            if (realTimeChorusViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel4 = null;
            }
            if (realTimeChorusViewModel4.a && (clientLJLLLLLL3 = LJLLLLLL()) != null) {
                clientLJLLLLLL3.LLIIL(false);
            }
        }
        if (((Boolean) KtvSettingHelper.LJJIIZI.getValue()).booleanValue()) {
            Nh();
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            Client clientLJLLLLLL4 = LJLLLLLL();
            if (clientLJLLLLLL4 != null) {
                clientLJLLLLLL4.LLLF(Boolean.valueOf(C270760AcZ.LJIIIIZZ()), (String) objectRef.element);
            }
            if (C270760AcZ.LJIIIIZZ()) {
                Client clientLJLLLLLL5 = LJLLLLLL();
                if (clientLJLLLLLL5 != null) {
                    Config.ChorusCharacter chorusCharacter = Config.ChorusCharacter.NO_USE;
                    RealTimeChorusViewModel realTimeChorusViewModel5 = this.d;
                    if (realTimeChorusViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        realTimeChorusViewModel5 = null;
                    }
                    clientLJLLLLLL5.LLLIILIL(chorusCharacter, uh(realTimeChorusViewModel5.dl1()));
                }
                String strValueOf = String.valueOf(longRef.element);
                RealTimeChorusViewModel realTimeChorusViewModel6 = this.d;
                if (realTimeChorusViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel6 = null;
                }
                C0PQK.LJJIIZ(i, strValueOf, realTimeChorusViewModel6.dl1(), (String) objectRef.element, isEngineOn());
                String strValueOf2 = String.valueOf(longRef.element);
                RealTimeChorusViewModel realTimeChorusViewModel7 = this.d;
                if (realTimeChorusViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel7 = null;
                }
                int iBl1 = realTimeChorusViewModel7.bl1();
                RealTimeChorusViewModel realTimeChorusViewModel8 = this.d;
                if (realTimeChorusViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel8 = null;
                }
                String strDl1 = realTimeChorusViewModel8.dl1();
                RealTimeChorusViewModel realTimeChorusViewModel9 = this.d;
                if (realTimeChorusViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel9 = null;
                }
                C0PQL.LJI(iBl1, strValueOf2, strDl1, realTimeChorusViewModel9.dl1(), isEngineOn());
            }
        }
        RealTimeChorusViewModel realTimeChorusViewModel10 = this.d;
        if (realTimeChorusViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel10 = null;
        }
        if (realTimeChorusViewModel10.h == 1) {
            RealTimeChorusViewModel realTimeChorusViewModel11 = this.d;
            if (realTimeChorusViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel11 = null;
            }
            if (i != realTimeChorusViewModel11.h) {
                this.p.dispose();
                this.q.dispose();
                this.B = 0;
            }
        }
        String chorusId = String.valueOf(longRef.element);
        RealTimeChorusViewModel realTimeChorusViewModel12 = this.d;
        if (realTimeChorusViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel12 = null;
        }
        String leaderSingerId = realTimeChorusViewModel12.dl1();
        Object leaderSingerInteractId = objectRef.element;
        boolean zIsEngineOn = isEngineOn();
        RealTimeChorusViewModel realTimeChorusViewModel13 = this.d;
        if (realTimeChorusViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel13 = null;
        }
        String value = realTimeChorusViewModel13.g.getValue();
        String rtcEncodeConfig = KtvSettingHelper.LJJ();
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(leaderSingerId, "leaderSingerId");
        Intrinsics.checkNotNullParameter(leaderSingerInteractId, "leaderSingerInteractId");
        Intrinsics.checkNotNullParameter(rtcEncodeConfig, "rtcEncodeConfig");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusId", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("lead_singer_uid", leaderSingerId);
        jSONObject.put("lead_singer_interactId", leaderSingerInteractId);
        if (zIsEngineOn) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_engine_on", str);
        jSONObject.put("sub_rtc_token", value);
        jSONObject.put("rtc_encode_config", rtcEncodeConfig);
        C0PQK.LJJIII(LinkMonitorData.UpdateChorusRoleToRtc, jSONObject);
        Client clientLJLLLLLL6 = LJLLLLLL();
        if (clientLJLLLLLL6 != null) {
            RealTimeChorusViewModel realTimeChorusViewModel14 = this.d;
            if (realTimeChorusViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                realTimeChorusViewModel14 = null;
            }
            clientLJLLLLLL6.LLIFFJFJJ(realTimeChorusViewModel14.g.getValue(), KtvSettingHelper.LJJ());
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Client clientLJLLLLLL7 = LJLLLLLL();
                        if (clientLJLLLLLL7 != null) {
                            clientLJLLLLLL7.LLF(100);
                        }
                        Client clientLJLLLLLL8 = LJLLLLLL();
                        if (clientLJLLLLLL8 != null) {
                            clientLJLLLLLL8.LLJLL(Client.ChorusRole.CHORUS_AUDIENCE, Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
                        }
                        Lg();
                        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                        if (interfaceC650530PWuLIZLLL != null) {
                            interfaceC650530PWuLIZLLL.LJJJJZI("offline guest", AFLambdaS358S0000000_6.get$arr$(33), false);
                        }
                    }
                } else {
                    Client clientLJLLLLLL9 = LJLLLLLL();
                    if (clientLJLLLLLL9 != null) {
                        clientLJLLLLLL9.LLF(100);
                    }
                    Client clientLJLLLLLL10 = LJLLLLLL();
                    if (clientLJLLLLLL10 != null) {
                        clientLJLLLLLL10.LLJLL(Client.ChorusRole.CHORUS_AUDIENCE, Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
                    }
                    Lg();
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL2 != null) {
                        interfaceC650530PWuLIZLLL2.LJJJJZI("onlooker", AFLambdaS358S0000000_6.get$arr$(33), false);
                    }
                }
            } else {
                InterfaceC650530PWu interfaceC650530PWuLIZLLL3 = KSongTuningPanelHelperKt.LIZLLL();
                if (interfaceC650530PWuLIZLLL3 != null) {
                    float fLJJL = interfaceC650530PWuLIZLLL3.LJJL();
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL4 = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL4 != null) {
                        interfaceC650530PWuLIZLLL4.LJJIJIIJI(fLJJL);
                    }
                }
                this.r = System.currentTimeMillis();
                int iL0 = L0();
                if (iL0 != 1) {
                    if (iL0 == 2 && (clientLJLLLLLL2 = LJLLLLLL()) != null) {
                        clientLJLLLLLL2.LLJLL(Client.ChorusRole.SILENT_VICE_SINGER, Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
                    }
                } else {
                    Client clientLJLLLLLL11 = LJLLLLLL();
                    if (clientLJLLLLLL11 != null) {
                        clientLJLLLLLL11.LLJLL(Client.ChorusRole.VICE_SINGER, Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
                    }
                }
                Observable<Long> observableTimer = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(longRef, (Ref.LongRef) this, (RealTimeChorusBusinessWidget) objectRef, (Ref.ObjectRef<String>) 16), 298));
                RxUtilKt.LIZIZ(disposableSubscribe, this.i);
                this.F = disposableSubscribe;
                InterfaceC650530PWu interfaceC650530PWuLIZLLL5 = KSongTuningPanelHelperKt.LIZLLL();
                if (interfaceC650530PWuLIZLLL5 != null && this.N.getCellularEnable() && interfaceC650530PWuLIZLLL5.LJJIJL()) {
                    interfaceC650530PWuLIZLLL5.LJJJJZI("vice singer", AFLambdaS358S0000000_6.get$arr$(33), true);
                }
            }
        } else {
            Jg();
            Kg();
            InterfaceC650530PWu interfaceC650530PWuLIZLLL6 = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL6 != null) {
                float fLJJL2 = interfaceC650530PWuLIZLLL6.LJJL();
                InterfaceC650530PWu interfaceC650530PWuLIZLLL7 = KSongTuningPanelHelperKt.LIZLLL();
                if (interfaceC650530PWuLIZLLL7 != null) {
                    interfaceC650530PWuLIZLLL7.LJJIJIIJI(fLJJL2);
                }
            }
            Client clientLJLLLLLL12 = LJLLLLLL();
            if (clientLJLLLLLL12 != null) {
                clientLJLLLLLL12.LLJLL(Client.ChorusRole.LEADER_SINGER, Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
            }
            Lg();
            InterfaceC650530PWu interfaceC650530PWuLIZLLL8 = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL8 != null && this.N.getCellularEnable() && interfaceC650530PWuLIZLLL8.LJJIJL()) {
                interfaceC650530PWuLIZLLL8.LJJJJZI("lead singer", AFLambdaS358S0000000_6.get$arr$(33), true);
            }
        }
        CharSequence charSequence2 = (CharSequence) objectRef.element;
        if ((charSequence2 == null || charSequence2.length() == 0) && (clientLJLLLLLL = LJLLLLLL()) != null) {
            clientLJLLLLLL.LLLF(Boolean.valueOf(C270760AcZ.LJIIIIZZ()), "");
        }
    }

    @Override // X.InterfaceC648780PQb
    public final void A4(C0PSH owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.q.observe(owner, observer);
    }

    @Override // X.InterfaceC648780PQb
    public final void Cb(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.l.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC648780PQb
    public final void K0(double d, Function1 function1) {
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.ol1(d, 1, 0L, function1);
    }

    @Override // X.InterfaceC648780PQb
    public final void l2(C0PSH lifecycleOwner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.k.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC648780PQb
    public final void pg(LifecycleOwner lifecycleOwner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        realTimeChorusViewModel.getClass();
        realTimeChorusViewModel.p.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC648780PQb
    public final void L4(String taskId, boolean z) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (Intrinsics.areEqual(this.Q, taskId) && this.S == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateChorusCDNStatus lastPushTaskId ");
            sb.append(this.Q);
            sb.append(" taskId ");
            sb.append(taskId);
            sb.append("  isNeedPushChorusCDN ");
            sb.append(this.S);
            sb.append(" status ");
            sb.append(z);
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            return;
        }
        this.S = z;
        this.Q = taskId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bh(MusicPanel musicPanel, String str) {
        String str2;
        String strLIZIZ;
        HashMap mapHashMapOf;
        int iAreEqual;
        String str3;
        InterfaceC650530PWu interfaceC650530PWuLIZLLL;
        boolean z;
        long jLJIILIIL;
        String strLJIJJ;
        boolean zLJJIIJZLJL;
        String enterFrom;
        boolean zContains;
        String strLIZIZ2;
        String strLIZ;
        Boolean boolValueOf;
        Integer numValueOf;
        boolean z2;
        Boolean value;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value2;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1162704Zy<Float> interfaceC1162704ZyFl1;
        Float value3;
        String strLJIJJLI;
        boolean z3;
        List<String> tags;
        String strLJIIJ;
        C0PQY c0pqy;
        C0PQY c0pqy2;
        String str4;
        Long lValueOf;
        Long value4;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        Map<String, String> map;
        Map<String, String> map2;
        if (musicPanel == null) {
            return;
        }
        String fromRequestType = musicPanel.getFromRequestType();
        String str5 = "";
        if (fromRequestType == null) {
            fromRequestType = "";
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && filter != null && (map2 = filter.getMap()) != null) {
            str2 = map2.get("enter_from_merge");
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "single_song")) {
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter2 instanceof IMiddlewarePageFilter) && filter2 != null && (map = filter2.getMap()) != null) {
                str4 = map.get("enter_method");
            } else {
                str4 = null;
            }
            if (Intrinsics.areEqual(str4, "song")) {
                KtvMusic music = musicPanel.getMusic();
                if (music != null) {
                    lValueOf = Long.valueOf(music.LJIILIIL());
                } else {
                    lValueOf = null;
                }
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                if (c650040PUxLIZ != null && (interfaceC1162204ZtEl1 = c650040PUxLIZ.el1()) != null) {
                    value4 = interfaceC1162204ZtEl1.getValue();
                } else {
                    value4 = null;
                }
                if (Intrinsics.areEqual(lValueOf, value4)) {
                    fromRequestType = "from_detail_pop_music";
                }
            }
        }
        KtvMusic music2 = musicPanel.getMusic();
        if (music2 == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C309490Bxw.LIZIZ(music2);
        }
        if (strLIZIZ.length() == 0) {
            mapHashMapOf = null;
        } else {
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("song_type", strLIZIZ));
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        if ((interfaceC650530PWuLIZLLL2 instanceof C0PQY) && (c0pqy2 = (C0PQY) interfaceC650530PWuLIZLLL2) != null) {
            iAreEqual = Intrinsics.areEqual(c0pqy2.LJJJJLI(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL3 = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL3 != null && interfaceC650530PWuLIZLLL3.LIZLLL()) {
            str3 = "hardware_echo";
        } else {
            InterfaceC650530PWu interfaceC650530PWuLIZLLL4 = KSongTuningPanelHelperKt.LIZLLL();
            if (interfaceC650530PWuLIZLLL4 == null || !interfaceC650530PWuLIZLLL4.LJJJLL()) {
                str3 = "";
            } else {
                str3 = "software_echo";
            }
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL5 = KSongTuningPanelHelperKt.LIZLLL();
        if ((interfaceC650530PWuLIZLLL5 != null && interfaceC650530PWuLIZLLL5.LJJJLL()) || ((interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL()) != null && interfaceC650530PWuLIZLLL.LIZLLL())) {
            z = true;
        } else {
            z = false;
        }
        KtvContext.L1.getClass();
        InterfaceC649050PRc value5 = C0PWP.LJI().tl1().getValue();
        KtvMusic music3 = musicPanel.getMusic();
        if (music3 != null) {
            jLJIILIIL = music3.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        long jCurrentTimeMillis = (C648850PQi.LIZIZ + (System.currentTimeMillis() - C648850PQi.LIZ)) / 1000;
        String strLJI = C270760AcZ.LJI();
        KtvMusic music4 = musicPanel.getMusic();
        if (music4 == null || (strLJIJJ = music4.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT);
        InterfaceC650530PWu interfaceC650530PWuLIZLLL6 = KSongTuningPanelHelperKt.LIZLLL();
        if ((interfaceC650530PWuLIZLLL6 instanceof C0PQY) && (c0pqy = (C0PQY) interfaceC650530PWuLIZLLL6) != null) {
            zLJJIIJZLJL = c0pqy.LJJIIJZLJL();
        } else {
            zLJJIIJZLJL = false;
        }
        String artistIdsString = musicPanel.getArtistIdsString();
        if (artistIdsString == null) {
            artistIdsString = "";
        }
        KtvMusic music5 = musicPanel.getMusic();
        if (music5 != null && (strLJIIJ = music5.LJIIJ()) != null) {
            str5 = strLJIIJ;
        }
        if (value5 != null) {
            enterFrom = value5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        KtvMusic music6 = musicPanel.getMusic();
        if (music6 != null && (tags = music6.getTags()) != null) {
            zContains = tags.contains("原唱");
        } else {
            zContains = false;
        }
        if (value5 != null) {
            strLIZIZ2 = value5.LIZIZ();
            strLIZ = value5.LIZ();
        } else {
            strLIZIZ2 = null;
            strLIZ = null;
        }
        KtvMusic music7 = musicPanel.getMusic();
        if (music7 != null && (strLJIJJLI = music7.LJIJJLI()) != null) {
            if (strLJIJJLI.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
        if (c650040PUxLIZ2 != null && (interfaceC1162704ZyFl1 = c650040PUxLIZ2.fl1()) != null && (value3 = interfaceC1162704ZyFl1.getValue()) != null) {
            numValueOf = Integer.valueOf((int) value3.floatValue());
        } else {
            numValueOf = null;
        }
        if (musicPanel.isKtvModeDuringSinging()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value2.n) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        KtvLoggerHelper.LJJJJZI(fromRequestType, jLJIILIIL, jCurrentTimeMillis, strLJI, strLJIJJ, zAreEqual, str, zLJJIIJZLJL, artistIdsString, str5, mapHashMapOf, iAreEqual, str3, z, enterFrom, zContains, strLIZIZ2, strLIZ, boolValueOf, numValueOf, z2, value, musicPanel.isFromPlayAll(), musicPanel, null, null);
    }

    public static void Ch(RealTimeChorusBusinessWidget realTimeChorusBusinessWidget, boolean z, int i) {
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        ArrayList<String> arrayList = new ArrayList<>();
        realTimeChorusBusinessWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioSelect ");
        sb.append(z);
        sb.append(" selectCount ");
        sb.append(i);
        sb.append(" highPriorityRemoteUsers ");
        sb.append(arrayList);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
        C0C8G c0c8gVh = realTimeChorusBusinessWidget.vh();
        if (c0c8gVh != null && (interfaceC313400CAdMw = c0c8gVh.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
            iLinkMediaManagerLIZ.LLIILII(z, i, arrayList, "RTCHorus");
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0PQM] */
    @Override // X.InterfaceC648780PQb
    public final void s4(final MusicPanel music, final Function1<Object, Unit> successCallback, final Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final ?? r3 = new InterfaceC270610AcK() { // from class: X.0PQM
            @Override // X.InterfaceC270610AcK
            public final void onSuccess() {
                RealTimeChorusViewModel realTimeChorusViewModel = this.LIZ.d;
                if (realTimeChorusViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    realTimeChorusViewModel = null;
                }
                realTimeChorusViewModel.nl1(music, successCallback, failCallback, "btnClicked");
            }

            @Override // X.InterfaceC270610AcK
            public final void onFailed(Exception exc) {
                if (exc != null) {
                    failCallback.invoke(exc);
                }
            }
        };
        OperateType operateType = OperateType.APPLY;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, 2));
        arrayList.add(new C1GK9(context, operateType, 2));
        arrayList.add(new C1I66(context, operateType, 2));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1GK3(context, operateType, 2));
        arrayList.add(new C1I65(context, operateType, 2));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Acu
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                r3.onFailed(exception);
                InteractLinkFullLinkMonitor.LJ(OperateType.APPLY.ordinal(), 2, exception);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                C0CB7.LJJJJI(exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                r3.onSuccess();
                InteractLinkFullLinkMonitor.LJFF(OperateType.APPLY.ordinal(), 2);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                C0CB7.LJJJJIZL();
            }
        });
    }

    @Override // X.InterfaceC648780PQb
    public final void d4(long j, String toUsers, Function0 function0) {
        long id;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(toUsers, "toUsers");
        RealTimeChorusViewModel realTimeChorusViewModel = this.d;
        if (realTimeChorusViewModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRealtimeChorusGuestStatus toUsers: ");
            sb.append(toUsers);
            sb.append(", status: ");
            sb.append(j);
            ALogger.i("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            Observable<AbstractC19783912Ly> observableUpdateRealtimeChorusGuestStatus = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).updateRealtimeChorusGuestStatus(id, toUsers, j);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableUpdateRealtimeChorusGuestStatus.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(function0, (Function0<Unit>) 704), 301), new AConsumerS102S0100000_15((Function1) AFLambdaS354S0000000_2.get$arr$(80), 301)), realTimeChorusViewModel.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, com.bytedance.android.livelinksdk.Client] */
    public final void Kh(String source, boolean z, final boolean z2) {
        MusicPanel musicPanel;
        Object objValueOf;
        String strLJIJJ;
        KtvMusic music;
        String strLJIJJ2;
        KtvMusic music2;
        KtvMusic music3;
        KtvMusic music4;
        List<MusicPanel> listFl1;
        ValueAnimator valueAnimator;
        C0PVZ curState;
        if (LJLLLLLL() == null) {
            C0AZG.LIZ("RealTimeChorusBusinessWidget", "updatePublishStatus rtc client == null");
        }
        if (this.K) {
            C0AZG.LIZ("RealTimeChorusBusinessWidget", "updatePublishStatus localNetworkInterceptPush");
            return;
        }
        if (this.L) {
            C0AZG.LIZ("RealTimeChorusBusinessWidget", "updatePublishStatus localAudioSquealInterceptPush");
            return;
        }
        RealTimeChorusViewModel realTimeChorusViewModel = null;
        if (KtvSettingHelper.LJIIL().LJFF()) {
            InterfaceC649360PSh interfaceC649360PSh = this.h;
            if (interfaceC649360PSh != null) {
                curState = interfaceC649360PSh.getCurState();
            } else {
                curState = null;
            }
            if ((curState instanceof C0PWB) && !z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updatePublishStatus isNeedPush ");
                sb.append(z);
                sb.append(" but in Paused");
                C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePublishStatus ");
        sb2.append(z);
        sb2.append(' ');
        sb2.append(source);
        C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb2));
        if (z) {
            ValueAnimator valueAnimator2 = this.f6783O;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                ValueAnimator valueAnimator3 = this.P;
                if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator = this.P) != null) {
                    valueAnimator.cancel();
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = LJLLLLLL();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, xh());
                this.f6783O = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration((long) (((RTChorusPublishDictConfig) KtvSettingHelper.LJJJJZ.getValue()).getDuration() * 1000));
                }
                ValueAnimator valueAnimator4 = this.f6783O;
                if (valueAnimator4 != null) {
                    valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0PQV
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                            if (interfaceC650530PWuLIZLLL != null) {
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                interfaceC650530PWuLIZLLL.LJJIJIIJIL(((Float) animatedValue).floatValue(), false, false);
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator5 = this.f6783O;
                if (valueAnimator5 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator5, new AnimatorListenerAdapter() { // from class: X.0PQS
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                            if (interfaceC650530PWuLIZLLL != null) {
                                interfaceC650530PWuLIZLLL.LJJIJIIJIL(this.xh(), false, true);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Client client;
                            Client client2;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            Client client3 = objectRef.element;
                            if (client3 != null) {
                                client3.LJLJLJ(false, "chorus_star_push");
                            }
                            if (KtvSettingHelper.LJIIL().getRoomExNeedMute() && this.LJJJJI() == 1 && (client2 = objectRef.element) != null) {
                                AudioContentTypeConfig audioContentTypeConfig = new AudioContentTypeConfig();
                                audioContentTypeConfig.hasMic = true;
                                audioContentTypeConfig.hasMediaPlayer = false;
                                audioContentTypeConfig.hasScreenAudio = false;
                                client2.LLILZLL(audioContentTypeConfig);
                            }
                            if (!KtvSettingHelper.LJIIL().LJIIJ() && z2 && (client = objectRef.element) != null) {
                                client.LLIIL(true);
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator6 = this.f6783O;
                if (valueAnimator6 != null) {
                    valueAnimator6.start();
                }
            }
        } else {
            th(z2);
        }
        C648950PQs c648950PQsWh = wh();
        if (c648950PQsWh != null && (listFl1 = c648950PQsWh.fl1()) != null) {
            musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1);
        } else {
            musicPanel = null;
        }
        RealTimeChorusViewModel realTimeChorusViewModel2 = this.d;
        if (realTimeChorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel2 = null;
        }
        int iBl1 = realTimeChorusViewModel2.bl1();
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        Object objValueOf2 = "0";
        if (musicPanel == null || (music4 = musicPanel.getMusic()) == null) {
            objValueOf = "0";
        } else {
            objValueOf = Long.valueOf(music4.LJIILIIL());
        }
        jSONObject.put("music_id", objValueOf);
        String str = "";
        if (musicPanel == null || (music3 = musicPanel.getMusic()) == null || (strLJIJJ = music3.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        jSONObject.put("need_push_rtc", String.valueOf(z));
        jSONObject.put("cur_chorus_role", String.valueOf(iBl1));
        jSONObject.put("source", source);
        C0PQK.LJJIII(LinkMonitorData.UpdateRtcStreamPushStatus, jSONObject);
        RealTimeChorusViewModel realTimeChorusViewModel3 = this.d;
        if (realTimeChorusViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            realTimeChorusViewModel = realTimeChorusViewModel3;
        }
        int iBl12 = realTimeChorusViewModel.bl1();
        JSONObject jSONObject2 = new JSONObject();
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            objValueOf2 = Long.valueOf(music2.LJIILIIL());
        }
        jSONObject2.put("music_id", objValueOf2);
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (strLJIJJ2 = music.LJIJJ()) != null) {
            str = strLJIJJ2;
        }
        jSONObject2.put("music_name", str);
        jSONObject2.put("need_push_rtc", String.valueOf(z));
        jSONObject2.put("cur_chorus_role", String.valueOf(iBl12));
        jSONObject2.put("source", source);
        C0PQL.LJFF(jSONObject2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "RtcPushUpdate", 0, null, jSONObject2, 88);
    }
}
