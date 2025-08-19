package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.service.InteractionFragmentService;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.service.StreamFragmentManagerService;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0np1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453640np1 implements ModuleManifest, ServiceFactory {
    public static final C1453640np1 LIZIZ = new C1453640np1();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1453590now.class, Collections.singleton(InterfaceC1453070no6.class), this, 0), new ServiceDescriptor(C1453840npL.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(C1453600nox.class, SetsKt__SetsKt.emptySet(), this, 2), new ServiceDescriptor(C1453630np0.class, Collections.singleton(InterfaceC1449930nj2.class), this, 3), new ServiceDescriptor(C1453810npI.class, Collections.singleton(InterfaceC1454090npk.class), this, 4), new ServiceDescriptor(C1453850npM.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(C1453920npT.class, Collections.singleton(InterfaceC1450700nkH.class), this, 6), new ServiceDescriptor(C1453690np6.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(InteractionFragmentService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1452980nnx.class, InterfaceC1454100npl.class}), this, 8), new ServiceDescriptor(C1453610noy.class, SetsKt__SetsKt.emptySet(), this, 9), new ServiceDescriptor(C1453660np3.class, SetsKt__SetsKt.emptySet(), this, 10), new ServiceDescriptor(StreamFragmentManagerService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1450170njQ.class, InterfaceC1454080npj.class}), this, 11), new ServiceDescriptor(C1453620noz.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1453990npa.class, InterfaceC1454200npv.class}), this, 12)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(BroadcastInLiveInstanceScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, BroadcastInLiveInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6], serviceDescriptorArr[7], serviceDescriptorArr[8], serviceDescriptorArr[9], serviceDescriptorArr[10], serviceDescriptorArr[11], serviceDescriptorArr[12]});
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C1453590now(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "inst")).getInLiveInstance(), (C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomStatusService"), (C1453620noz) C17W8.LIZJ(context, C1453620noz.class, "pusherFragmentService"));
            case 1:
                return new C1453840npL(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "inLiveInstance")).getInLiveInstance());
            case 2:
                final C1453840npL c1453840npL = (C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService");
                final C1453630np0 c1453630np0 = (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomStatusService");
                return new C07VH(c1453840npL, c1453630np0) { // from class: X.0nox
                    public final C1453840npL a;
                    public final C1453630np0 b;
                    public int c;
                    public final CompositeDisposable d;

                    @Override // X.C07VH
                    public final void onStart() {
                        LiveMode liveMode;
                        C1453160noF c1453160noFLIZIZ;
                        C1453840npL c1453840npL2 = this.a;
                        if (c1453840npL2 != null && (c1453160noFLIZIZ = c1453840npL2.LIZIZ()) != null) {
                            liveMode = c1453160noFLIZIZ.LJIIIZ;
                        } else {
                            liveMode = null;
                        }
                        NewBroadcastMonitor.LJIILJJIL(liveMode);
                        AnchorMainPostOptUtils.setAnchor(true);
                        this.c = WidgetFrameworkOptHelper.LJFF();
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
                            RxUtilKt.LIZIZ(C1631590sS2.LIZLLL(jLIZ, timeUnit).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(271), 460)), this.d);
                            RxUtilKt.LIZIZ(C1631590sS2.LIZLLL(c1454020npd.getValue().LIZIZ(), timeUnit).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(272), 460)), this.d);
                        }
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
                        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_DESTROY, "shell_fragment");
                        WidgetFrameworkOptHelper.LJI(this.c);
                        AnchorMainPostOptUtils.clear();
                        Room room = this.b.d;
                        if (room != null && AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null) {
                            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).stopMkStallMonitorAnchor(room.getRoomId(), "", "", "destroy");
                        }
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
                        LiveMode liveMode = this.b.getLiveMode();
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
                        if (liveMode == null) {
                            liveMode = LiveMode.VIDEO;
                        }
                        iBroadcastService.resetHeap(liveMode, this.a.a.getActivity());
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1453840npL, "envInitService");
                        Intrinsics.checkNotNullParameter(c1453630np0, "roomStatusService");
                        this.a = c1453840npL;
                        this.b = c1453630np0;
                        this.c = -1;
                        this.d = new CompositeDisposable();
                    }
                };
            case 3:
                return new C1453630np0((C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "env"), (C1453810npI) C17W8.LIZJ(context, C1453810npI.class, "roomDispatcher"), ((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "instance")).getInLiveInstance());
            case 4:
                return new C1453810npI(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "inst")).getInLiveInstance(), (C1453850npM) C17W8.LIZJ(context, C1453850npM.class, "shellStateDispatcher"));
            case 5:
                return new C1453850npM();
            case 6:
                return new C1453920npT(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "instance")).getInLiveInstance());
            case 7:
                return new C1453690np6((C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomServiceRoomStatusService"));
            case 8:
                return new InteractionFragmentService((C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), ((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "liveInst")).getInLiveInstance(), (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomStatusService"), (C1453810npI) C17W8.LIZJ(context, C1453810npI.class, "roomDispatcher"), (StreamFragmentManagerService) C17W8.LIZJ(context, StreamFragmentManagerService.class, "streamFragmentService"), (C1453620noz) C17W8.LIZJ(context, C1453620noz.class, "pushFragmentService"));
            case 9:
                return new C1453610noy(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "instance")).getInLiveInstance(), (C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomStatusService"), (StreamFragmentManagerService) C17W8.LIZJ(context, StreamFragmentManagerService.class, "streamFragmentManagerService"));
            case 10:
                return new C1453660np3(((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "instance")).getInLiveInstance(), (C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "env"));
            case 11:
                return new StreamFragmentManagerService((C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomService"), (C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), ((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "instance")).getInLiveInstance());
            case 12:
                return new C1453620noz((C1453840npL) C17W8.LIZJ(context, C1453840npL.class, "envInitService"), ((BroadcastInLiveInstanceScope) C17W8.LIZJ(context, BroadcastInLiveInstanceScope.class, "inst")).getInLiveInstance(), (InterfaceC1450170njQ) C17W8.LIZJ(context, InterfaceC1450170njQ.class, "streamFragmentManagerService"), (C1453630np0) C17W8.LIZJ(context, C1453630np0.class, "roomService"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
