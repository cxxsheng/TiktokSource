package com.bytedance.android.live.room.discovery;

import X.C04YG;
import X.C06GP;
import X.C06PH;
import X.C06V5;
import X.C0B8Z;
import X.C1450340njh;
import X.C1451090nku;
import X.C1451200nl5;
import X.C1451650nlo;
import X.C1452080nmV;
import X.C1454490nqO;
import X.C1454500nqP;
import X.C1455840nsZ;
import X.C1456070nsw;
import X.C1456150nt4;
import X.C1456240ntD;
import X.C1528505rs;
import X.C1621630sBy;
import X.C1797806uD;
import X.C2359291HGy;
import X.C442650HHg;
import X.C776200UQd;
import X.ComponentCallbacks2C1451680nlr;
import X.HandlerC1456060nsv;
import X.HandlerC1456080nsx;
import X.HandlerC1456090nsy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1451670nlq;
import X.InterfaceC1631406Kf;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import Y.AActionS591S0100000_30;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.usb.UsbDevice;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget;
import com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog;
import com.bytedance.android.live.room.discovery.presenter.SoundCardModeManager;
import com.bytedance.android.live.room.discovery.sensor.DataCollector;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.AnchorSilenceEvent;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorAccessibilityOnEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorAudioFocusGetEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorOpenPerfMonitorDialogEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.model.AnchorApmMonitorConfig;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_STABLE_MODE_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatWindowPerfData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class AnchorPerfMonitorWidget extends LiveRecyclableWidget implements InterfaceC1631406Kf, Observer<KVData> {
    public final AtomicInteger A;
    public final AtomicInteger B;
    public final AtomicInteger C;
    public final AtomicInteger D;
    public final AtomicInteger E;
    public final AtomicInteger F;
    public final AtomicInteger G;
    public final AtomicInteger H;
    public final C1451650nlo H0;
    public final Map<Integer, Bitmap> I;

    /* renamed from: J, reason: collision with root package name */
    public long f6148J;
    public long K;
    public boolean L;
    public final boolean L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6149O;
    public Disposable P;
    public C1451090nku P0;
    public final C1454500nqP Q;
    public final C1454500nqP R;
    public final C1454500nqP S;
    public final Lazy T;
    public CompletableJob U;
    public HandlerC1456060nsv V;
    public boolean V0;
    public final HandlerC1456080nsx W;

    /* renamed from: X, reason: collision with root package name */
    public final HandlerC1456090nsy f6150X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f6151Y;
    public final C1456070nsw Z;
    public Room a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public View e;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public Disposable n;
    public Disposable o;
    public IAnchorPerMonitorDialog r;

    /* renamed from: t, reason: collision with root package name */
    public final AnchorApmMonitorConfig f6153t;
    public final C1450340njh u;
    public final int v;
    public final boolean w;
    public final AtomicInteger x;
    public final AtomicInteger y;
    public final AtomicInteger z;
    public int f = 1;
    public int g = 1;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6152m = new CompositeDisposable();
    public final List<String> p = new ArrayList();
    public final List<CharSequence> q = new ArrayList();
    public final SimpleDateFormat s = new SimpleDateFormat("MM.dd HH:mm:ss", Locale.CHINA);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a233";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 256;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C442650HHg.LIZ().unregisterComponentCallbacks(ComponentCallbacks2C1451680nlr.a);
        ComponentCallbacks2C1451680nlr.b = null;
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{HideShortTouchAreaEvent.class, AnchorSilenceEvent.class});
    }

    public final InterfaceC639450Ovs getLiveStream() {
        LiveMode value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
            value = interfaceC1702306eoYl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.SCREEN_RECORD) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL2.n9.LIZ(roomContextLIZLLL2, RoomContext.S9[37])) == null) {
                return null;
            }
            return (InterfaceC639450Ovs) interfaceC1162304Zu.getValue();
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 == null || (liveStream = roomContextLIZLLL3.getLiveStream()) == null) {
            return null;
        }
        return liveStream.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nqQ] */
    public final void uh() {
        InterfaceC639450Ovs liveStream;
        if (!this.w) {
            return;
        }
        InterfaceC639450Ovs liveStream2 = getLiveStream();
        if (liveStream2 != null) {
            liveStream2.n0(this.f6153t.getMicSeqMs());
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Onr
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (liveStream = getLiveStream()) != null && liveStream.audioMute()) {
            C1454500nqP c1454500nqP = this.Q;
            c1454500nqP.LIZ = 1;
            c1454500nqP.LIZIZ = 5;
            HandlerC1456060nsv handlerC1456060nsv = this.V;
            if (handlerC1456060nsv != null) {
                handlerC1456060nsv.sendEmptyMessage(2);
            }
        }
        InterfaceC639450Ovs liveStream3 = getLiveStream();
        if (liveStream3 != 0) {
            liveStream3.o(new ILiveStream.ILiveStreamAudioDeviceInfoListener() { // from class: X.0nqQ
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamAudioDeviceInfoListener
                public final void onInfo(int i, boolean z, int i2, int i3) {
                    int i4 = 1;
                    int i5 = 0;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                if (i3 > this.LIZ.f6153t.getMicErrorTime() * 1000) {
                                    i5 = 7;
                                }
                                this.LIZ.Q.LIZJ = "0";
                            }
                        } else {
                            if (z) {
                                i5 = 5;
                            }
                            this.LIZ.Q.LIZJ = "0";
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("audio_db:");
                        sb.append(i2);
                        sb.append(", config.micLevel4:");
                        sb.append(this.LIZ.f6153t.getMicLevel4());
                        ALogger.i("AudioTag", StringBuilderCache.release(sb));
                        if (i2 > this.LIZ.f6153t.getMicLevel4()) {
                            i4 = 6;
                        } else if (i2 > this.LIZ.f6153t.getMicLevel3()) {
                            i4 = 4;
                        } else if (i2 > this.LIZ.f6153t.getMicLevel2()) {
                            i4 = 3;
                        } else if (i2 > this.LIZ.f6153t.getMicLevel1()) {
                            i4 = 2;
                        } else if (i2 <= 0) {
                            i4 = 0;
                        }
                        this.LIZ.Q.LIZJ = String.valueOf(i2);
                        i5 = i4;
                    }
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget = this.LIZ;
                    C1454500nqP c1454500nqP2 = anchorPerfMonitorWidget.Q;
                    if (c1454500nqP2.LIZ == i && c1454500nqP2.LIZIZ == i5) {
                        return;
                    }
                    c1454500nqP2.LIZ = i;
                    c1454500nqP2.LIZIZ = i5;
                    HandlerC1456060nsv handlerC1456060nsv2 = anchorPerfMonitorWidget.V;
                    if (handlerC1456060nsv2 != null) {
                        handlerC1456060nsv2.sendEmptyMessage(2);
                    }
                }
            });
        }
    }

    public final void Kg() {
        boolean z;
        Boolean boolValueOf;
        List<String> list;
        List arrayList;
        if (this.Q.LIZIZ == 5) {
            z = true;
        } else {
            z = false;
        }
        if (C1456240ntD.LIZIZ(this.context)) {
            boolValueOf = Boolean.FALSE;
        } else {
            boolValueOf = Boolean.valueOf(C1456240ntD.LIZ.isMusicActive());
        }
        Intrinsics.checkNotNullExpressionValue(boolValueOf, "isMusicActive(...)");
        boolean zBooleanValue = boolValueOf.booleanValue();
        String str = this.Q.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can record = ");
        sb.append(DataCollector.LJFF);
        sb.append(", audioDb = ");
        sb.append(str);
        sb.append(", volumeList = ");
        C1456150nt4 c1456150nt4 = DataCollector.LJ;
        if (c1456150nt4 != null) {
            list = c1456150nt4.LIZJ;
        } else {
            list = null;
        }
        sb.append(list);
        ALogger.i("DataCollector", StringBuilderCache.release(sb));
        if (DataCollector.LJFF) {
            C1456150nt4 c1456150nt42 = DataCollector.LJ;
            if (c1456150nt42 == null || (arrayList = c1456150nt42.LIZJ) == null) {
                arrayList = new ArrayList();
            }
            if (str != null) {
                arrayList.add(str);
            }
            DataCollector.LJ = new C1456150nt4(Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(z), Boolean.valueOf(zBooleanValue), arrayList);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    public final void Lg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAccessibilityOn:");
        sb.append(this.N);
        sb.append(", isAudioFocusEverLose:");
        sb.append(this.L);
        sb.append(", isCurLevelMicOccupied:");
        sb.append(this.M);
        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.L && !this.N) {
                ALogger.d("AnchorVolumnOptiTAG", "refreshOptiMicStatus-occupied");
                IAnchorPerMonitorDialog iAnchorPerMonitorDialog = this.r;
                if (iAnchorPerMonitorDialog != null) {
                    iAnchorPerMonitorDialog.switchMicStatus(9, this.V0);
                }
                this.M = true;
            } else if (this.M) {
                if (this.N) {
                    ALogger.d("AnchorVolumnOptiTAG", "refreshOptiMicStatus-occupied-to-normal");
                    this.M = false;
                    IAnchorPerMonitorDialog iAnchorPerMonitorDialog2 = this.r;
                    if (iAnchorPerMonitorDialog2 != null) {
                        iAnchorPerMonitorDialog2.switchMicStatus(this.h, this.V0);
                    }
                } else {
                    ALogger.d("AnchorVolumnOptiTAG", "refreshOptiMicStatus-occupied-on");
                }
            } else {
                ALogger.d("AnchorVolumnOptiTAG", "refreshOptiMicStatus-normal");
                IAnchorPerMonitorDialog iAnchorPerMonitorDialog3 = this.r;
                if (iAnchorPerMonitorDialog3 != null) {
                    iAnchorPerMonitorDialog3.switchMicStatus(this.h, this.V0);
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.0nsw] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0nlo] */
    public AnchorPerfMonitorWidget() {
        boolean z;
        AnchorApmMonitorConfig value = C1454490nqO.LIZ.getValue();
        this.f6153t = value;
        this.u = LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE.INSTANCE.getValue();
        this.v = value.getRecordCount();
        if (value.getMicSeqMs() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.x = new AtomicInteger(0);
        this.y = new AtomicInteger(0);
        this.z = new AtomicInteger(0);
        this.A = new AtomicInteger(0);
        this.B = new AtomicInteger(0);
        this.C = new AtomicInteger(0);
        this.D = new AtomicInteger(0);
        this.E = new AtomicInteger(0);
        this.F = new AtomicInteger(0);
        this.G = new AtomicInteger(0);
        this.H = new AtomicInteger(0);
        this.I = new LinkedHashMap();
        this.f6148J = -1L;
        this.K = -1L;
        this.Q = new C1454500nqP(1, 0);
        this.R = new C1454500nqP(2, 1);
        this.S = new C1454500nqP(3, 2);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 50));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0nsx
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                AnchorPerfMonitorWidget anchorPerfMonitorWidget;
                IAnchorPerMonitorDialog iAnchorPerMonitorDialog;
                IAnchorPerMonitorDialog iAnchorPerMonitorDialog2;
                InterfaceC1162304Zu interfaceC1162304Zu;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    IAnchorPerMonitorDialog iAnchorPerMonitorDialog3 = this.r.r;
                    if (iAnchorPerMonitorDialog3 != null) {
                        iAnchorPerMonitorDialog3.updateRecord();
                    }
                } else if (i == 2) {
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget2 = this.r;
                    IAnchorPerMonitorDialog iAnchorPerMonitorDialog4 = anchorPerfMonitorWidget2.r;
                    if (iAnchorPerMonitorDialog4 != null) {
                        iAnchorPerMonitorDialog4.switchTempStatus(anchorPerfMonitorWidget2.f);
                    }
                } else if (i == 3) {
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget3 = this.r;
                    IAnchorPerMonitorDialog iAnchorPerMonitorDialog5 = anchorPerfMonitorWidget3.r;
                    if (iAnchorPerMonitorDialog5 != null) {
                        iAnchorPerMonitorDialog5.switchNetStatus(anchorPerfMonitorWidget3.g);
                    }
                } else if (i == 4) {
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget4 = this.r;
                    if ((!anchorPerfMonitorWidget4.f6149O || !anchorPerfMonitorWidget4.M) && (iAnchorPerMonitorDialog2 = anchorPerfMonitorWidget4.r) != null) {
                        iAnchorPerMonitorDialog2.switchMicStatus(anchorPerfMonitorWidget4.i, anchorPerfMonitorWidget4.V0);
                    }
                } else if (i == 5 && (iAnchorPerMonitorDialog = (anchorPerfMonitorWidget = this.r).r) != null) {
                    iAnchorPerMonitorDialog.switchStableMode(anchorPerfMonitorWidget.j);
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.w9.LIZ(roomContextLIZLLL, RoomContext.S9[45])) != null) {
                    int i2 = msg.what;
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget5 = this.r;
                    interfaceC1162304Zu.setValue(new AnchorFloatWindowPerfData(i2, anchorPerfMonitorWidget5.f, anchorPerfMonitorWidget5.g, anchorPerfMonitorWidget5.i, anchorPerfMonitorWidget5.j));
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AnchorPerfMonitorWidget_<init>_dialogHandler");
        this.W = (HandlerC1456080nsx) transmitHandler;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2) { // from class: X.0nsy
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                InterfaceC1456140nt3 interfaceC1456140nt3;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 2) {
                    InterfaceC1456140nt3 interfaceC1456140nt32 = (InterfaceC1456140nt3) this.r.T.getValue();
                    if (interfaceC1456140nt32 != null) {
                        interfaceC1456140nt32.yQ0(this.r.f);
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    InterfaceC1456140nt3 interfaceC1456140nt33 = (InterfaceC1456140nt3) this.r.T.getValue();
                    if (interfaceC1456140nt33 == null) {
                        return;
                    }
                    interfaceC1456140nt33.B30(this.r.g);
                    return;
                }
                if (i == 4) {
                    InterfaceC1456140nt3 interfaceC1456140nt34 = (InterfaceC1456140nt3) this.r.T.getValue();
                    if (interfaceC1456140nt34 == null) {
                        return;
                    }
                    interfaceC1456140nt34.J81(this.r.i);
                    return;
                }
                if (i == 6) {
                    InterfaceC1456140nt3 interfaceC1456140nt35 = (InterfaceC1456140nt3) this.r.T.getValue();
                    if (interfaceC1456140nt35 == null) {
                        return;
                    }
                    interfaceC1456140nt35.H11(true);
                    return;
                }
                if (i != 7 || (interfaceC1456140nt3 = (InterfaceC1456140nt3) this.r.T.getValue()) == null) {
                    return;
                }
                interfaceC1456140nt3.H11(false);
            }
        };
        QmiHandler.setName2(transmitHandler2, "AnchorPerfMonitorWidget_<init>_statusPanelEntranceHandler");
        this.f6150X = (HandlerC1456090nsy) transmitHandler2;
        this.Z = new BroadcastReceiver() { // from class: X.0nsw
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) throws JSONException {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                AnchorPerfMonitorWidget anchorPerfMonitorWidget = this.LIZ;
                UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                if (usbDevice != null) {
                    String strLIZJ = UsbDeviceUtils.LIZJ(usbDevice);
                    if (Intrinsics.areEqual("android.hardware.usb.action.USB_DEVICE_ATTACHED", intent.getAction()) && context != null && !SoundCardModeManager.LIZ.LIZ()) {
                        anchorPerfMonitorWidget.th(strLIZJ);
                    } else {
                        if (!Intrinsics.areEqual("android.hardware.usb.action.USB_DEVICE_DETACHED", intent.getAction())) {
                            return;
                        }
                        SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
                        if (!SoundCardModeManager.LIZJ()) {
                            return;
                        }
                        SoundCardModeManager.LJ("", false);
                    }
                }
            }
        };
        this.H0 = new InterfaceC1451670nlq() { // from class: X.0nlo
            @Override // X.InterfaceC1451670nlq
            public final void onLowMemory() {
                InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702306eoFn1 = roomContextLIZLLL.Fn1()) != null && !interfaceC1702306eoFn1.getValue().booleanValue()) {
                    ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).handleLowMemory();
                }
            }
        };
        Boolean value2 = C1451200nl5.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.L0 = value2.booleanValue();
        this.V0 = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String str;
        Disposable disposable;
        if (this.u.LIZ()) {
            Context context = this.context;
            C1456070nsw usbReceiver = this.Z;
            Intrinsics.checkNotNullParameter(usbReceiver, "usbReceiver");
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, usbReceiver);
            }
        }
        super.onDestroy();
        CompletableJob completableJob = this.U;
        if (completableJob != null) {
            Job.DefaultImpls.cancel$default((Job) completableJob, (CancellationException) null, 1, (Object) null);
        }
        HandlerC1456060nsv handlerC1456060nsv = this.V;
        if (handlerC1456060nsv != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1456060nsv, null);
        }
        QmiHandler.removeCallbacksAndMessages2(this.W, null);
        QmiHandler.removeCallbacksAndMessages2(this.f6150X, null);
        this.f6152m.dispose();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("voice_status_mute", String.valueOf(this.D.get()));
        linkedHashMap.put("voice_status_voice_unusual", String.valueOf(this.B.get()));
        linkedHashMap.put("network_status_normal", String.valueOf(this.x.get()));
        linkedHashMap.put("network_status_wave", String.valueOf(this.y.get()));
        linkedHashMap.put("network_status_bad", String.valueOf(this.z.get()));
        linkedHashMap.put("network_status_no_network", String.valueOf(this.A.get()));
        linkedHashMap.put("temperature_status_normal", String.valueOf(this.E.get()));
        linkedHashMap.put("temperature_status_device_heat", String.valueOf(this.F.get()));
        linkedHashMap.put("temperature_status_device_over_heat", String.valueOf(this.G.get()));
        View view = this.contentView;
        if (view != null && view.isHardwareAccelerated()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_hard_acc_enabled", str);
        Room room = this.a;
        if (room != null) {
            linkedHashMap.put("room_id", String.valueOf(room.getId()));
            linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_quality_unit_show", linkedHashMap, new Object[0]);
        IAnchorPerMonitorDialog iAnchorPerMonitorDialog = this.r;
        if (iAnchorPerMonitorDialog != null) {
            iAnchorPerMonitorDialog.dismiss();
        }
        Disposable disposable2 = this.P;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.P) != null) {
            disposable.dispose();
        }
        DataCollector.LIZ();
        DataCollector.LIZJ(false);
        DataCollector.LJ = null;
        DataCollector.LIZJ = null;
        CompositeDisposable compositeDisposable = DataCollector.LIZLLL;
        if (compositeDisposable != null && compositeDisposable.isDisposed()) {
            CompositeDisposable compositeDisposable2 = DataCollector.LIZLLL;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            DataCollector.LIZLLL = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if (i == 256) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIJI(contentView);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if (i == 256) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof HideShortTouchAreaEvent) {
            boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
            View view = this.contentView;
            if (shouldHideShortTouchAreaEvent) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
            return;
        }
        if (!(event instanceof AnchorSilenceEvent) || this.w) {
            return;
        }
        if (((AnchorSilenceEvent) event).isSilence()) {
            i = 5;
        } else {
            i = 8;
        }
        vh(new C1454500nqP(1, i));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C06V5 c06v5;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            boolean zBooleanValue = true;
            int i = 8;
            if (iHashCode != -738124344) {
                if (iHashCode == 1060055221 && key.equals("data_keyboard_status")) {
                    Boolean bool = (Boolean) kVData.getData(Boolean.TRUE);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    this.k = zBooleanValue;
                    View view = this.contentView;
                    if (view != null) {
                        if (!zBooleanValue && !this.l) {
                            i = 0;
                        }
                        view.setVisibility(i);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("cmd_official_inspector") || (c06v5 = (C06V5) kVData.getData()) == null) {
                return;
            }
            int i2 = c06v5.LIZ;
            if (i2 != 0) {
                if (i2 != 2) {
                    return;
                }
                this.l = false;
                View view2 = this.contentView;
                if (view2 == null) {
                    return;
                }
                if (!this.k) {
                    i = 0;
                }
                view2.setVisibility(i);
                return;
            }
            this.l = true;
            View view3 = this.contentView;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(8);
        }
    }

    public final void th(final String str) {
        IHostAction iHostAction;
        Disposable disposable;
        if (this.context == null) {
            return;
        }
        Disposable disposable2 = this.o;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.o) != null) {
            disposable.dispose();
        }
        SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
        if (!SoundCardModeManager.LIZJ() && UsbDeviceUtils.LIZ() && (iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class)) != null) {
            LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
            liveCommonPushMessage.setTitle(C1621630sBy.LJJIII(R.string.__res_0x7f1151da));
            liveCommonPushMessage.setButtonText(C1621630sBy.LJJIII(R.string.__res_0x7f1151db));
            iHostAction.showInnerPush(12, liveCommonPushMessage, new C0B8Z() { // from class: X.0PKm
                @Override // X.C0B8Z
                public final void LIZIZ() {
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_common_inner_push", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("business_scene", "sound_card_suggestion")), Room.class);
                }

                @Override // X.C0B8Z
                public final void LIZ() throws JSONException {
                    SoundCardModeManager soundCardModeManager2 = SoundCardModeManager.LIZ;
                    SoundCardModeManager.LJ("", true);
                    SoundCardModeManager.LIZLLL(str, true);
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_soundcard_button_on", MapsKt__MapsKt.mapOf(TuplesKt.to("event_page", "sound_card_suggestion"), TuplesKt.to("capability_button_action", "on")), Room.class);
                }
            });
        }
    }

    public final void Ig(String str) {
        String str2 = this.s.format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(' ');
        sb.append(str);
        ((ArrayList) this.p).add(0, StringBuilderCache.release(sb));
        if (((ArrayList) this.p).size() > this.v) {
            List<String> list = this.p;
            ((ArrayList) list).remove(((ArrayList) list).size() - 1);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061d5c)), 0, str2.length(), 33);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(str);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061d63)), str2.length(), spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), 0, spannableStringBuilder.length(), 33);
        ((ArrayList) this.q).add(0, spannableStringBuilder);
        if (((ArrayList) this.q).size() > this.v) {
            List<CharSequence> list2 = this.q;
            ((ArrayList) list2).remove(((ArrayList) list2).size() - 1);
        }
        sendEmptyMessage(1);
        sendEmptyMessage(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0nku] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r12) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget.onLoad(java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vh(X.C1454500nqP r10) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget.vh(X.0nqP):void");
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, android.os.Looper] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposable;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        String str;
        LiveMode value;
        boolean z;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl12;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl13;
        LiveMode value2;
        int i;
        ALogger.d("AnchorVolumnOptiTAG", "onInit");
        this.b = (ImageView) findViewById(R.id.qx_);
        this.c = (ImageView) findViewById(R.id.z_h);
        this.d = (ImageView) findViewById(R.id.r3l);
        this.e = findViewById(R.id.root_view);
        ImageView imageView = this.b;
        if (imageView != null) {
            if (this.w) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            Jg(imageView2, R.drawable.__res_0x7f086a64);
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            Jg(imageView3, R.drawable.__res_0x7f086bce);
        }
        ImageView imageView4 = this.d;
        if (imageView4 != null) {
            Jg(imageView4, R.drawable.__res_0x7f086a98);
        }
        LiveAccessibilityHelper.LIZIZ(this.contentView, "性能状态", true);
        LiveMode value3 = null;
        if (this.u.LIZ()) {
            SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
            Context context = this.context;
            C1456070nsw usbReceiver = this.Z;
            Intrinsics.checkNotNullParameter(usbReceiver, "usbReceiver");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            if (context != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, usbReceiver, intentFilter);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.anc17", "regusbrec4", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("AnchorPerfMonitorWidget", "register usb Receiver fail " + e);
                }
            }
            if (SoundCardModeManager.LIZJ()) {
                sendEmptyMessage(6);
                sendEmptyMessageDelayed(7, 5000L);
            }
            ((LiveData) SoundCardModeManager.LIZJ.getValue()).observe(this, new C06GP(new ALambdaS914S0100000_30(this, 1002)));
            this.U = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            CompletableJob completableJob = this.U;
            Intrinsics.checkNotNull(completableJob);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(main.plus(completableJob)), null, null, new AnchorPerfMonitorWidget$onInit$1$2(soundCardModeManager, this, null), 3, null);
        }
        if (C1452080nmV.LIZ.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RoomContext.getShared(dataCenter)?.liveMode?.value:");
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl13 = roomContextLIZLLL2.Yl1()) != null && (value2 = interfaceC1702306eoYl13.getValue()) != null) {
                str = value2.sceneName;
            } else {
                str = null;
            }
            sb.append(str);
            ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL3 != null && (interfaceC1702306eoYl12 = roomContextLIZLLL3.Yl1()) != null) {
                value = interfaceC1702306eoYl12.getValue();
            } else {
                value = null;
            }
            if (value == LiveMode.SCREEN_RECORD) {
                z = true;
            } else {
                z = false;
            }
            this.f6149O = z;
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS67S0100000_30(this, 46));
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(objectRef, this) { // from class: X.0nsv
            public final /* synthetic */ AnchorPerfMonitorWidget r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) throws Throwable {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i2 = msg.what;
                if (i2 == 1) {
                    AnchorPerfMonitorWidget anchorPerfMonitorWidget = this.r;
                    anchorPerfMonitorWidget.getClass();
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        float temperature = iPerformanceManager.getTemperature();
                        if (temperature > anchorPerfMonitorWidget.f6153t.getTempLevel1()) {
                            if (anchorPerfMonitorWidget.f6148J <= 0) {
                                anchorPerfMonitorWidget.f6148J = System.currentTimeMillis();
                            }
                        } else {
                            anchorPerfMonitorWidget.f6148J = -1L;
                        }
                        if (temperature > anchorPerfMonitorWidget.f6153t.getTempLevel2()) {
                            if (anchorPerfMonitorWidget.K <= 0) {
                                anchorPerfMonitorWidget.K = System.currentTimeMillis();
                            }
                        } else {
                            anchorPerfMonitorWidget.K = -1L;
                        }
                        C1454500nqP c1454500nqP = anchorPerfMonitorWidget.R;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(temperature);
                        sb2.append("");
                        c1454500nqP.LIZJ = StringBuilderCache.release(sb2);
                        anchorPerfMonitorWidget.R.LIZIZ = 1;
                        if (anchorPerfMonitorWidget.K > 0 && System.currentTimeMillis() - anchorPerfMonitorWidget.K >= anchorPerfMonitorWidget.f6153t.getTempHotTime() * 1000) {
                            anchorPerfMonitorWidget.R.LIZIZ = 3;
                        } else if (anchorPerfMonitorWidget.f6148J > 0 && System.currentTimeMillis() - anchorPerfMonitorWidget.f6148J >= anchorPerfMonitorWidget.f6153t.getTempHotTime() * 1000) {
                            anchorPerfMonitorWidget.R.LIZIZ = 2;
                        }
                        C1454500nqP event = anchorPerfMonitorWidget.R;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (anchorPerfMonitorWidget.f != event.LIZIZ) {
                            Disposable disposable2 = anchorPerfMonitorWidget.n;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                            int i3 = event.LIZIZ;
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        ImageView imageView5 = anchorPerfMonitorWidget.c;
                                        if (imageView5 != null) {
                                            anchorPerfMonitorWidget.Jg(imageView5, R.drawable.__res_0x7f086bcd);
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("设备发热严重，温度");
                                        sb3.append(event.LIZJ);
                                        sb3.append("°C");
                                        anchorPerfMonitorWidget.Ig(StringBuilderCache.release(sb3));
                                        anchorPerfMonitorWidget.G.incrementAndGet();
                                        if (anchorPerfMonitorWidget.H.get() == 0) {
                                            long tempHotPushTime = anchorPerfMonitorWidget.f6153t.getTempHotPushTime() * 1000;
                                            Disposable disposableSubscribe = RxUtilKt.LIZJ(tempHotPushTime, tempHotPushTime).ignoreElements().subscribe(new AActionS591S0100000_30(anchorPerfMonitorWidget, 21));
                                            anchorPerfMonitorWidget.f6152m.add(disposableSubscribe);
                                            anchorPerfMonitorWidget.n = disposableSubscribe;
                                        }
                                    }
                                } else {
                                    ImageView imageView6 = anchorPerfMonitorWidget.c;
                                    if (imageView6 != null) {
                                        anchorPerfMonitorWidget.Jg(imageView6, R.drawable.__res_0x7f086bcf);
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("设备发热明显，温度");
                                    sb4.append(event.LIZJ);
                                    sb4.append("°C");
                                    anchorPerfMonitorWidget.Ig(StringBuilderCache.release(sb4));
                                    anchorPerfMonitorWidget.F.incrementAndGet();
                                }
                            } else {
                                ImageView imageView7 = anchorPerfMonitorWidget.c;
                                if (imageView7 != null) {
                                    anchorPerfMonitorWidget.Jg(imageView7, R.drawable.__res_0x7f086bce);
                                }
                                anchorPerfMonitorWidget.E.incrementAndGet();
                            }
                            anchorPerfMonitorWidget.f = event.LIZIZ;
                            anchorPerfMonitorWidget.W.sendEmptyMessage(2);
                            anchorPerfMonitorWidget.f6150X.sendEmptyMessage(2);
                            DataCenter dataCenter = anchorPerfMonitorWidget.dataCenter;
                            if (dataCenter != null) {
                                dataCenter.lambda$put$1("data_cmd_temp_status", Integer.valueOf(anchorPerfMonitorWidget.f));
                            }
                        }
                        int netQuality = iPerformanceManager.getNetQuality();
                        if (netQuality >= anchorPerfMonitorWidget.f6153t.getNetLevel1()) {
                            anchorPerfMonitorWidget.S.LIZIZ = 1;
                        } else if (netQuality >= anchorPerfMonitorWidget.f6153t.getNetLevel2()) {
                            anchorPerfMonitorWidget.S.LIZIZ = 2;
                        } else if (netQuality >= anchorPerfMonitorWidget.f6153t.getNetLevel3()) {
                            anchorPerfMonitorWidget.S.LIZIZ = 3;
                        } else if (netQuality >= -1) {
                            anchorPerfMonitorWidget.S.LIZIZ = 2;
                        } else {
                            anchorPerfMonitorWidget.S.LIZIZ = 4;
                        }
                        int i4 = anchorPerfMonitorWidget.S.LIZIZ;
                        if (anchorPerfMonitorWidget.g != i4) {
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                        if (i4 == 4) {
                                            ImageView imageView8 = anchorPerfMonitorWidget.d;
                                            if (imageView8 != null) {
                                                anchorPerfMonitorWidget.Jg(imageView8, R.drawable.__res_0x7f086a96);
                                            }
                                            anchorPerfMonitorWidget.Ig("当前未连接网络");
                                            if (anchorPerfMonitorWidget.A.incrementAndGet() == 1) {
                                                ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).showInnerPush(2);
                                            }
                                        }
                                    } else {
                                        ImageView imageView9 = anchorPerfMonitorWidget.d;
                                        if (imageView9 != null) {
                                            anchorPerfMonitorWidget.Jg(imageView9, R.drawable.__res_0x7f086a9c);
                                        }
                                        anchorPerfMonitorWidget.Ig("Wi-Fi/移动网络不佳");
                                        anchorPerfMonitorWidget.z.incrementAndGet();
                                    }
                                } else {
                                    ImageView imageView10 = anchorPerfMonitorWidget.d;
                                    if (imageView10 != null) {
                                        anchorPerfMonitorWidget.Jg(imageView10, R.drawable.__res_0x7f086a9a);
                                    }
                                    anchorPerfMonitorWidget.Ig("Wi-Fi/移动网络波动");
                                    anchorPerfMonitorWidget.y.incrementAndGet();
                                }
                            } else {
                                ImageView imageView11 = anchorPerfMonitorWidget.d;
                                if (imageView11 != null) {
                                    anchorPerfMonitorWidget.Jg(imageView11, R.drawable.__res_0x7f086a98);
                                }
                                anchorPerfMonitorWidget.x.incrementAndGet();
                            }
                            anchorPerfMonitorWidget.g = i4;
                            anchorPerfMonitorWidget.W.sendEmptyMessage(3);
                            anchorPerfMonitorWidget.f6150X.sendEmptyMessage(3);
                            DataCenter dataCenter2 = anchorPerfMonitorWidget.dataCenter;
                            if (dataCenter2 != null) {
                                dataCenter2.lambda$put$1("data_cmd_net_status", Integer.valueOf(anchorPerfMonitorWidget.g));
                            }
                        }
                    }
                    sendEmptyMessageDelayed(1, this.r.f6153t.getTempNetInterval() * 1000);
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                AnchorPerfMonitorWidget anchorPerfMonitorWidget2 = this.r;
                anchorPerfMonitorWidget2.vh(anchorPerfMonitorWidget2.Q);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(objectRef.element);
                this.r = this;
            }
        };
        QmiHandler.setName2(transmitHandler, "AnchorPerfMonitorWidget_onInit");
        HandlerC1456060nsv handlerC1456060nsv = (HandlerC1456060nsv) transmitHandler;
        this.V = handlerC1456060nsv;
        if (handlerC1456060nsv != null) {
            handlerC1456060nsv.sendEmptyMessageDelayed(1, 5000L);
        }
        HandlerC1456060nsv handlerC1456060nsv2 = this.V;
        if (handlerC1456060nsv2 != null) {
            handlerC1456060nsv2.postDelayed(new Runnable() { // from class: X.0nt1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.uh();
                }
            }, 5000L);
        }
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL4 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL4.Yl1()) != null) {
            value3 = interfaceC1702306eoYl1.getValue();
        }
        if (value3 == LiveMode.SCREEN_RECORD) {
            this.f6152m.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1003), 434)));
        }
        if (!C1797806uD.LIZ()) {
            this.f6152m.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 17), 434)));
        }
        if (this.f6149O) {
            this.L = false;
            this.M = false;
            this.N = false;
            this.f6152m.add(RxBus.LIZJ().LIZIZ(LiveAnchorAudioFocusGetEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 998), 434)));
            this.f6152m.add(RxBus.LIZJ().LIZIZ(LiveAnchorAccessibilityOnEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 999), 434)));
            this.f6152m.add(RxBus.LIZJ().LIZIZ(LiveAnchorOpenPerfMonitorDialogEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1000), 434)));
        }
        this.f6152m.add(RxBus.LIZJ().LIZIZ(C06PH.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1001), 434)));
        this.f6152m.add(RxBus.LIZJ().LIZIZ(C776200UQd.class).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(255), 434)));
        this.f6151Y = false;
        if (LIVE_BROADCAST_STABLE_MODE_ENABLE.INSTANCE.getValue().booleanValue() || this.f6149O) {
            try {
                if (DownloadableModelSupport.isInitialized()) {
                    DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements(new String[]{"liveBaseModels"}, new IFetchModelListener() { // from class: X.0nt0
                        @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                        public final void onFailed(Exception exc) {
                            if (exc != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                        public final void onSuccess(String[] strArr) {
                            if (strArr != null) {
                                strArr.toString();
                            }
                        }
                    });
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.r.dis.anc17", "oin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (!C1455840nsZ.LIZ() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2)) != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null && (observableOnValueChanged = interfaceC1162204ZtVn1.onValueChanged()) != null) {
                observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1004), 434));
            }
        }
        Disposable disposable2 = this.P;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.P) != null) {
            disposable.dispose();
        }
        DataCollector.LIZIZ(this.context);
        if (DataCollector.LIZ.LIZ()) {
            Kg();
            this.P = Observable.timer(DataCollector.LIZ.LJFF(), TimeUnit.SECONDS).repeat().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1006), 434));
        }
    }

    public final void Jg(ImageView imageView, int i) {
        try {
            if (!this.I.containsKey(Integer.valueOf(i))) {
                this.I.put(Integer.valueOf(i), BitmapFactory.decodeResource(imageView.getResources(), i));
            }
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) this.I).get(Integer.valueOf(i)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.dis.anc17", "lodra1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!this.f6151Y) {
                SafetyGuard.ensureNotReachHere(th, "anchor apm load image error");
                this.f6151Y = true;
            }
        }
    }
}
