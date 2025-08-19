package com.bytedance.android.livesdk.chatroom.broadcast;

import X.AbstractC1554105w0;
import X.C04N0;
import X.C04QX;
import X.C04YA;
import X.C04YG;
import X.C0QK2;
import X.C1414480mnr;
import X.C1437850nPY;
import X.C1445560nbz;
import X.C1445580nc1;
import X.C1450030njC;
import X.C1454060nph;
import X.C1454360nqB;
import X.C1566205xx;
import X.C1569205yR;
import X.C1569305yS;
import X.C1621630sBy;
import X.C187O;
import X.C275130Ajc;
import X.C289910BHu;
import X.C631930Ojk;
import X.C633440OmB;
import X.C672700QKb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450020njB;
import X.InterfaceC1450170njQ;
import X.InterfaceC1452270nmo;
import X.InterfaceC1453740npB;
import X.InterfaceC1453780npF;
import X.InterfaceC1454110npm;
import X.InterfaceC1702306eo;
import X.InterfaceC1935207bH;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC819210Vy8;
import X.RunnableC1453940npV;
import Y.AObjectS142S0100000_2;
import Y.AObserverS260S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.interactivity.api.utils.MessageStyleFormatter;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveBgBroadcastShellFragment extends C04YA implements C0QK2, InterfaceC819210Vy8 {
    public static boolean q;
    public View c;
    public InterfaceC1453740npB d;
    public C04QX e;
    public Room f;
    public boolean h;
    public C1454360nqB k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6258m;
    public boolean o;
    public int g = -1;
    public final String j = "saved_instance_state";
    public long n = -1;
    public final RunnableC1453940npV p = RunnableC1453940npV.a;

    @Override // X.C0QK2
    public final InterfaceC1450170njQ Fe() {
        return null;
    }

    @Override // X.C0QK2
    public final void LJJIIZI(int i) {
    }

    @Override // X.C0QK2
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C0QK2
    public final void LJJJJIZL(int i) {
    }

    @Override // X.C0QK2
    public final boolean LLJILJIL() {
        return false;
    }

    @Override // X.C0QK2
    public final boolean LLJILLL() {
        return false;
    }

    @Override // X.C0QK2
    public final boolean LLJJ() {
        return true;
    }

    @Override // X.C0QK2
    public final void LLJJIJI() {
    }

    @Override // X.C0QK2
    public final boolean Vt() {
        return false;
    }

    @Override // X.InterfaceC819210Vy8
    public final void finish() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/LiveBgBroadcastShellFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBgBroadcastShellFragment";
    }

    @Override // X.C0QK2
    public final void notifyStreamReady() {
    }

    @Override // X.C0QK2
    public final void onLiveStreamPushKbps(float f) {
    }

    @Override // X.C0QK2
    public final boolean ti() {
        return false;
    }

    @Override // X.C0QK2
    public final InterfaceC639450Ovs vG() {
        return null;
    }

    @Override // X.C0QK4
    public final HSImageView y0() {
        return null;
    }

    @Override // X.C0QK2
    public final void onSurfaceRenderReady() {
        C04QX c04qx = this.e;
        if (c04qx != null) {
            c04qx.onSurfaceRenderReady();
        }
    }

    public final boolean uV() {
        if (C1414480mnr.LIZ.getValue().booleanValue() && this.l) {
            return true;
        }
        return false;
    }

    @Override // X.C0QK2
    public final void stopLive() {
        C04QX c04qx = this.e;
        if (c04qx != null) {
            c04qx.stopLive();
        }
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
    }

    @Override // X.C0QK2
    public final void hideInteractionFragment() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        C04QX c04qx = this.e;
        if (c04qx == null) {
            return;
        }
        try {
            c04qx.hideFloatFragment();
            C04QX c04qx2 = this.e;
            if (c04qx2 != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(c04qx2.self());
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv50", "hiint8fr", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveBgBroadcastShellFragment", "SaveInstance hideInteractionFragment:" + e);
        }
        this.e = null;
        C187O.LIZJ().LIZIZ();
        ALogger.i("LiveBgBroadcastShellFragment", "SaveInstance hideInteractionFragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    @Override // X.InterfaceC819210Vy8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBackPressed() {
        /*
            r8 = this;
            boolean r0 = r8.uV()
            r7 = 0
            if (r0 == 0) goto L8
            return r7
        L8:
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            java.util.List r1 = r0.getFragments()
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        L20:
            boolean r0 = r2.hasNext()
            r4 = 1
            if (r0 == 0) goto L3a
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            boolean r0 = r1 instanceof X.InterfaceC1129004Mz
            if (r0 == 0) goto L20
            X.04Mz r1 = (X.InterfaceC1129004Mz) r1
            boolean r0 = r1.onBackPressed()
            if (r0 == 0) goto L20
            return r4
        L3a:
            X.0nPY r0 = X.C1437850nPY.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0nPZ r0 = (X.C1437860nPZ) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lad
            boolean r0 = r8.o
            r3 = 0
            if (r0 != 0) goto L92
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            X.0npB r0 = r8.d
            if (r0 == 0) goto Lae
            com.bytedance.ies.sdk.widgets.DataCenter r5 = r0.getDataCenter()
        L57:
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r2 = X.C04YG.LIZLLL(r6, r5, r1, r0)
            if (r2 == 0) goto Lad
            android.os.Bundle r1 = r8.getArguments()
            if (r1 == 0) goto Lad
            java.lang.String r0 = "extra"
            android.os.Bundle r1 = r1.getBundle(r0)
            if (r1 == 0) goto Lad
            java.lang.String r0 = "extra_start_live_restart"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r4) goto Lad
            X.06eo r0 = r2.Fn1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lad
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto Lad
            boolean r0 = r0.isTaskRoot()
            if (r0 != r4) goto Lad
        L92:
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto La0
            java.lang.String r3 = r0.getPackageName()
        La0:
            android.content.Intent r1 = com.ss.android.common.util.ToolUtils.getLaunchIntentForPackage(r1, r3)
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto Lad
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r0, r1)
        Lad:
            return r7
        Lae:
            r5 = r3
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.LiveBgBroadcastShellFragment.onBackPressed():boolean");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        long roomId;
        IPerformanceManager iPerformanceManager;
        IHostApp iHostApp;
        Bundle arguments;
        Bundle bundle;
        InterfaceC1452270nmo interfaceC1452270nmoLIZ;
        super.onDestroy();
        if (C633440OmB.LIZ.getValue().booleanValue() && (arguments = getArguments()) != null && (bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            long j = bundle.getLong("extra_live_start_session_code", 0L);
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
            if (interfaceC1450020njB != null && (interfaceC1452270nmoLIZ = interfaceC1450020njB.LIZ(j)) != null) {
                interfaceC1452270nmoLIZ.stop("BgShell");
            }
        }
        if (C672700QKb.LIZIZ().booleanValue() && (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) != null) {
            iHostApp.setStartLivePageSize2Camera(0);
        }
        if (uV()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance LiveBgBroadcastShellFragment:");
            sb.append(hashCode());
            sb.append("onDestroy isSaveInstanceOptimize");
            ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SaveInstance LiveBgBroadcastShellFragment:");
        sb2.append(hashCode());
        sb2.append("onDestroy ");
        ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb2));
        AnchorMainPostOptUtils.clear();
        Disposable disposable = this.f6258m;
        if (disposable != null) {
            disposable.dispose();
        }
        C1454360nqB c1454360nqB = this.k;
        if (c1454360nqB != null) {
            c1454360nqB.LIZIZ();
        }
        if (this.o && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.setIsMultiProcess(2);
        }
        if (AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null) {
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            Room room = this.f;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            iPerformanceManager2.stopMkStallMonitorAnchor(roomId, "", "", "destroy");
        }
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_DESTROY, "LiveBgBroadcastShellFragment");
        WidgetFrameworkOptHelper.LJI(this.g);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsLive(false);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("stream");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).stopTimerMonitor(hashCode());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onExitRoom();
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).release(hashCode());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setPushStreamInfo(-1.0d, -1.0d, -1.0d);
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).onExitRoom();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.clear();
        }
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ && c1454060nph.getValue().LIZLLL > 0) {
            ALogger.i("【StartLive】", "removeCallbacks");
            View view = this.c;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.p);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vV() {
        LiveMode streamType;
        Bundle bundle;
        Bundle bundle2;
        IPerformanceManager iPerformanceManager;
        long roomId;
        AnchorMainPostOptUtils.setAnchor(true);
        this.g = WidgetFrameworkOptHelper.LJFF();
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsAnchor(true);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsLive(true);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("create_live");
        C1445560nbz c1445560nbz = C1445580nc1.LIZ;
        int i = 0;
        if (C1445580nc1.LIZ.LIZJ()) {
            Task.callInBackground(new Callable() { // from class: X.0PLs
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startOpenLiveMonitor("game");
                    return Unit.INSTANCE;
                }
            });
        } else {
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startOpenLiveMonitor("game");
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startTimerMonitor(hashCode());
        View view = null;
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onEnterRoom(null);
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).onEnterRoom(getContext());
        this.f = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
        Room room = this.f;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        iPerformanceManager2.setStreamType(streamType);
        if (AnchorPerformanceConfig.open() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            Room room2 = this.f;
            if (room2 != null) {
                roomId = room2.getRoomId();
            } else {
                roomId = 0;
            }
            iPerformanceManager.startMkStallMonitorForAnchor(roomId, false);
        }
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
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA);
        } else {
            bundle = null;
        }
        Fragment fragmentCreateBgBroadcastFragment = iBroadcastService.createBgBroadcastFragment(this, bundle);
        if (fragmentCreateBgBroadcastFragment instanceof InterfaceC1453740npB) {
            this.d = (InterfaceC1453740npB) fragmentCreateBgBroadcastFragment;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (bundle2 = arguments2.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            this.o = bundle2.getBoolean("extra_start_live_multi_process_restart", false);
        }
        if (this.o) {
            q = true;
            if (ServiceManager.getService(IBroadcastService.class) != null) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).createStartLiveFragment();
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager3 != null) {
                iPerformanceManager3.setIsAnchor(true);
            }
            IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager4 != null) {
                iPerformanceManager4.setIsMultiProcess(1);
            }
            IPerformanceManager iPerformanceManager5 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager5 != null) {
                iPerformanceManager5.monitorPerformance("create_live_preview");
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
            if (q) {
                i = 2;
            }
            IPerformanceManager iPerformanceManager6 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager6 != null) {
                iPerformanceManager6.setIsMultiProcess(i);
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction2.add(R.id.e82, fragmentCreateBgBroadcastFragment, "IBroadcastCoreFragment");
        fragmentTransactionBeginTransaction2.commit();
        C1454360nqB c1454360nqBLIZ = C275130Ajc.LIZ();
        if (c1454360nqBLIZ != null) {
            this.k = c1454360nqBLIZ;
            c1454360nqBLIZ.LIZ(getActivity());
        }
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ) {
            long j = c1454060nph.getValue().LIZLLL;
            if (j > 0) {
                ALogger.i("【StartLive】", "delay release: " + j);
                View view2 = this.c;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                } else {
                    view = view2;
                }
                TimonTransmit.android_view_View_postDelayed(view, this.p, j);
                return;
            }
            this.p.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.0npR] */
    @Override // X.C0QK2
    public final void m0() {
        Bundle bundle;
        Room value;
        RoomContext dataContext;
        DataCenter dataCenter;
        RoomExtra roomExtra;
        InterfaceC1453740npB interfaceC1453740npB;
        DataCenter dataCenter2;
        RoomExtra roomExtra2;
        RoomContext dataContext2;
        DataCenter dataCenter3;
        RoomContext dataContext3;
        InterfaceC639450Ovs liveStream;
        InterfaceC316240CLb interfaceC316240CLbB3;
        long roomId;
        RoomContext dataContext4;
        InterfaceC1162204Zt<Room> room;
        DataCenter dataCenter4;
        InterfaceC1453740npB interfaceC1453740npB2 = this.d;
        if (interfaceC1453740npB2 != null && (dataCenter4 = interfaceC1453740npB2.getDataCenter()) != null) {
            dataCenter4.observe("cmd_widget_loaded_v2", new AObserverS260S0100000_30(this, 8));
        }
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHOW_INTERACTION_START);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = C04QX.LLILZ;
        if (supportFragmentManager.findFragmentByTag(str) != null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && activity2.isFinishing()) {
            return;
        }
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        CoreLinkTrace.LJIIIIZZ(liveMode, "game_broadcast_core_trace_start_show_interaction");
        final C04QX c04qxLIZ = null;
        AbstractC1554105w0 abstractC1554105w0Aq = null;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA);
        } else {
            bundle = null;
        }
        InterfaceC1453740npB interfaceC1453740npB3 = this.d;
        if (interfaceC1453740npB3 != null && (dataContext4 = interfaceC1453740npB3.getDataContext()) != null && (room = dataContext4.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.f = value;
        if (AnchorPerformanceConfig.open()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bundle != null) {
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", jCurrentTimeMillis);
            }
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                Room room2 = this.f;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                iPerformanceManager.onInitRoomStart(roomId, String.valueOf(jCurrentTimeMillis - this.n));
            }
        }
        InterfaceC1453740npB interfaceC1453740npB4 = this.d;
        if (interfaceC1453740npB4 == null || (dataContext = interfaceC1453740npB4.getDataContext()) == null || (dataCenter = interfaceC1453740npB4.getDataCenter()) == null) {
            return;
        }
        dataContext.isAnchor().LIZLLL(Boolean.TRUE);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RoomContextInitHelper.LIZIZ(contextRequireContext, dataContext, dataCenter);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            IService service = ServiceManager.getService(IHostGameCP.class);
            Intrinsics.checkNotNull(service);
            InterfaceC1935207bH value2 = dataContext.mo1().getValue();
            Intrinsics.checkNotNull(value2);
            Object objLLLL = ((IHostGameCP) service).LLLL(value2);
            if (objLLLL instanceof C04N0) {
                dataContext.ho1().LIZJ(new ALambdaS861S0100000_30(objLLLL, 651));
            }
        }
        if (!PerformanceTestSettings.TEST_DISABLE_INTERACTION.getValue().booleanValue()) {
            Room room3 = this.f;
            if (room3 != null) {
                InterfaceC1453740npB interfaceC1453740npB5 = this.d;
                if (interfaceC1453740npB5 != null && (dataCenter3 = interfaceC1453740npB5.getDataCenter()) != null) {
                    InterfaceC1453740npB interfaceC1453740npB6 = this.d;
                    if (interfaceC1453740npB6 != null && (dataContext3 = interfaceC1453740npB6.getDataContext()) != null) {
                        InterfaceC1453740npB interfaceC1453740npB7 = this.d;
                        if (interfaceC1453740npB7 != null) {
                            liveStream = interfaceC1453740npB7.getLiveStream();
                        } else {
                            liveStream = null;
                        }
                        InterfaceC1453740npB interfaceC1453740npB8 = this.d;
                        if (interfaceC1453740npB8 != null) {
                            interfaceC316240CLbB3 = interfaceC1453740npB8.B3();
                        } else {
                            interfaceC316240CLbB3 = null;
                        }
                        InterfaceC1453740npB interfaceC1453740npB9 = this.d;
                        if (interfaceC1453740npB9 != null) {
                            abstractC1554105w0Aq = interfaceC1453740npB9.aq();
                        }
                        boolean z = room3.isScreenshot;
                        if (!z) {
                            if (!z) {
                                liveMode = LiveMode.THIRD_PARTY;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        c04qxLIZ = C1569205yR.LIZ(false, new C1569305yS(dataCenter3, dataContext3, room3, liveMode, liveStream, interfaceC316240CLbB3, abstractC1554105w0Aq));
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
        this.e = c04qxLIZ;
        if (c04qxLIZ != null) {
            c04qxLIZ.setArguments(bundle);
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setIsAnchor(true);
            InterfaceC1453740npB interfaceC1453740npB10 = this.d;
            if (interfaceC1453740npB10 != null && (dataContext2 = interfaceC1453740npB10.getDataContext()) != null) {
                dataContext2.LJJJJZI().setValue(Boolean.valueOf(c04qxLIZ.isPortraitView()));
            }
            InterfaceC1453740npB interfaceC1453740npB11 = this.d;
            if (interfaceC1453740npB11 != 0) {
                interfaceC1453740npB11.jf(new Runnable() { // from class: X.0npR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC639450Ovs liveStream2;
                        InterfaceC316240CLb interfaceC316240CLbB32;
                        ALogger.i("LiveBgBroadcastFunctionBridge", "setOnLiveVideoClientUpdateListener");
                        C04QX c04qx = c04qxLIZ;
                        InterfaceC1453740npB interfaceC1453740npB12 = this.d;
                        InterfaceC316240CLb interfaceC316240CLbB33 = null;
                        if (interfaceC1453740npB12 != null && (interfaceC316240CLbB32 = interfaceC1453740npB12.B3()) != null) {
                            liveStream2 = interfaceC316240CLbB32.getLiveStream();
                        } else {
                            liveStream2 = null;
                        }
                        c04qx.setLiveStream(liveStream2);
                        C04QX c04qx2 = c04qxLIZ;
                        InterfaceC1453740npB interfaceC1453740npB13 = this.d;
                        if (interfaceC1453740npB13 != null) {
                            interfaceC316240CLbB33 = interfaceC1453740npB13.B3();
                        }
                        c04qx2.setLiveVideoClientFactory(interfaceC316240CLbB33);
                        c04qxLIZ.loadLiveStreamData();
                    }
                });
            }
            InterfaceC1453740npB interfaceC1453740npB12 = this.d;
            if (interfaceC1453740npB12 != null) {
                interfaceC1453740npB12.EO();
            }
            try {
                if (!C631930Ojk.LIZ.getValue().booleanValue() && Build.VERSION.SDK_INT <= 29) {
                    c04qxLIZ.showNow(supportFragmentManager, str);
                } else {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.add(R.id.l30, c04qxLIZ.self(), str);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv50", "sint8fr", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showInteractionFragment ");
                sb.append(e);
                ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb));
            }
            c04qxLIZ.postOnViewModulePrepared(new Runnable() { // from class: X.0npU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1453740npB interfaceC1453740npB13 = this.a.d;
                    if (interfaceC1453740npB13 != null) {
                        interfaceC1453740npB13.v4(null, null);
                    }
                }
            });
            Lazy lazy = MessageStyleFormatter.LIZ;
            ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(this.f);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
        Boolean boolLIZ = pluginProperty.LIZ();
        Room room4 = this.f;
        if (room4 != null && (roomExtra2 = room4.extra) != null && !roomExtra2.getRealTimeReplayEnable() && boolLIZ.booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f83));
        }
        Room room5 = this.f;
        if (room5 != null && (roomExtra = room5.extra) != null && roomExtra.getRealTimeReplayEnable() && boolLIZ.booleanValue() && (interfaceC1453740npB = this.d) != null && (dataCenter2 = interfaceC1453740npB.getDataCenter()) != null) {
            dataCenter2.observe("data_link_state", new AObjectS142S0100000_2(this, 16));
        }
    }

    @Override // X.C0QK2
    public final void switchRecordEnable(boolean z) {
        C04QX c04qx = this.e;
        if (c04qx != null) {
            c04qx.switchRecordEnable(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.j, true);
    }

    @Override // X.InterfaceC819210Vy8
    public final Bundle Fn(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (uV()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveInstance LiveBgBroadcastShellFragment:");
            sb.append(hashCode());
            sb.append(" onActivityCreated isSaveInstanceOptimize");
            ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb));
            return;
        }
        if (!Room.isValid(((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SaveInstance LiveBgBroadcastShellFragment:");
            sb2.append(hashCode());
            sb2.append(" onActivityCreated Room is not valid ");
            ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SaveInstance LiveBgBroadcastShellFragment:");
        sb3.append(hashCode());
        sb3.append(" onActivityCreated ");
        ALogger.i("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb3));
        vV();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0144  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.LiveBgBroadcastShellFragment.onCreate(android.os.Bundle):void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        InterfaceC1452270nmo interfaceC1452270nmoLIZ;
        InterfaceC1453780npF inLiveInstance;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            if (C633440OmB.LIZ.getValue().booleanValue()) {
                long j = bundle2.getLong("extra_live_start_session_code", 0L);
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                scopeManager.getClass();
                InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
                if (interfaceC1450020njB != null && (interfaceC1452270nmoLIZ = interfaceC1450020njB.LIZ(j)) != null && (inLiveInstance = interfaceC1452270nmoLIZ.getInLiveInstance()) != null) {
                    inLiveInstance.stop("BgShell");
                }
            }
            if ((bundle2.getBoolean("extra_start_live_restart") && C1437850nPY.LIZ.getValue().LIZ()) || new SettingKey<Boolean>() { // from class: X.081D
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.setIsRestartBroadcast(true);
                }
                if (bundle2.getBoolean("extra_start_live_restart_finish_other")) {
                    List<Activity> allActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllActivity();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("allActivity:");
                    sb.append(allActivity);
                    ALogger.d("LiveBgBroadcastShellFragment", StringBuilderCache.release(sb));
                    for (Activity activity : allActivity) {
                        if (!activity.isFinishing() && !Intrinsics.areEqual(activity, getContext())) {
                            activity.finish();
                        }
                    }
                }
                if (bundle2.getBoolean("extra_start_live_multi_process_restart")) {
                    ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).killChildProcess(getContext());
                }
            }
        }
    }

    @Override // X.C0QK2
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        C04QX c04qx = this.e;
        if (c04qx != null) {
            c04qx.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3836, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0QK2
    public final void e2(Bundle bundle, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        DataCenter dataCenter;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn12;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn13;
        DataCenter dataCenter2 = null;
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
        if (C1437850nPY.LIZ.getValue().LIZ()) {
            if (i != 112) {
                if (i == 114) {
                    C04YG c04yg = RoomContext.R9;
                    InterfaceC1453740npB interfaceC1453740npB = this.d;
                    if (interfaceC1453740npB != null) {
                        dataCenter2 = interfaceC1453740npB.getDataCenter();
                    }
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter2, 0L, 2);
                    if (roomContextLIZLLL != null && (interfaceC1702306eoFn13 = roomContextLIZLLL.Fn1()) != null) {
                        interfaceC1702306eoFn13.LIZLLL(Boolean.TRUE);
                        return;
                    }
                    return;
                }
            } else {
                C04YG c04yg2 = RoomContext.R9;
                InterfaceC1453740npB interfaceC1453740npB2 = this.d;
                if (interfaceC1453740npB2 != null) {
                    dataCenter2 = interfaceC1453740npB2.getDataCenter();
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg2, dataCenter2, 0L, 2);
                if (roomContextLIZLLL2 != null && (interfaceC1702306eoFn12 = roomContextLIZLLL2.Fn1()) != null) {
                    interfaceC1702306eoFn12.LIZLLL(Boolean.TRUE);
                }
                InterfaceC1453740npB interfaceC1453740npB3 = this.d;
                if (interfaceC1453740npB3 != null && (dataCenter = interfaceC1453740npB3.getDataCenter()) != null) {
                    dataCenter.lambda$put$1("key_live_broadcast_hot_restart_state", 3);
                    return;
                }
                return;
            }
        }
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            View view = this.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hp1);
            if (viewGroup.getChildCount() > 0) {
                return;
            }
            viewGroup.setVisibility(0);
            InterfaceC1454110npm interfaceC1454110npmCreateLiveBroadcastEndFragment = ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).createLiveBroadcastEndFragment();
            interfaceC1454110npmCreateLiveBroadcastEndFragment.setArguments(bundle);
            ((C1450030njC) interfaceC1454110npmCreateLiveBroadcastEndFragment).BV(getActivity(), this.f);
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            FragmentTransaction fragmentTransactionBeginTransaction = activity2.getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            C04QX c04qx = this.e;
            if (c04qx != null && c04qx.isAdded()) {
                fragmentTransactionBeginTransaction.remove(c04qx.self());
            }
            this.e = null;
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            FragmentManager supportFragmentManager = activity3.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.liv50", "slivenddi", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.bro.liv50", "slivenddi", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.bro.liv50", "slivenddi", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showLiveEndDialog:");
                    sb.append(e3);
                    ALogger.e("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
                }
                try {
                    CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_show_end_fragment");
                    Intrinsics.checkNotNull(interfaceC1454110npmCreateLiveBroadcastEndFragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    fragmentTransactionBeginTransaction.add(R.id.hp1, (Fragment) interfaceC1454110npmCreateLiveBroadcastEndFragment, "live_end");
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv50", "slivenddi", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("LiveBgBroadcastFunctionBridgeadd LiveBroadcastEndFragment", th.toString());
                }
            }
            C04YG c04yg3 = RoomContext.R9;
            InterfaceC1453740npB interfaceC1453740npB4 = this.d;
            if (interfaceC1453740npB4 != null) {
                dataCenter2 = interfaceC1453740npB4.getDataCenter();
            }
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg3, dataCenter2, 0L, 2);
            if (roomContextLIZLLL3 == null || (interfaceC1702306eoFn1 = roomContextLIZLLL3.Fn1()) == null) {
                return;
            }
            interfaceC1702306eoFn1.LIZLLL(Boolean.TRUE);
        }
    }
}
