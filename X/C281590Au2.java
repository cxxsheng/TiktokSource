package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.distribution.ORIENTATION;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Au2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281590Au2 implements InterfaceC2398871Iok {
    public final C282550Ava LIZ;
    public final AbsSessionEngine LIZIZ;
    public final String LIZJ;
    public final C281620Au5 LIZLLL;
    public FragmentManager LJ;
    public Bundle LJFF;
    public String LJI;
    public String LJII;
    public InterfaceC282570Avc LJIIIIZZ;
    public final C776450URc LJIIIZ;
    public InterfaceC281650Au8 LJIIJ;
    public C309280Bxb LJIIJJI;
    public Handler LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public C273160AgR LJIILLIIL;
    public final C282560Avb LJIIZILJ;

    @Override // X.InterfaceC2398871Iok
    public final void LIZ() {
        ALogger.i(this.LIZJ, "RoomStateFlowAction---ResumeLive");
        RxBus.LIZJ().LIZ(new LiveEvent(33));
    }

    @Override // X.InterfaceC2398871Iok
    public final void LJ() {
        ALogger.i(this.LIZJ, "RoomStateFlowAction---PartExitLive Start");
        C04JT c04jtLIZJ = this.LIZIZ.LIZJ();
        if (c04jtLIZJ != null) {
            c04jtLIZJ.stopRoom("splitStopPart");
        }
        ALogger.i(this.LIZJ, "RoomStateFlowAction---PartExitLive End");
    }

    @Override // X.InterfaceC2398871Iok
    public final void pauseLive() {
        ALogger.i(this.LIZJ, "RoomStateFlowAction---PauseLive");
        RxBus.LIZJ().LIZ(new LiveEvent(32));
    }

    @Override // X.InterfaceC2398871Iok
    public final void LIZJ() {
        ALogger.i(this.LIZJ, "RoomStateFlowAction---FullExitLive Start");
        C04JT c04jtLIZJ = this.LIZIZ.LIZJ();
        if (c04jtLIZJ != null) {
            c04jtLIZJ.stopRoom("splitStopPart");
        }
        C04JT c04jtLIZJ2 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ2 != null) {
            c04jtLIZJ2.stopRoom("splitStopContinue");
        }
        ALogger.i(this.LIZJ, "RoomStateFlowAction---FullExitLive End");
    }

    @Override // X.InterfaceC2398871Iok
    public final void LIZLLL() {
        ALogger.i(this.LIZJ, "RoomStateFlowAction---ContinueExitLive Start");
        Handler handler = this.LJIIL;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        C04JT c04jtLIZJ = this.LIZIZ.LIZJ();
        if (c04jtLIZJ != null) {
            c04jtLIZJ.stopRoom("splitStopContinue");
        }
        ALogger.i(this.LIZJ, "RoomStateFlowAction---ContinueExitLive End");
    }

    @Override // X.InterfaceC2398871Iok
    public final void LJII() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        ALogger.i(this.LIZJ, "RoomStateFlowAction---RemoveContainer Start");
        C281620Au5 c281620Au5 = this.LIZLLL;
        if (c281620Au5 != null) {
            try {
                FragmentManager fragmentManager = this.LJ;
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(c281620Au5);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dis10.stateMachine.RoomStateFlowAction", "removeContainer", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e(this.LIZJ, O.C("RoomStateFlowAction---RemoveContainer, add life fragment error, roomId = ", this.LJI, ", msg = ", e.getMessage()));
            }
        }
        this.LIZIZ.LIZ(ContainerLifecycle.ON_PAUSE, null);
        this.LIZIZ.LIZ(ContainerLifecycle.ON_STOP, null);
        this.LIZIZ.LIZ(ContainerLifecycle.ON_DESTROY, null);
        ALogger.i(this.LIZJ, "RoomStateFlowAction---RemoveContainer End");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Au5] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Avb] */
    public C281590Au2(C282550Ava initParams, AbsSessionEngine engine) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.LIZ = initParams;
        this.LIZIZ = engine;
        this.LIZJ = "LiveDistributionController";
        this.LIZLLL = new C04YA() { // from class: X.0Au5
            @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/bytedance/android/livesdk/chatroom/distribution/lifecycle/LifecycleFragment";
            }

            @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "LifecycleFragment";
            }

            @Override // androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return new View(getContext());
            }
        };
        this.LJIIIZ = initParams.LIZJ;
        this.LJIIZILJ = new C282580Avd() { // from class: X.0Avb
            @Override // X.C282580Avd, X.C04K2
            public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                C282610Avg.LIZ(this, liveRoomHostEvent);
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJI() {
                ALogger.i(this.LIZ.LIZJ, "RoomEventListener---onEndPageShow");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJI();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIIIZZ() {
                ALogger.i(this.LIZ.LIZJ, "RoomEventListener---onFirstFrame");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.onFirstFrame();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIJJI() {
                ALogger.i(this.LIZ.LIZJ, "RoomEventListener---onEndPageExit,");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIJJI();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LIZLLL(boolean z) {
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIILJJIL("media_introduction_view", z);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILLIIL(Boolean bool) {
                ORIENTATION orientation;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    orientation = ORIENTATION.PORTRAIT;
                } else {
                    orientation = ORIENTATION.LANDSCAPE;
                }
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIILIIL(orientation);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILL(long j) {
                String str = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onStartRoom, roomId = ");
                sb.append(j);
                ALogger.i(str, StringBuilderCache.release(sb));
                C281590Au2 c281590Au2 = this.LIZ;
                c281590Au2.LJIILIIL = false;
                c281590Au2.LJI = String.valueOf(j);
                C04JT c04jtLIZJ = this.LIZ.LIZIZ.LIZJ();
                if (c04jtLIZJ != null) {
                    c04jtLIZJ.updateStartTimeForLog(System.currentTimeMillis());
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIZILJ(String str) {
                long jLongValue;
                Long longOrNull;
                String str2 = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onDislikeV2, roomId = ");
                sb.append(str);
                ALogger.i(str2, StringBuilderCache.release(sb));
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    interfaceC282570Avc.LIZ(jLongValue);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIJI(Room room) {
                String idStr;
                Long lValueOf;
                C281590Au2 c281590Au2 = this.LIZ;
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                c281590Au2.LJI = idStr;
                String str = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onEnterRoom, roomId = ");
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.i(str, StringBuilderCache.release(sb));
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIIIZZ(room);
                }
                InterfaceC281650Au8 interfaceC281650Au8 = this.LIZ.LJIIJ;
                if (interfaceC281650Au8 != null) {
                    interfaceC281650Au8.LIZ();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILJJIL(long j, EndReason endReason) {
                String string;
                String str = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onStartExitRoom, roomId = ");
                sb.append(j);
                sb.append(", resaon = ");
                if (endReason != null) {
                    string = endReason.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                ALogger.i(str, StringBuilderCache.release(sb));
                C281590Au2 c281590Au2 = this.LIZ;
                c281590Au2.LJIILJJIL = false;
                c281590Au2.LJIILL = false;
                InterfaceC282570Avc interfaceC282570Avc = c281590Au2.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    String.valueOf(j);
                    interfaceC282570Avc.LIZLLL(C282760Avv.LIZJ(endReason));
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIJ(String str, String str2) {
                String str3 = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onWidgetLoaded, stage = ");
                sb.append(str2);
                sb.append(", roomId = ");
                sb.append(str);
                ALogger.i(str3, StringBuilderCache.release(sb));
                if ("p1".equals(str2)) {
                    C281590Au2 c281590Au2 = this.LIZ;
                    c281590Au2.LJIILL = true;
                    InterfaceC281650Au8 interfaceC281650Au8 = c281590Au2.LJIIJ;
                    if (interfaceC281650Au8 != null) {
                        interfaceC281650Au8.LJIIJ(str2, c281590Au2.LJII);
                    }
                }
                if ("all".equals(str2)) {
                    C281590Au2 c281590Au22 = this.LIZ;
                    c281590Au22.LJIILJJIL = true;
                    InterfaceC282570Avc interfaceC282570Avc = c281590Au22.LJIIIIZZ;
                    if (interfaceC282570Avc != null) {
                        interfaceC282570Avc.LJII(str);
                    }
                    C281590Au2 c281590Au23 = this.LIZ;
                    InterfaceC281650Au8 interfaceC281650Au82 = c281590Au23.LJIIJ;
                    if (interfaceC281650Au82 != null) {
                        interfaceC281650Au82.LJIIJ(str2, c281590Au23.LJII);
                    }
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIJJ(long j, EndReason endReason) {
                String string;
                C309280Bxb c309280Bxb;
                String str = this.LIZ.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RoomEventListener---onRoomExit, roomId = ");
                sb.append(j);
                sb.append(", resaon = ");
                if (endReason != null) {
                    string = endReason.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                ALogger.i(str, StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE) && (c309280Bxb = this.LIZ.LJIIJJI) != null) {
                    c309280Bxb.LIZJ(new C282930AwC(false, String.valueOf(j), endReason));
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIL(boolean z, View view, View view2, View view3) {
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LJIIIIZZ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIL(z, view2, view3);
                }
            }
        };
    }

    @Override // X.InterfaceC2398871Iok
    public final void LIZIZ(EndReason endReason, String str) {
        InterfaceC282570Avc interfaceC282570Avc;
        ExternalRoomExitReason externalRoomExitReasonLIZJ = C282760Avv.LIZJ(endReason);
        C273160AgR c273160AgR = this.LJIILLIIL;
        if (c273160AgR != null) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null) {
                iFeatureService.onLiveRoomFragmentDestroy();
            }
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onModuleStop("stream");
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.onExitRoom();
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager3 != null) {
                iPerformanceManager3.stopTimerMonitor(c273160AgR.LIZLLL);
            }
            IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager4 != null) {
                iPerformanceManager4.release(c273160AgR.LIZLLL);
            }
            int strategy = WidgetFrameworkOptHelper.getStrategy();
            if (strategy != 0) {
                if (strategy != 1) {
                    if (strategy != 2) {
                        if (strategy == 3) {
                            WidgetFrameworkOptHelper.stopFWatchDog();
                        }
                    } else {
                        C274470AiY.LIZIZ();
                    }
                } else {
                    WidgetFrameworkOptHelper.stopFWatchDog();
                }
            } else {
                WidgetFrameworkOptHelper.LJI(-1);
            }
            C273240AgZ.LIZ(70, c273160AgR.LIZJ);
            C21694319oY.LJI().LIZJ(c273160AgR.LIZJ);
        }
        this.LJIILLIIL = null;
        Boolean bool = C275170Ajg.LIZ;
        C277790Anu.LIZIZ().LIZIZ = null;
        C277790Anu.LIZIZ().LIZJ = null;
        if (externalRoomExitReasonLIZJ == ExternalRoomExitReason.LIVE_END) {
            this.LJIILIIL = true;
            InterfaceC281650Au8 interfaceC281650Au8 = this.LJIIJ;
            if (interfaceC281650Au8 != null) {
                interfaceC281650Au8.LIZIZ(this.LJII);
            }
        }
        if (!Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE) && (interfaceC282570Avc = this.LJIIIIZZ) != null) {
            interfaceC282570Avc.LJFF(str, externalRoomExitReasonLIZJ);
        }
    }

    @Override // X.InterfaceC2398871Iok
    public final void LJFF(final C281670AuA enterParams, boolean z) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Activity activity;
        C273160AgR c273160AgR;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomStateFlowAction---BindContainer, roomId = ");
        sb.append(enterParams.LIZLLL);
        ALogger.i(str, StringBuilderCache.release(sb));
        C281620Au5 c281620Au5 = this.LIZLLL;
        if (c281620Au5 != null) {
            try {
                FragmentManager fragmentManager = this.LJ;
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.add(enterParams.LIZJ.getId(), c281620Au5);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dis10.stateMachine.RoomStateFlowAction", "bindContainer", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RoomStateFlowAction---BindContainer, add life fragment error, roomId = ");
                sb2.append(enterParams.LIZLLL);
                sb2.append(", msg = ");
                sb2.append(e.getMessage());
                ALogger.e(str2, StringBuilderCache.release(sb2));
            }
        }
        AbsSessionEngine absSessionEngine = this.LIZIZ;
        Bundle bundle = this.LJFF;
        Context context = enterParams.LIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        absSessionEngine.LIZIZ(bundle, activity, this.LIZLLL, new InterfaceC272730Afk() { // from class: X.0Au3
            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.InterfaceC272730Afk
            public final Fragment lT0() {
                return this.a.LIZLLL;
            }

            @Override // X.InterfaceC272730Afk
            public final View o1() {
                return enterParams.LIZJ;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean Ga1() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isViewValid();
                }
                return false;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean Ra1() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isActive();
                }
                return false;
            }

            @Override // X.InterfaceC272730Afk
            public final int c91() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.hashCode();
                }
                return -1;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean ft() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isActive();
                }
                return false;
            }
        }, C272540AfR.LIZIZ(enterParams.LIZIZ, z));
        if (!z) {
            C273160AgR c273160AgR2 = this.LJIILLIIL;
            if (c273160AgR2 != null) {
                c273160AgR2.LIZIZ();
            }
            C275170Ajg.LIZ();
        }
        this.LIZIZ.LIZ(ContainerLifecycle.ON_CREATE_VIEW, new C04OA(enterParams.LIZJ, null, null));
        this.LIZIZ.LIZ(ContainerLifecycle.ON_ACTIVITY_CREATED, null);
        if (!z && (c273160AgR = this.LJIILLIIL) != null) {
            c273160AgR.LIZ();
        }
        this.LIZIZ.LIZ(ContainerLifecycle.ON_START, null);
        this.LIZIZ.LIZ(ContainerLifecycle.ON_RESUME, null);
    }

    @Override // X.InterfaceC2398871Iok
    public final void LJI(final C281670AuA enterParams, boolean z) {
        Activity activity;
        C078C c078cLLJLIL;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomStateFlowAction---CreateContainer, roomId = ");
        sb.append(enterParams.LIZLLL);
        ALogger.i(str, StringBuilderCache.release(sb));
        this.LJ = enterParams.LIZIZ;
        this.LJI = enterParams.LIZLLL;
        this.LJII = enterParams.LJ;
        C282760Avv.LIZIZ(enterParams.LJFF, this.LIZ.LIZ.getScene());
        Bundle bundleLJI = C271460Adh.LJI(Long.parseLong(enterParams.LIZLLL), enterParams.LJFF);
        bundleLJI.putBoolean("IS_LIVE_EXTERNAL_MODE", true);
        this.LJFF = bundleLJI;
        C273160AgR c273160AgR = new C273160AgR();
        c273160AgR.LIZ = Long.parseLong(enterParams.LIZLLL);
        Context context = enterParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c273160AgR.LIZJ = (Activity) context;
        C281620Au5 c281620Au5 = this.LIZLLL;
        c273160AgR.LIZIZ = c281620Au5;
        c273160AgR.LIZLLL = c281620Au5.hashCode();
        this.LJIILLIIL = c273160AgR;
        AbsSessionEngine absSessionEngine = this.LIZIZ;
        Bundle bundle = this.LJFF;
        Context context2 = enterParams.LIZ;
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        absSessionEngine.LIZLLL(bundle, activity, this.LIZLLL, new InterfaceC272730Afk() { // from class: X.0Au4
            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.InterfaceC272730Afk
            public final Fragment lT0() {
                return this.a.LIZLLL;
            }

            @Override // X.InterfaceC272730Afk
            public final View o1() {
                return enterParams.LIZJ;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean Ga1() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isViewValid();
                }
                return false;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean Ra1() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isActive();
                }
                return false;
            }

            @Override // X.InterfaceC272730Afk
            public final int c91() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.hashCode();
                }
                return -1;
            }

            @Override // X.InterfaceC272730Afk
            public final boolean ft() {
                C281620Au5 c281620Au52 = this.a.LIZLLL;
                if (c281620Au52 != null) {
                    return c281620Au52.isActive();
                }
                return false;
            }
        }, C272540AfR.LIZIZ(enterParams.LIZIZ, z));
        C04JT c04jtLIZJ = this.LIZIZ.LIZJ();
        if (c04jtLIZJ != null) {
            c04jtLIZJ.d7(this.LJIIIZ, this.LJI);
        }
        C04JT c04jtLIZJ2 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ2 != null && (c078cLLJLIL = c04jtLIZJ2.LLJLIL()) != null) {
            c078cLLJLIL.jc(this.LJI);
        }
        C04JT c04jtLIZJ3 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ3 != null) {
            c04jtLIZJ3.nc(this.LJIIZILJ);
        }
        C04JT c04jtLIZJ4 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ4 != null) {
            c04jtLIZJ4.setNestedOutside(true);
        }
        C04JT c04jtLIZJ5 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ5 != null) {
            c04jtLIZJ5.jA(new C04OO() { // from class: X.0Au7
                @Override // X.C04OO
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.C04OO
                public final boolean LIZIZ(long j) {
                    return true;
                }

                @Override // X.C04OO
                public final boolean LIZJ(String str2, boolean z2) {
                    return false;
                }

                @Override // X.C04OO
                public final void exitRoom() {
                }
            });
        }
    }

    @Override // X.InterfaceC2398871Iok
    public final void LJIIIIZZ(C281670AuA enterParams, boolean z) throws NumberFormatException {
        boolean zPreEnterRoomCheck;
        String string;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomStateFlowAction---EnterLive, roomId = ");
        sb.append(enterParams.LIZLLL);
        ALogger.i(str, StringBuilderCache.release(sb));
        this.LJIIIIZZ = enterParams.LJI;
        Context context = enterParams.LIZ;
        long j = Long.parseLong(enterParams.LIZLLL);
        Bundle bundle5 = enterParams.LJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle5, "bundle");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            zPreEnterRoomCheck = iHostBusiness.preEnterRoomCheck(context, j, bundle5);
        } else {
            zPreEnterRoomCheck = true;
        }
        if (!zPreEnterRoomCheck) {
            InterfaceC282570Avc interfaceC282570Avc = this.LJIIIIZZ;
            if (interfaceC282570Avc != null) {
                interfaceC282570Avc.LJFF(enterParams.LIZLLL, ExternalRoomExitReason.ROOM_ERROR);
            }
            C309280Bxb c309280Bxb = this.LJIIJJI;
            if (c309280Bxb != null) {
                c309280Bxb.LIZJ(new C282890Aw8(enterParams.LIZLLL, null));
                return;
            }
            return;
        }
        C281630Au6 c281630Au6 = C281630Au6.LIZ;
        if (c281630Au6.getValue().booleanValue() && (bundle3 = enterParams.LJIIIIZZ) != null && (bundle4 = this.LJFF) != null) {
            bundle4.putAll(bundle3);
        }
        if (z) {
            if (!c281630Au6.getValue().booleanValue() && (bundle = enterParams.LJIIIIZZ) != null && (bundle2 = this.LJFF) != null) {
                bundle2.putAll(bundle);
            }
            C273160AgR c273160AgR = this.LJIILLIIL;
            if (c273160AgR != null) {
                c273160AgR.LIZIZ();
            }
            C275170Ajg.LIZ();
            C273160AgR c273160AgR2 = this.LJIILLIIL;
            if (c273160AgR2 != null) {
                c273160AgR2.LIZ();
            }
        }
        C04JT c04jtLIZJ = this.LIZIZ.LIZJ();
        if (c04jtLIZJ != null) {
            c04jtLIZJ.updateRoomSession(Long.parseLong(enterParams.LIZLLL));
        }
        this.LIZIZ.LJ(ContainerScrollLifecycle.ON_PAGE_SELECTED, new C1128904My((Integer) null, (Integer) 0));
        Bundle bundle6 = this.LJFF;
        String str2 = "click";
        if (bundle6 != null && (string = bundle6.getString("live.intent.extra.ENTER_TYPE", "click")) != null) {
            str2 = string;
        }
        C04JT c04jtLIZJ2 = this.LIZIZ.LIZJ();
        if (c04jtLIZJ2 != null) {
            c04jtLIZJ2.V4(str2, z);
        }
    }
}
