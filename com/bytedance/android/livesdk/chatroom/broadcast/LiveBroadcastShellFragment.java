package com.bytedance.android.livesdk.chatroom.broadcast;

import X.AbstractC1554105w0;
import X.AnonymousClass0632;
import X.C04N0;
import X.C04QX;
import X.C04YA;
import X.C04YG;
import X.C04ZY;
import X.C061O;
import X.C061U;
import X.C062V;
import X.C0QAX;
import X.C0QK2;
import X.C0ZN1;
import X.C1132004Od;
import X.C1303540juv;
import X.C1408450me8;
import X.C1408600meN;
import X.C1420630mxm;
import X.C1433410nIO;
import X.C1445940ncb;
import X.C1447960nfr;
import X.C1448520ngl;
import X.C1450030njC;
import X.C1453380nob;
import X.C1454020npd;
import X.C1454060nph;
import X.C1454360nqB;
import X.C1479200oUF;
import X.C1528305rq;
import X.C1554005vz;
import X.C1559805wv;
import X.C1566205xx;
import X.C1569205yR;
import X.C1569305yS;
import X.C1614630s0g;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C187O;
import X.C1887107Ko;
import X.C273420Agr;
import X.C275130Ajc;
import X.C279640Aqt;
import X.C280640AsV;
import X.C289910BHu;
import X.C631090OiO;
import X.C631930Ojk;
import X.C637680Ot1;
import X.C672690QKa;
import X.C672700QKb;
import X.C936490aMu;
import X.C944660aa5;
import X.InterfaceC1129004Mz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1302800jtj;
import X.InterfaceC1303250juS;
import X.InterfaceC1419010mvA;
import X.InterfaceC1439650nSS;
import X.InterfaceC1450140njN;
import X.InterfaceC1450170njQ;
import X.InterfaceC1453740npB;
import X.InterfaceC1453760npD;
import X.InterfaceC1453980npZ;
import X.InterfaceC1454110npm;
import X.InterfaceC15942065x;
import X.InterfaceC1702306eo;
import X.InterfaceC1935207bH;
import X.InterfaceC316240CLb;
import X.InterfaceC638250Otw;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import X.RunnableC1449920nj1;
import X.RunnableC1453950npW;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS142S0100000_2;
import Y.AObserverS260S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.savedstate.SavedStateRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.monitor.LiveBroadcastSceneOwner;
import com.bytedance.android.livesdk.chatroom.broadcast.startlive.StartLivePageListener;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.config.PerformanceTestSettingKey;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.interactivity.api.utils.MessageStyleFormatter;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveBroadcastShellFragment extends C04YA implements C0QK2, C04ZY, WeakHandler.IHandler, InterfaceC1302800jtj, InterfaceC638250Otw {
    public static boolean N;
    public boolean A;
    public final PluginProperty<String> B;
    public C1454360nqB C;
    public RoomCreateStatusHelper D;
    public final RunnableC1453950npW E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6259J;
    public boolean K;
    public boolean L;
    public boolean M;
    public View c;
    public InterfaceC1453760npD d;
    public InterfaceC1450170njQ e;
    public InterfaceC1453740npB f;
    public C04QX g;
    public InterfaceC1454110npm h;
    public Room j;
    public InterfaceC15942065x k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f6260m;
    public RunnableC1449920nj1 n;
    public final Boolean o;
    public LiveMode p;
    public int q;
    public View r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public long f6261t;
    public boolean u;
    public StreamUrlExtra v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.C04ZY
    public final void D0() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/LiveBroadcastShellFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBroadcastShellFragment";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.C0QK2
    public final void onLiveStreamPushKbps(float f) {
    }

    @Override // X.C0QK2
    public final InterfaceC1450170njQ Fe() {
        return this.e;
    }

    @Override // X.C0QK2
    public final boolean LLJILLL() {
        return this.z;
    }

    @Override // X.C0QK2
    public final boolean Vt() {
        return this.w;
    }

    @Override // X.C0QK2
    public final boolean LLJJ() {
        return !uV();
    }

    @Override // X.C0QK2
    public final void LLJJIJI() {
        InterfaceC1453760npD interfaceC1453760npD = this.d;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLJJIJI();
        }
    }

    @Override // X.InterfaceC1302800jtj
    public final void fl() {
        InterfaceC1453760npD interfaceC1453760npD = this.d;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.K2();
        }
    }

    @Override // X.InterfaceC638250Otw
    public final InterfaceC639450Ovs getLiveStream() {
        return vG();
    }

    @Override // X.C0QK2
    public final void notifyStreamReady() {
        this.H = true;
        ll();
    }

    @Override // X.C0QK2
    public final boolean LJJJIL() {
        InterfaceC1453740npB interfaceC1453740npB = this.f;
        if (interfaceC1453740npB != null) {
            return interfaceC1453740npB.LJJJIL();
        }
        return false;
    }

    @Override // X.C0QK2
    public final void onSurfaceRenderReady() {
        if (this.I) {
            C04QX c04qx = this.g;
            if (c04qx != null) {
                c04qx.onSurfaceRenderReady();
                return;
            }
            return;
        }
        this.f6259J = true;
    }

    @Override // X.C0QK2
    public final InterfaceC639450Ovs vG() {
        InterfaceC1450170njQ interfaceC1450170njQ = this.e;
        if (interfaceC1450170njQ != null) {
            return interfaceC1450170njQ.getLiveStream();
        }
        return null;
    }

    @Override // X.C0QK2
    public final boolean LLJILJIL() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment") != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC638250Otw
    public final void Q1() {
        zV();
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0npf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.CV(true);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.TRUE);
    }

    @Override // X.C0QK2
    public final boolean ti() {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null || (bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA)) == null) {
            return false;
        }
        return bundle.getBoolean("extra_start_live_optimization", false);
    }

    public final InterfaceC1450140njN wV() {
        InterfaceC1450140njN interfaceC1450140njNRL;
        InterfaceC1450170njQ interfaceC1450170njQ = this.e;
        InterfaceC1450140njN interfaceC1450140njNRL2 = null;
        if (interfaceC1450170njQ != null) {
            interfaceC1450140njNRL = interfaceC1450170njQ.rL();
        } else {
            interfaceC1450140njNRL = null;
        }
        if (interfaceC1450140njNRL instanceof InterfaceC1453980npZ) {
            InterfaceC1450170njQ interfaceC1450170njQ2 = this.e;
            if (interfaceC1450170njQ2 != null) {
                interfaceC1450140njNRL2 = interfaceC1450170njQ2.rL();
            }
            Intrinsics.checkNotNull(interfaceC1450140njNRL2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.IBroadcastStreamCapture");
        }
        return interfaceC1450140njNRL2;
    }

    @Override // X.C0QK4
    public final HSImageView y0() {
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_o);
    }

    public LiveBroadcastShellFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveBroadcastShellFragment_<init>_mWeakHandler");
        this.f6260m = weakHandler;
        this.o = C1445940ncb.LIZ.getValue();
        this.q = -1;
        this.f6261t = -1L;
        this.B = new PluginProperty<>("live_preview_stream_info", "");
        this.E = RunnableC1453950npW.a;
    }

    public final void AV() {
        if (AnonymousClass0632.LIZ.getValue().getEnable()) {
            ((InterfaceC1419010mvA) Single.timer(15L, TimeUnit.SECONDS).observeOn(Schedulers.single()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 1058), 9));
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALogger.e("create_duration", "shell onPause");
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_PAUSE, "LiveBroadcastShellFragment");
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().onBackground();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.valueOf(C280640AsV.LIZ()));
        if (this.w && this.z && C672700QKb.LIZIZ().booleanValue()) {
            ALogger.e("LiveBroadcastFunctionBridge", "onStop setLiveType = 0");
            IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
            if (iRoomService != null) {
                iRoomService.setLiveCurType(0);
            }
        }
    }

    @Override // X.C0QK2
    public final void stopLive() {
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.stopLive();
        }
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
    }

    public final boolean uV() {
        Room room;
        AnchorData anchorData;
        String frameScale;
        if (this.p != LiveMode.VIDEO || (((room = this.j) != null && (anchorData = room.anchorData) != null && (frameScale = anchorData.getFrameScale()) != null && frameScale.length() > 0) || this.e == null)) {
            return false;
        }
        return true;
    }

    public final boolean xV() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
        Integer value;
        C04YG c04yg = RoomContext.R9;
        InterfaceC1453740npB interfaceC1453740npB = this.f;
        DataCenter dataCenter = null;
        if (interfaceC1453740npB != null) {
            dataCenter = interfaceC1453740npB.getDataCenter();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtCm1 = roomContextLIZLLL.cm1()) != null && (value = interfaceC1162204ZtCm1.getValue()) != null) {
            if (value.intValue() == 1 || value.intValue() == 2 || value.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void zV() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentTransaction fragmentTransactionBeginTransaction;
        this.d = null;
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("NewStartLiveFragment")) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // X.C0QK2
    public final void hideInteractionFragment() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        C061U c061uJd;
        final C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.setLiveBroadcastFragment(null);
            c04qx.hideFloatFragment();
            InterfaceC1453740npB interfaceC1453740npB = this.f;
            if (interfaceC1453740npB != null && (c061uJd = interfaceC1453740npB.jd()) != null) {
                c04qx.removeOnTouchEventListener(c061uJd.Rg());
                c04qx.removeOnKeyEventListener(c061uJd.zb());
            }
            try {
                FragmentActivity activity = getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(c04qx.self());
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv30", "remint8fr", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveBroadcastFunctionBridge", th.toString());
                this.f6260m.post(new Runnable() { // from class: X.04SZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentManager supportFragmentManager2;
                        FragmentTransaction fragmentTransactionBeginTransaction2;
                        FragmentActivity activity2 = this.a.getActivity();
                        if (activity2 != null && (supportFragmentManager2 = activity2.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction()) != null) {
                            fragmentTransactionBeginTransaction2.remove(c04qx.self());
                            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                        }
                    }
                });
            }
            this.g = null;
            C187O.LIZJ().LIZIZ();
        }
        this.I = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ll() {
        LiveMode streamType;
        if (this.H && this.G && this.f == null) {
            ALogger.e("create_duration", "shell showBroadcastCoreFragment");
            this.j = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            Room room = this.j;
            Bundle bundle = null;
            if (room != null) {
                streamType = room.getStreamType();
            } else {
                streamType = null;
            }
            iPerformanceManager.setStreamType(streamType);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment");
            if (fragmentFindFragmentByTag != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA);
            }
            Fragment fragmentCreateLiveBroadcastFragment = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createLiveBroadcastFragment(this, this.k, bundle);
            if (fragmentCreateLiveBroadcastFragment instanceof InterfaceC1453740npB) {
                this.f = (InterfaceC1453740npB) fragmentCreateLiveBroadcastFragment;
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.e82, fragmentCreateLiveBroadcastFragment, "IBroadcastCoreFragment");
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        RunnableC1449920nj1 runnableC1449920nj1;
        super.onResume();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_RESUME, "LiveBroadcastShellFragment");
        ALogger.e("create_duration", "shell onResume");
        if (this.w && this.z && C672700QKb.LIZIZ().booleanValue()) {
            ALogger.e("LiveBroadcastFunctionBridge", "onResume setLiveType = 3");
            IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
            if (iRoomService != null) {
                iRoomService.setLiveCurType(3);
            }
        }
        if (this.o.booleanValue() && (runnableC1449920nj1 = this.n) != null) {
            runnableC1449920nj1.run();
            this.n = null;
        } else if (!this.u && C1453380nob.LIZ.getValue().booleanValue() && this.F) {
            this.F = false;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment") == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Object obj = this.e;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                fragmentTransactionBeginTransaction.add(R.id.y_n, (Fragment) obj, "IBroadcastStreamFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().onForeground();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C04ZY
    public final boolean onBackPressed() {
        DataCenter dataCenter;
        FragmentActivity activity;
        String packageName;
        String tag;
        ALogger.i("LiveBroadcastFunctionBridge", "LiveBroadcastShellFragment#onBackPressed");
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return false;
        }
        Object obj = this.g;
        if (obj instanceof DialogFragment) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            Dialog dialog = ((DialogFragment) obj).getDialog();
            if (dialog != null) {
                Window window = dialog.getWindow();
                FragmentActivity activity3 = getActivity();
                Intrinsics.checkNotNull(activity3);
                if (window != activity3.getWindow()) {
                    ALogger.i("LiveBroadcastFunctionBridge", "is DialogFragment");
                    return false;
                }
            }
        }
        List<Fragment> fragments = activity2.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<Fragment> it = fragments.iterator();
        while (true) {
            String simpleName = null;
            if (it.hasNext()) {
                Fragment next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check fragment,tag = ");
                if (next != 0) {
                    tag = next.getTag();
                } else {
                    tag = null;
                }
                sb.append(tag);
                sb.append(", class = ");
                if (next != 0) {
                    simpleName = next.getClass().getSimpleName();
                }
                sb.append(simpleName);
                ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
                if ((next instanceof InterfaceC1129004Mz) && ((InterfaceC1129004Mz) next).onBackPressed()) {
                    return true;
                }
            } else {
                RoomCreateStatusHelper roomCreateStatusHelper = this.D;
                if (roomCreateStatusHelper != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mRoomCreateStatusHelper check ");
                    sb2.append(roomCreateStatusHelper.Yk1());
                    sb2.append(", ");
                    sb2.append(this.u);
                    sb2.append(" , ");
                    sb2.append(xV());
                    ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb2));
                    if (roomCreateStatusHelper.Yk1() && !this.u && !xV()) {
                        boolean z = roomCreateStatusHelper.b;
                        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_BLOCK_BACKPRESS_WITH_ROOM_CREATING, String.valueOf(z));
                        if (!z) {
                            ALogger.i("LiveBroadcastFunctionBridge", "isRoomCreating, block onBackPressed");
                            return true;
                        }
                    }
                }
                if (C1433410nIO.LIZ.getValue().booleanValue() && !this.A) {
                    C04YG c04yg = RoomContext.R9;
                    InterfaceC1453740npB interfaceC1453740npB = this.f;
                    if (interfaceC1453740npB != null) {
                        dataCenter = interfaceC1453740npB.getDataCenter();
                    } else {
                        dataCenter = null;
                    }
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
                    if (roomContextLIZLLL != null && roomContextLIZLLL.Kn1().getValue().booleanValue() && roomContextLIZLLL.Fn1().getValue().booleanValue() && (activity = getActivity()) != null && activity.isTaskRoot()) {
                        FragmentActivity activity4 = getActivity();
                        FragmentActivity activity5 = getActivity();
                        if (activity5 != null) {
                            packageName = activity5.getPackageName();
                        } else {
                            packageName = null;
                        }
                        Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(activity4, packageName);
                        FragmentActivity activity6 = getActivity();
                        if (activity6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity6, launchIntentForPackage);
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mIsLoadingFragment = ");
                sb3.append(this.l);
                ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb3));
                if (this.w && this.j == null) {
                    xG(null);
                }
                return this.l;
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IPerformanceManager iPerformanceManager;
        IHostApp iHostApp;
        super.onDestroy();
        if (C672700QKb.LIZIZ().booleanValue() && (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) != null) {
            iHostApp.setStartLivePageSize2Camera(0);
        }
        if (this.y) {
            ALogger.i("LiveBroadcastFunctionBridge", "has destroyed once in all in one mode.");
            return;
        }
        if (this.A && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.setIsMultiProcess(2);
        }
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_DESTROY, "shell_fragment");
        AnchorMainPostOptUtils.clear();
        Room room = this.j;
        if (room != null) {
            IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
            if (iExternalFunctionInjector != null) {
                String idStr = room.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                iExternalFunctionInjector.clearLiveRoomController(idStr, 0);
            }
            if (AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null) {
                ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).stopMkStallMonitorAnchor(room.getRoomId(), "", "", "destroy");
            }
        }
        C1454360nqB c1454360nqB = this.C;
        if (c1454360nqB != null) {
            c1454360nqB.LIZIZ();
        }
        WidgetFrameworkOptHelper.LJI(this.q);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsLive(false);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("stream");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_first_duration");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_second_duration");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_third_duration");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("restart");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_stable_mode");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).stopTimerMonitor(hashCode());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).release(hashCode());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setPushStreamInfo(-1.0d, -1.0d, -1.0d);
        NewBroadcastMonitor.LJIILL();
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZLLL = false;
        if (LiveBroadcastLifecycleMonitor.LJFF) {
            LiveBroadcastLifecycleMonitor.LJFF = false;
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZIZ(LiveBroadcastLifecycleMonitor.LIZIZ);
            Disposable disposable = LiveBroadcastLifecycleMonitor.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().release();
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        LiveMode liveMode = this.p;
        if (liveMode == null) {
            liveMode = LiveMode.VIDEO;
        }
        iBroadcastService.resetHeap(liveMode, getContext());
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ && c1454060nph.getValue().LIZLLL > 0) {
            ALogger.i("【StartLive】", "removeCallbacks");
            QmiHandler.removeCallbacks2(this.f6260m, this.E);
        }
        RoomCreateStatusHelper roomCreateStatusHelper = this.D;
        if (roomCreateStatusHelper != null) {
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.DESTROY_SHELL_FRAGMENT;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.04QX] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // X.C0QK2
    public final void m0() {
        int iHashCode;
        Bundle bundle;
        RoomContext dataContext;
        boolean z;
        String str;
        boolean z2;
        DataCenter dataCenter;
        RoomContext dataContext2;
        InterfaceC639450Ovs liveStream;
        InterfaceC316240CLb interfaceC316240CLbB3;
        AbstractC1554105w0 abstractC1554105w0Aq;
        LiveMode liveMode;
        InterfaceC1450140njN interfaceC1450140njNRL;
        final InterfaceC1439650nSS interfaceC1439650nSSLIZ;
        RoomExtra roomExtra;
        InterfaceC1453740npB interfaceC1453740npB;
        DataCenter dataCenter2;
        RoomExtra roomExtra2;
        C061O c061oU8;
        C061U c061uJd;
        RoomContext dataContext3;
        long roomId;
        DataCenter dataCenter3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInteractionFragment mBroadcastCoreFragment hashcode:");
        InterfaceC1453740npB interfaceC1453740npB2 = this.f;
        int iHashCode2 = 0;
        if (interfaceC1453740npB2 != null) {
            iHashCode = interfaceC1453740npB2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.e("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
        InterfaceC1453740npB interfaceC1453740npB3 = this.f;
        if (interfaceC1453740npB3 != null && (dataCenter3 = interfaceC1453740npB3.getDataCenter()) != null) {
            dataCenter3.observe("cmd_widget_loaded_v2", new AObserverS260S0100000_30(this, 9));
        }
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHOW_INTERACTION_START);
        C1132004Od c1132004Od = C1132004Od.LIZ;
        Intrinsics.checkNotNull(getContext());
        c1132004Od.getClass();
        getLifecycle();
        Intrinsics.checkNotNull(getContext());
        getLifecycle();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str2 = C04QX.LLILZ;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str2);
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Bundle arguments = getArguments();
        RadioStateCallback radioStateCallback = null;
        if (arguments != null) {
            bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA);
        } else {
            bundle = null;
        }
        long jLongValue = 0;
        if (AnchorPerformanceConfig.open()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bundle != null) {
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", jCurrentTimeMillis);
            }
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                Room room = this.j;
                if (room != null) {
                    roomId = room.getRoomId();
                } else {
                    roomId = 0;
                }
                iPerformanceManager.onInitRoomStart(roomId, String.valueOf(jCurrentTimeMillis - this.f6261t));
            }
        }
        InterfaceC1453740npB interfaceC1453740npB4 = this.f;
        if (interfaceC1453740npB4 == null || (dataContext = interfaceC1453740npB4.getDataContext()) == null) {
            return;
        }
        this.j = dataContext.getRoom().getValue();
        DataCenter dataCenter4 = interfaceC1453740npB4.getDataCenter();
        if (dataCenter4 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataCenter null  mBroadcastCoreFragment hashcode:");
            InterfaceC1453740npB interfaceC1453740npB5 = this.f;
            if (interfaceC1453740npB5 != null) {
                iHashCode2 = interfaceC1453740npB5.hashCode();
            }
            sb2.append(iHashCode2);
            ALogger.e("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb2));
            return;
        }
        if (!this.A && !this.u) {
            z = false;
        } else {
            z = true;
        }
        dataCenter4.lambda$put$1("data_live_anchor_is_restart", Boolean.valueOf(z));
        if (C672700QKb.LIZ().booleanValue() && this.w) {
            str = "single_page";
        } else {
            str = "take_page";
        }
        dataCenter4.lambda$put$1("cmd_anchor_start_live_page_mode", str);
        Long lLIZIZ = C0QAX.LIZ.getValue().LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        }
        dataCenter4.lambda$put$1("cmd_anchor_p1_widget_delayed_time", Long.valueOf(jLongValue));
        if (bundle != null && bundle.getBoolean("extra_start_live_restart") && C1433410nIO.LIZ.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        dataContext.Kn1().LIZLLL(Boolean.valueOf(z2));
        if (z2) {
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("restart", new LinkedHashMap());
        }
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.unloadWidgetIfNecessary();
        }
        if (PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
            interfaceC1439650nSSLIZ = 0;
        } else {
            Room room2 = this.j;
            if (room2 != null) {
                InterfaceC1453740npB interfaceC1453740npB6 = this.f;
                if (interfaceC1453740npB6 != null && (dataCenter = interfaceC1453740npB6.getDataCenter()) != null) {
                    InterfaceC1453740npB interfaceC1453740npB7 = this.f;
                    if (interfaceC1453740npB7 != null && (dataContext2 = interfaceC1453740npB7.getDataContext()) != null) {
                        InterfaceC1450170njQ interfaceC1450170njQ = this.e;
                        if (interfaceC1450170njQ != null) {
                            liveStream = interfaceC1450170njQ.getLiveStream();
                        } else {
                            liveStream = null;
                        }
                        InterfaceC1450170njQ interfaceC1450170njQ2 = this.e;
                        if (interfaceC1450170njQ2 != null && (interfaceC1450140njNRL = interfaceC1450170njQ2.rL()) != null) {
                            interfaceC316240CLbB3 = interfaceC1450140njNRL.B3();
                        } else {
                            interfaceC316240CLbB3 = null;
                        }
                        InterfaceC1453740npB interfaceC1453740npB8 = this.f;
                        if (interfaceC1453740npB8 != null) {
                            abstractC1554105w0Aq = interfaceC1453740npB8.aq();
                        } else {
                            abstractC1554105w0Aq = null;
                        }
                        if (room2.isLiveTypeAudio()) {
                            liveMode = LiveMode.AUDIO;
                        } else if (room2.isMediaRoom()) {
                            liveMode = LiveMode.MEDIA;
                        } else {
                            liveMode = LiveMode.VIDEO;
                        }
                        interfaceC1439650nSSLIZ = C1569205yR.LIZ(xV(), new C1569305yS(dataCenter, dataContext2, room2, liveMode, liveStream, interfaceC316240CLbB3, abstractC1554105w0Aq));
                    } else {
                        throw new RuntimeException("getInteractionFragment error, roomContext is null");
                    }
                } else {
                    throw new RuntimeException("getInteractionFragment error, dataCenter is null");
                }
            } else {
                throw new RuntimeException("getInteractionFragment error, room is null");
            }
        }
        this.g = interfaceC1439650nSSLIZ;
        if (interfaceC1439650nSSLIZ != 0) {
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsAnchor(true);
            interfaceC1439650nSSLIZ.setArguments(bundle);
            InterfaceC1453740npB interfaceC1453740npB9 = this.f;
            if (interfaceC1453740npB9 != null) {
                c061oU8 = interfaceC1453740npB9.U8();
            } else {
                c061oU8 = null;
            }
            interfaceC1439650nSSLIZ.setAnchorFlingCallback(c061oU8);
            Lazy lazy = MessageStyleFormatter.LIZ;
            InterfaceC1453740npB interfaceC1453740npB10 = this.f;
            if (interfaceC1453740npB10 != null && (dataContext3 = interfaceC1453740npB10.getDataContext()) != null) {
                dataContext3.LJJJJZI().setValue(Boolean.valueOf(interfaceC1439650nSSLIZ.isPortraitView()));
            }
            Room room3 = this.j;
            if (room3 != null && !room3.isLiveTypeAudio()) {
                InterfaceC1450140njN interfaceC1450140njNWV = wV();
                if (interfaceC1450140njNWV != null) {
                    interfaceC1450140njNWV.yc(interfaceC1439650nSSLIZ);
                }
                InterfaceC1450140njN interfaceC1450140njNWV2 = wV();
                if (interfaceC1450140njNWV2 != null) {
                    interfaceC1450140njNWV2.t4(interfaceC1439650nSSLIZ);
                }
                interfaceC1439650nSSLIZ.postOnViewModulePrepared(new Runnable() { // from class: X.0npO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1450140njN interfaceC1450140njNWV3;
                        LiveBroadcastShellFragment liveBroadcastShellFragment = this.a;
                        if (liveBroadcastShellFragment.g != null && (interfaceC1450140njNWV3 = liveBroadcastShellFragment.wV()) != null) {
                            interfaceC1450140njNWV3.v4(interfaceC1439650nSSLIZ.getAnchorStickerContainerView(), interfaceC1439650nSSLIZ.getChildFragmentManager());
                        }
                    }
                });
            }
            InterfaceC1453740npB interfaceC1453740npB11 = this.f;
            if (interfaceC1453740npB11 != null && (c061uJd = interfaceC1453740npB11.jd()) != null) {
                interfaceC1439650nSSLIZ.setLiveBroadcastFragment(c061uJd);
                interfaceC1439650nSSLIZ.addOnTouchEventListener(c061uJd.Rg());
                interfaceC1439650nSSLIZ.addOnKeyEventListener(c061uJd.zb());
                radioStateCallback = c061uJd.getRadioStateCallback();
            }
            interfaceC1439650nSSLIZ.addRadioStateCallback(radioStateCallback);
            if (!C631930Ojk.LIZ.getValue().booleanValue() && Build.VERSION.SDK_INT <= 29) {
                interfaceC1439650nSSLIZ.show(supportFragmentManager, str2);
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.l30, interfaceC1439650nSSLIZ.self(), str2);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(this.j);
        }
        this.I = true;
        if (this.f6259J) {
            onSurfaceRenderReady();
            this.f6259J = false;
        }
        if (this.K) {
            switchRecordEnable(this.L);
        }
        dataContext.isAnchor().LIZLLL(Boolean.TRUE);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RoomContextInitHelper.LIZIZ(contextRequireContext, dataContext, dataCenter4);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            IService service = ServiceManager.getService(IHostGameCP.class);
            Intrinsics.checkNotNull(service);
            InterfaceC1935207bH value = dataContext.mo1().getValue();
            Intrinsics.checkNotNull(value);
            Object objLLLL = ((IHostGameCP) service).LLLL(value);
            if (objLLLL instanceof C04N0) {
                dataContext.ho1().LIZJ(new ALambdaS861S0100000_30(objLLLL, 652));
            }
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
        Boolean boolLIZ = pluginProperty.LIZ();
        Room room4 = this.j;
        if (room4 != null && (roomExtra2 = room4.extra) != null && !roomExtra2.getRealTimeReplayEnable() && boolLIZ.booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f83));
        }
        Room room5 = this.j;
        if (room5 != null && (roomExtra = room5.extra) != null && roomExtra.getRealTimeReplayEnable() && boolLIZ.booleanValue() && (interfaceC1453740npB = this.f) != null && (dataCenter2 = interfaceC1453740npB.getDataCenter()) != null) {
            dataCenter2.observe("data_link_state", new AObjectS142S0100000_2(this, 17));
        }
    }

    @Override // X.C0QK2
    public final void LJJIIZI(int i) {
        InterfaceC1453740npB interfaceC1453740npB = this.f;
        if (interfaceC1453740npB != null) {
            interfaceC1453740npB.LJJIIZI(i);
        }
    }

    @Override // X.C0QK2
    public final void LJJJJIZL(int i) {
        InterfaceC1453740npB interfaceC1453740npB = this.f;
        if (interfaceC1453740npB != null) {
            interfaceC1453740npB.LJJJJIZL(i);
        }
    }

    @Override // X.InterfaceC1302800jtj
    public final void DI(String sdkParams) {
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        PluginProperty<String> pluginProperty = this.B;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, sdkParams);
        ALogger.i("LiveBroadcastFunctionBridge", "updateSdkParams by create info.");
        EV(sdkParams, "create_info_success");
    }

    @Override // X.C0QK2
    public final void switchRecordEnable(boolean z) {
        if (this.I) {
            C04QX c04qx = this.g;
            if (c04qx != null) {
                c04qx.switchRecordEnable(z);
                return;
            }
            return;
        }
        this.K = true;
        this.L = z;
    }

    @Override // X.InterfaceC1302800jtj
    public final void LLLLIL(String sourceParams) {
        Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
        try {
            if (StringsKt__StringsKt.contains$default((CharSequence) sourceParams, (CharSequence) "connect_status", false, 2, (Object) null)) {
                Bundle bundle = new Bundle();
                bundle.putString("sourceParams", sourceParams);
                InterfaceC1453760npD interfaceC1453760npD = this.d;
                if (interfaceC1453760npD != null) {
                    interfaceC1453760npD.LJJJLZIJ(bundle);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv30", "updateSourceParams", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ALogger.e("LiveBroadcastFunctionBridge", message);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LiveBroadcastSceneOwner.LJII.LIZIZ(activity);
        }
        try {
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).reportMemoryWhenEnterLivePage(this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv30", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvnet(C1420630mxm c1420630mxm) {
        HashMap<String, String> map;
        ALogger.i("LiveBroadcastFunctionBridge", "receive LiveRestartEvent");
        if (this.d != null) {
            IHostVerify iHostVerify = (IHostVerify) ServiceManager.getService(IHostVerify.class);
            if (iHostVerify == null || (map = iHostVerify.getVerifyParams()) == null) {
                map = new HashMap<>();
            }
            if (c1420630mxm != null && c1420630mxm.LIZ == 1 && c1420630mxm.LIZIZ) {
                map.put("live_agreement", ProfileManager.VERSION);
                map.put("live_answer", ProfileManager.VERSION);
            }
            InterfaceC1453760npD interfaceC1453760npD = this.d;
            if (interfaceC1453760npD != null) {
                interfaceC1453760npD.LJJLJ(map);
            }
        }
    }

    @Override // X.InterfaceC1302800jtj
    public final void P1(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveModeChange from ");
        sb.append(this.p);
        sb.append(" to ");
        sb.append(liveMode);
        ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
        this.p = liveMode;
        NewBroadcastMonitor.LJIILJJIL(liveMode);
        InterfaceC1450170njQ interfaceC1450170njQ = this.e;
        if (interfaceC1450170njQ != null) {
            interfaceC1450170njQ.P1(liveMode);
        }
        String strLIZ = this.B.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
        EV(strLIZ, "liveMode_change");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        SavedStateRegistry savedStateRegistry;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!C1408600meN.LIZ.getValue().booleanValue()) {
            return;
        }
        if (this.f == null || LJJJIL()) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null && (savedStateRegistry = activity.getSavedStateRegistry()) != null) {
                    savedStateRegistry.LIZIZ("shell_frag_save_state", new InterfaceC1303250juS() { // from class: X.0jtn
                        @Override // X.InterfaceC1303250juS
                        public final Bundle saveState() {
                            Bundle bundle;
                            String string;
                            Bundle bundle2;
                            String string2;
                            Bundle bundle3 = new Bundle();
                            LiveBroadcastShellFragment liveBroadcastShellFragment = this.a;
                            bundle3.putBoolean("fragment_save_state_not_in_liveStreaming", true);
                            Bundle arguments = liveBroadcastShellFragment.getArguments();
                            if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null && (string2 = bundle2.getString("extra_live_from_type")) != null) {
                                bundle3.putString("extra_live_from_type", string2);
                            }
                            Bundle arguments2 = liveBroadcastShellFragment.getArguments();
                            if (arguments2 != null && (bundle = arguments2.getBundle(MiPushMessage.KEY_EXTRA)) != null && (string = bundle.getString("extra_live_source_params")) != null) {
                                bundle3.putString("extra_live_source_params", string);
                            }
                            return bundle3;
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv30", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveBroadcastFunctionBridge", e);
            }
        }
    }

    public final Pair<Integer, Integer> vV(String str) throws NumberFormatException {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 2) {
                return null;
            }
            return new Pair<>(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv30", "charat1strtint3pai2", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveBroadcastFunctionBridge", e);
            return null;
        }
    }

    @Override // X.InterfaceC638250Otw
    public final void xG(Map<String, String> map) {
        FragmentActivity activity;
        if (this.w && this.j == null) {
            ALogger.i("LiveBroadcastFunctionBridge", "onDestroy before finish. when all in one mode.");
            onDestroy();
            this.y = true;
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && this.x) {
            Intent intent = new Intent();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.setResult(-1, intent);
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.finish();
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && this.x && (activity = getActivity()) != null) {
            activity.overridePendingTransition(0, R.anim.__res_0x7f0104a3);
        }
    }

    public final void CV(boolean z) {
        FragmentManager supportFragmentManager;
        InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment;
        String string;
        String string2;
        boolean z2;
        long j;
        long jCurrentTimeMillis;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        int[] intArray;
        String string8;
        Bundle bundle6;
        Bundle bundle7;
        Bundle bundle8;
        Bundle bundle9;
        Bundle bundle10;
        Bundle bundle11;
        Bundle bundle12;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (interfaceC1453760npDCreateStartLiveFragment = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createStartLiveFragment()) == null) {
            return;
        }
        interfaceC1453760npDCreateStartLiveFragment.LLLLLZIL(this);
        interfaceC1453760npDCreateStartLiveFragment.L2(new StartLivePageListener(this));
        interfaceC1453760npDCreateStartLiveFragment.U1(new C637680Ot1(this));
        Fragment fragment = interfaceC1453760npDCreateStartLiveFragment.getFragment();
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.yyr, fragment, "NewStartLiveFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Bundle bundle13 = new Bundle();
        Bundle arguments = getArguments();
        if (arguments == null || (bundle12 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string = bundle12.getString("shoot_way")) == null) {
            string = "direct_shoot";
        }
        bundle13.putString("shoot_way", string);
        String str = "";
        if (C1559805wv.LIZ.getValue().booleanValue()) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (bundle11 = arguments2.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string4 = bundle11.getString("record_page_enter_from")) == null) {
                string4 = "";
            }
            bundle13.putString("record_page_enter_from", string4);
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (bundle10 = arguments3.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string5 = bundle10.getString("video_id")) == null) {
                string5 = "";
            }
            bundle13.putString("video_id", string5);
            Bundle arguments4 = getArguments();
            if (arguments4 == null || (bundle9 = arguments4.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string6 = bundle9.getString("request_id")) == null) {
                string6 = "";
            }
            bundle13.putString("request_id", string6);
            Bundle arguments5 = getArguments();
            if (arguments5 == null || (bundle8 = arguments5.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string7 = bundle8.getString("challenge")) == null) {
                string7 = "";
            }
            bundle13.putString("challenge", string7);
            Bundle arguments6 = getArguments();
            if (arguments6 == null || (bundle7 = arguments6.getBundle(MiPushMessage.KEY_EXTRA)) == null || (intArray = bundle7.getIntArray("surface_location")) == null) {
                intArray = new int[0];
            }
            bundle13.putIntArray("surface_location", intArray);
            bundle13.putBoolean("direct_enter_activity", this.x);
            Bundle arguments7 = getArguments();
            if (arguments7 == null || (bundle6 = arguments7.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string8 = bundle6.getString("camera_shoot_mode_info")) == null) {
                string8 = "";
            }
            bundle13.putString("camera_shoot_mode_info", string8);
        }
        Bundle arguments8 = getArguments();
        if (arguments8 != null && (bundle5 = arguments8.getBundle(MiPushMessage.KEY_EXTRA)) != null && (string3 = bundle5.getString("extra_live_source_params")) != null) {
            str = string3;
        }
        bundle13.putString("sourceParams", str);
        bundle13.putInt("preview_strategy", 0);
        bundle13.putBoolean("extra_start_live_all_in_one", this.w);
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (bundle4 = arguments9.getBundle(MiPushMessage.KEY_EXTRA)) == null || (string2 = bundle4.getString("extra_live_from_type")) == null) {
            string2 = "default";
        }
        bundle13.putString("extra_live_from_type", string2);
        Bundle arguments10 = getArguments();
        if (arguments10 != null && (bundle3 = arguments10.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            z2 = bundle3.getBoolean("extra_only_live_type");
        } else {
            z2 = true;
        }
        bundle13.putBoolean("extra_only_live_type", z2);
        bundle13.putBoolean("extra_restart_full_page", z);
        bundle13.putBoolean("use_back_icon", false);
        Bundle arguments11 = getArguments();
        if (arguments11 != null && (bundle2 = arguments11.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            j = bundle2.getLong("start_record_time");
        } else {
            j = 0;
        }
        bundle13.putLong("start_record_time", j);
        Bundle arguments12 = getArguments();
        if (arguments12 != null && (bundle = arguments12.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            jCurrentTimeMillis = bundle.getLong("duration");
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        bundle13.putLong("duration", jCurrentTimeMillis);
        interfaceC1453760npDCreateStartLiveFragment.setBundle(bundle13);
        interfaceC1453760npDCreateStartLiveFragment.LLJ();
        this.d = interfaceC1453760npDCreateStartLiveFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v43, types: [T, java.lang.Object] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        int i;
        StreamUrlExtra streamUrlExtra;
        StreamUrl streamUrl;
        String pushSdkParams;
        AnchorData anchorData;
        String frameScale;
        long roomId;
        ViewGroup viewGroup;
        LiveMode liveMode;
        View view;
        Bundle bundle2;
        boolean z2;
        Pair<Integer, Integer> pair;
        StreamUrlExtra streamUrlExtra2;
        super.onActivityCreated(bundle);
        this.q = WidgetFrameworkOptHelper.LJFF();
        AnchorMainPostOptUtils.setAnchor(true);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsAnchor(true);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsLive(true);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("create_live");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startTimerMonitor(hashCode());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startOpenLiveMonitor(UGCMonitor.TYPE_VIDEO);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onEnterRoom(null);
        if (C0ZN1.LIZ.getValue().booleanValue()) {
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("live_first_duration", null);
            C1454020npd c1454020npd = C1454020npd.LIZ;
            long jLIZ = c1454020npd.getValue().LIZ();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            ((InterfaceC918970Zue) C1631590sS2.LIZLLL(jLIZ, timeUnit).take(1L).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS115S0100000_28((Function1) AFLambdaS388S0000000_30.get$arr$(269), 9));
            ((InterfaceC918970Zue) C1631590sS2.LIZLLL(c1454020npd.getValue().LIZIZ(), timeUnit).take(1L).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS115S0100000_28((Function1) AFLambdaS388S0000000_30.get$arr$(270), 9));
        }
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).onEnterRoom(getContext());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Bundle arguments = getArguments();
        if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            z = bundle2.getBoolean("extra_start_live_optimization", false);
            this.G = bundle2.getBoolean("extra_start_live_room_ready_intent", false);
            ?? string = bundle2.getString("extra_start_live_sdk_params", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = string;
            if (this.w && string.length() == 0) {
                ?? LIZ = this.B.LIZ();
                Intrinsics.checkNotNullExpressionValue(LIZ, "getValue(...)");
                objectRef.element = LIZ;
            }
            this.A = bundle2.getBoolean("extra_start_live_multi_process_restart", false);
            StreamUrlExtra streamUrlExtra3 = new StreamUrlExtra();
            streamUrlExtra3.setWidth(bundle2.getInt("extra_start_live_stream_width", 0));
            streamUrlExtra3.setHeight(bundle2.getInt("extra_start_live_stream_height", 0));
            this.v = streamUrlExtra3;
            Serializable serializable = bundle2.getSerializable("extra_start_live_landscape_ratio");
            if ((serializable instanceof Pair) && (pair = (Pair) serializable) != null && (streamUrlExtra2 = this.v) != null) {
                streamUrlExtra2.setRatio(pair);
            }
            if (bundle2.getBoolean("extra_start_live_rebuild") && C1447960nfr.LIZ.getValue().booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.u = z2;
        } else {
            z = false;
        }
        if (this.A) {
            N = true;
            if (ServiceManager.getService(IBroadcastService.class) != null) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).createStartLiveFragment();
            }
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.setIsAnchor(true);
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.setIsMultiProcess(1);
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager3 != null) {
                iPerformanceManager3.monitorPerformance("create_live_preview");
            }
            IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
            if (iHostCommerceServiceLive != null) {
                iHostCommerceServiceLive.callInjection();
            }
            IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
            if (iHostLiveAd != null) {
                iHostLiveAd.callInjectMessage();
            }
            IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
            if (iHostLiveLocalLife != null) {
                iHostLiveLocalLife.callInjectMessage();
            }
        } else {
            if (N) {
                i = 2;
            } else {
                i = 0;
            }
            IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager4 != null) {
                iPerformanceManager4.setIsMultiProcess(i);
            }
        }
        if (this.u) {
            this.w = false;
            this.G = false;
            ((InterfaceC918970Zue) ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).fetchContinueRoomWithPb().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 1055), 9), new AConsumerS115S0100000_28((Function1) AFLambdaS369S0000000_15.get$arr$(118), 9));
        } else if (z && this.j == null && !this.G && (this.w || !StringUtils.isEmpty((String) objectRef.element))) {
            ALogger.i("StartLiveAllInOne", "start with no room.");
            StreamUrlExtra streamUrlExtra4 = this.v;
            if (streamUrlExtra4 != null && !StringUtils.isEmpty((String) objectRef.element) && ((liveMode = this.p) == null || liveMode == LiveMode.VIDEO)) {
                BV(streamUrlExtra4, (String) objectRef.element, "init_with_sdk_params");
            }
            if (this.w) {
                this.z = true;
                IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
                if (iRoomService != null) {
                    iRoomService.setLiveCurType(3);
                }
                CV(false);
                if (this.d != null && this.x && C1559805wv.LIZ.getValue().booleanValue() && (viewGroup = this.s) != null) {
                    viewGroup.setVisibility(4);
                }
            }
            this.l = true;
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1448520ngl.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS503S0200000_30(this, (LiveBroadcastShellFragment) objectRef, (Ref.ObjectRef<String>) 124), 9), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 3), 9));
        } else {
            this.G = true;
            if (AnchorPerformanceConfig.open()) {
                this.j = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                IPerformanceManager iPerformanceManager5 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager5 != null) {
                    Room room = this.j;
                    if (room != null) {
                        roomId = room.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    iPerformanceManager5.startMkStallMonitorForAnchor(roomId, this.w);
                }
            }
            Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            this.j = currentRoom;
            if (currentRoom != null && (streamUrlExtra = currentRoom.getStreamUrlExtra()) != null) {
                Room room2 = this.j;
                if (room2 != null && (anchorData = room2.anchorData) != null && (frameScale = anchorData.getFrameScale()) != null) {
                    streamUrlExtra.setRatio(vV(frameScale));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("frameScale:");
                    sb.append(frameScale);
                    ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
                }
                Room room3 = this.j;
                if (room3 != null && (streamUrl = room3.getStreamUrl()) != null && (pushSdkParams = streamUrl.getPushSdkParams()) != null) {
                    BV(streamUrlExtra, pushSdkParams, LiveAudienceAvatarConfig.DEFAULT);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        new C280640AsV(activity);
        C1454360nqB c1454360nqBLIZ = C275130Ajc.LIZ();
        if (c1454360nqBLIZ != null) {
            this.C = c1454360nqBLIZ;
            c1454360nqBLIZ.LIZ(getActivity());
        }
        if (C273420Agr.LIZ.getValue().booleanValue() && (view = getView()) != null) {
            C1614630s0g.LIZ(view.getRootView());
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        FragmentActivity activity;
        String str;
        Class<?> cls;
        String str2;
        Bundle bundle2;
        FragmentActivity activity2;
        IHostVerify iHostVerify;
        Bundle bundle3;
        boolean z2;
        Bundle bundle4;
        super.onCreate(bundle);
        this.f6261t = System.currentTimeMillis();
        C1479200oUF.LIZ.startRecord("inter_load_total");
        PerformanceTestSettingKey<Integer> performanceTestSettingKey = PerformanceTestSettings.TEST_SCREEN_BRIGHTNESS;
        if (performanceTestSettingKey.getValue().intValue() > 0) {
            float fFloatValue = performanceTestSettingKey.getValue().floatValue() / 100.0f;
            if (getActivity() != null) {
                FragmentActivity activity3 = getActivity();
                Intrinsics.checkNotNull(activity3);
                if (activity3.getWindow() != null) {
                    FragmentActivity activity4 = getActivity();
                    Intrinsics.checkNotNull(activity4);
                    WindowManager.LayoutParams attributes = activity4.getWindow().getAttributes();
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    attributes.screenBrightness = fFloatValue;
                    FragmentActivity activity5 = getActivity();
                    Intrinsics.checkNotNull(activity5);
                    activity5.getWindow().setAttributes(attributes);
                }
            }
        }
        if (C672700QKb.LIZ().booleanValue()) {
            Bundle arguments = getArguments();
            if (arguments != null && (bundle4 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
                z2 = bundle4.getBoolean("extra_start_live_all_in_one", false);
            } else {
                z2 = false;
            }
            this.w = z2;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (bundle3 = arguments2.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            z = bundle3.getBoolean("direct_enter_activity", false);
        } else {
            z = false;
        }
        this.x = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start All in one = ");
        sb.append(this.w);
        ALogger.i("StartLiveAllInOne", StringBuilderCache.release(sb));
        if (!this.w) {
            FragmentActivity activity6 = getActivity();
            if (activity6 != null) {
                C672690QKa.LIZ(activity6);
            }
        } else if (C672700QKb.LIZIZ().booleanValue() && (activity = getActivity()) != null) {
            C672690QKa.LIZ(activity);
        }
        if (this.w && (iHostVerify = (IHostVerify) ServiceManager.getService(IHostVerify.class)) != null) {
            iHostVerify.safeRegisterOnCreate(this, this);
        }
        C279640Aqt.LIZIZ(this);
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        Boolean boolValueOf = null;
        if (!NewStartLiveFragmentConfig.LIZ(null) && !this.w) {
            NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_LIVE_BROADCAST_ACTIVITY_CREATE);
        } else {
            Pair[] pairArr = new Pair[3];
            if (this.w) {
                str = "single_page";
            } else {
                str = "take_page";
            }
            pairArr[0] = TuplesKt.to("start_live_page_mode", str);
            FragmentActivity activity7 = getActivity();
            if (activity7 != null) {
                cls = activity7.getClass();
            } else {
                cls = null;
            }
            if (Intrinsics.areEqual(cls, ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(5))) {
                str2 = "stream_reuse";
            } else {
                str2 = "none";
            }
            pairArr[1] = TuplesKt.to("special_mode", str2);
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (bundle2 = arguments3.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
                boolValueOf = Boolean.valueOf(bundle2.getBoolean("extra_live_restored", false));
            }
            pairArr[2] = TuplesKt.to("live_page_restore", String.valueOf(boolValueOf));
            NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_LIVE_BROADCAST_ACTIVITY_CREATE, MapsKt__MapsKt.mapOf(pairArr));
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1303540juv.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 4), 9), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(99), 9));
        if (C062V.LIZ.getValue().booleanValue()) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C631090OiO.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 1056), 9), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(100), 9));
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && this.x) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1528305rq.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 1057), 9), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(101), 9));
        }
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZLLL = true;
        LiveBroadcastLifecycleMonitor.LIZ();
        C936490aMu.LIZ();
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHELL_FRAGMENT_CREATE);
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ) {
            long j = c1454060nph.getValue().LIZLLL;
            if (j > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("delay release: ");
                sb2.append(j);
                ALogger.i("【StartLive】", StringBuilderCache.release(sb2));
                this.f6260m.postDelayed(this.E, j);
            } else {
                this.E.run();
            }
        }
        if (C1554005vz.LIZ.getValue().booleanValue() && (activity2 = getActivity()) != null) {
            RoomCreateStatusHelper roomCreateStatusHelper = (RoomCreateStatusHelper) ViewModelProviders.of(activity2).get(RoomCreateStatusHelper.class);
            roomCreateStatusHelper.Zk1();
            this.D = roomCreateStatusHelper;
        }
    }

    public final void EV(String str, String str2) {
        StreamUrlExtra streamUrlExtra;
        LiveMode liveMode = this.p;
        if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA || liveMode == null) {
            FragmentManager fragmentManager = getFragmentManager();
            if ((fragmentManager == null || fragmentManager.findFragmentByTag("IBroadcastStreamFragment") == null) && (streamUrlExtra = this.v) != null) {
                BV(streamUrlExtra, str, str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01be  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C0QK2
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oz4);
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void BV(StreamUrlExtra streamUrlExtra, String str, String str2) {
        String string;
        boolean z;
        String string2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBroadcastStreamFragment: ");
        sb.append(str2);
        sb.append(" , room = ");
        Room room = this.j;
        if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "none";
        }
        sb.append(string);
        ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
        this.H = false;
        this.f6259J = false;
        this.K = false;
        this.L = false;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment");
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            z = true;
        } else {
            z = false;
        }
        if (C1408450me8.LIZ.getValue().booleanValue()) {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            FragmentManager supportFragmentManager2 = activity2.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag2 = supportFragmentManager2.findFragmentByTag("IBroadcastCoreFragment");
            if (fragmentFindFragmentByTag2 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction();
                fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag2);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            this.f = null;
            Fragment fragmentFindFragmentByTag3 = supportFragmentManager2.findFragmentByTag(C04QX.LLILZ);
            if (fragmentFindFragmentByTag3 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction3 = supportFragmentManager2.beginTransaction();
                fragmentTransactionBeginTransaction3.remove(fragmentFindFragmentByTag3);
                fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
            }
            this.g = null;
        }
        LiveMode liveMode = this.p;
        if (liveMode == null) {
            liveMode = LiveMode.VIDEO;
        }
        Fragment fragmentCreateBroadcastStreamFragment = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createBroadcastStreamFragment(this, liveMode, streamUrlExtra, str);
        if (fragmentCreateBroadcastStreamFragment instanceof InterfaceC1450170njQ) {
            this.e = (InterfaceC1450170njQ) fragmentCreateBroadcastStreamFragment;
        }
        FragmentTransaction fragmentTransactionBeginTransaction4 = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction4.add(R.id.y_n, fragmentCreateBroadcastStreamFragment, "IBroadcastStreamFragment");
        fragmentTransactionBeginTransaction4.commitAllowingStateLoss();
        this.F = true;
        Room room2 = this.j;
        if (room2 == null || (string2 = Long.valueOf(room2.getId()).toString()) == null) {
            string2 = "";
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_SHOW_BROADCAST_STREAM_FRAGMENT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c944660aa5LIZJ.LJIIIIZZ(str3, "remove_old");
        c944660aa5LIZJ.LJIIIIZZ(str2, "from");
        c944660aa5LIZJ.LJIIIIZZ(string2, "room_id");
        c944660aa5LIZJ.LJIIIIZZ(liveMode.name(), "live_mode");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @Override // X.C0QK2
    public final void e2(Bundle bundle, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        DataCenter dataCenter;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        Bundle bundle2;
        Bundle arguments;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn12;
        DataCenter dataCenter2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn13;
        DataCenter dataCenter3 = null;
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
        if (i == 112) {
            if (C1433410nIO.LIZ.getValue().booleanValue()) {
                C04YG c04yg = RoomContext.R9;
                InterfaceC1453740npB interfaceC1453740npB = this.f;
                if (interfaceC1453740npB != null) {
                    dataCenter3 = interfaceC1453740npB.getDataCenter();
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter3, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702306eoFn13 = roomContextLIZLLL.Fn1()) != null) {
                    interfaceC1702306eoFn13.LIZLLL(Boolean.TRUE);
                }
                InterfaceC1453740npB interfaceC1453740npB2 = this.f;
                if (interfaceC1453740npB2 != null && (dataCenter2 = interfaceC1453740npB2.getDataCenter()) != null) {
                    dataCenter2.lambda$put$1("key_live_broadcast_hot_restart_state", 3);
                    return;
                }
                return;
            }
        } else if (i == 113) {
            C04YG c04yg2 = RoomContext.R9;
            InterfaceC1453740npB interfaceC1453740npB3 = this.f;
            if (interfaceC1453740npB3 != null) {
                dataCenter3 = interfaceC1453740npB3.getDataCenter();
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg2, dataCenter3, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1702306eoFn1 = roomContextLIZLLL2.Fn1()) != null) {
                interfaceC1702306eoFn1.LIZLLL(Boolean.TRUE);
            }
            InterfaceC1453740npB interfaceC1453740npB4 = this.f;
            if (interfaceC1453740npB4 != null && (dataCenter = interfaceC1453740npB4.getDataCenter()) != null) {
                dataCenter.lambda$put$1("key_vip_broadcast_restart_state", 6);
                return;
            }
            return;
        }
        InterfaceC1454110npm interfaceC1454110npm = this.h;
        if (interfaceC1454110npm == null || (bundle2 = interfaceC1454110npm.getArguments()) == null) {
            bundle2 = new Bundle();
        }
        if (this.h == null) {
            ALogger.d("LiveBroadcastFunctionBridge", "room close new LiveBroadcastEndFragment");
            InterfaceC1454110npm interfaceC1454110npmCreateLiveBroadcastEndFragment = ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).createLiveBroadcastEndFragment();
            this.h = interfaceC1454110npmCreateLiveBroadcastEndFragment;
            if (interfaceC1454110npmCreateLiveBroadcastEndFragment != null) {
                interfaceC1454110npmCreateLiveBroadcastEndFragment.setArguments(bundle2);
            }
        }
        InterfaceC1454110npm interfaceC1454110npm2 = this.h;
        if (interfaceC1454110npm2 != null) {
            arguments = interfaceC1454110npm2.getArguments();
        } else {
            arguments = null;
        }
        if (!Intrinsics.areEqual(bundle2, arguments)) {
            ALogger.e("LiveBroadcastFunctionBridge", "fragment args bundle set, and still get null");
        }
        bundle2.putString("live_end_banned_url", str);
        bundle2.putCharSequence("live_end_banned_title", charSequence);
        bundle2.putCharSequence("live_end_banned_reason", charSequence2);
        bundle2.putCharSequence("live_end_banned_content", charSequence3);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        InterfaceC1454110npm interfaceC1454110npm3 = this.h;
        if (interfaceC1454110npm3 != null) {
            InterfaceC1453740npB interfaceC1453740npB5 = this.f;
            if (interfaceC1453740npB5 != null) {
                interfaceC1453740npB5.jd();
            }
            ((C1450030njC) interfaceC1454110npm3).BV(getActivity(), this.j);
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hp1).setVisibility(0);
        if (supportFragmentManager.findFragmentById(R.id.hp1) == null) {
            try {
                Field declaredField = supportFragmentManager.getClass().getDeclaredField("mAdded");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(supportFragmentManager);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<androidx.fragment.app.Fragment>");
                Iterator it = ((ArrayList) obj).iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (((Fragment) next) instanceof InterfaceC1454110npm) {
                        ALogger.e("LiveBroadcastFunctionBridge", "multiple LiveBroadcastEndFragment found.");
                        return;
                    }
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv30", "slivenddi", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.bro.liv30", "slivenddi", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.bro.liv30", "slivenddi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveBroadcastFunctionBridge", "showLiveEndDialog:" + e3);
            }
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Fragment fragment = (Fragment) this.h;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.add(R.id.hp1, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv30", "slivenddi", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveBroadcastFunctionBridgeadd LiveBroadcastEndFragment", th.toString());
            }
        }
        C04YG c04yg3 = RoomContext.R9;
        InterfaceC1453740npB interfaceC1453740npB6 = this.f;
        if (interfaceC1453740npB6 != null) {
            dataCenter3 = interfaceC1453740npB6.getDataCenter();
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg3, dataCenter3, 0L, 2);
        if (roomContextLIZLLL3 != null && (interfaceC1702306eoFn12 = roomContextLIZLLL3.Fn1()) != null) {
            interfaceC1702306eoFn12.LIZLLL(Boolean.TRUE);
        }
    }
}
