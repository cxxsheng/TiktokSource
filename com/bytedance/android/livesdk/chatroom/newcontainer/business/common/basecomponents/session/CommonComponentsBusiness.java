package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.basecomponents.session;

import X.AnonymousClass0681;
import X.C04Q7;
import X.C04QA;
import X.C04TA;
import X.C04TB;
import X.C0BC0;
import X.C0H23;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271520Adn;
import X.C272300Af3;
import X.C272570AfU;
import X.C272580AfV;
import X.C272600AfX;
import X.C272620AfZ;
import X.C272630Afa;
import X.C273060AgH;
import X.InterfaceC273690AhI;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CommonComponentsBusiness extends C04Q7<C273060AgH> {
    public C0H23 b;
    public C1161304Zk c;
    public final C272620AfZ d = new AnonymousClass0681() { // from class: X.0AfZ
        @Override // X.AnonymousClass0681
        public final void onChange(ILiveRecordService.RecordStatus status) {
            boolean z;
            Intrinsics.checkNotNullParameter(status, "status");
            C1161304Zk c1161304Zk = this.a.c;
            if (c1161304Zk != null) {
                InterfaceC272500AfN interfaceC272500AfN = (InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class);
                if (status != ILiveRecordService.RecordStatus.RECORDING) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC272500AfN.EK0(z);
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C273060AgH();
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        context.LIZJ(InterfaceC273690AhI.class, new C272580AfV());
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C0H23(context.LJIIJJI);
        ArrayList arrayList = new ArrayList();
        C0BC0<C1161304Zk, C273060AgH> c0bc0 = new C0BC0<C1161304Zk, C273060AgH>() { // from class: X.0AfM
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "PerformanceMonitorInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                IPerformanceManager iPerformanceManager;
                LifecycleOwner lifecycleOwner;
                C1161304Zk c1161304ZkLJI = LJI();
                if (c1161304ZkLJI != null) {
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null) {
                        iFeatureService.onLiveRoomFragmentCreate(c1161304ZkLJI.LJIILJJIL);
                    }
                    IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager2 != null) {
                        iPerformanceManager2.startLoadStallMonitor(c1161304ZkLJI.LIZLLL);
                    }
                    IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager3 != null) {
                        iPerformanceManager3.startMkStallMonitor(c1161304ZkLJI.LIZLLL);
                    }
                    Object obj = c1161304ZkLJI.LJIILIIL;
                    if (obj != null) {
                        C1132004Od c1132004Od = C1132004Od.LIZ;
                        LifecycleOwner lifecycleOwner2 = null;
                        if (obj instanceof LifecycleOwner) {
                            lifecycleOwner = (LifecycleOwner) obj;
                        } else {
                            lifecycleOwner = null;
                        }
                        c1132004Od.getClass();
                        lifecycleOwner.getLifecycle();
                        Object obj2 = c1161304ZkLJI.LJIILIIL;
                        if (obj2 instanceof LifecycleOwner) {
                            lifecycleOwner2 = (LifecycleOwner) obj2;
                        }
                        c1132004Od.getClass();
                        lifecycleOwner2.getLifecycle();
                    }
                }
                if (AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.setIsAnchor(false);
                }
                HashMap map = new HashMap();
                map.put("page_name", "live room pager");
                LiveTraceLogger.inst().LIZIZ("ttlive_page", map);
            }
        };
        ?? r0 = this.a;
        if (r0 != 0) {
            c0bc0.LJFF = r0;
        }
        arrayList.add(c0bc0);
        final C272620AfZ c272620AfZ = this.d;
        arrayList.add(new C271520Adn(c272620AfZ) { // from class: X.0AeT
            public final AnonymousClass0681 LJI;

            @Override // X.C271520Adn, X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SessionBaseComponentsTask";
            }

            @Override // X.C271520Adn, X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.C271520Adn, X.InterfaceC2270431Dn4
            public final void run() {
                super.run();
                Fragment fragment = LJI().LJIIL;
                if (fragment != null) {
                    LiveInnerTabGuideManager.Companion.LIZIZ(fragment, ((C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJJIIJZLJL);
                }
                C04O4.LIZLLL("onCreate", true);
                C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this.LJI);
                ALogger.d("SessionBaseComponentsTask", "init SessionBaseComponentsTask");
            }

            {
                Intrinsics.checkNotNullParameter(c272620AfZ, "listener");
                this.LJI = c272620AfZ;
            }
        });
        arrayList.add(new C272300Af3());
        arrayList.add(new C272600AfX());
        arrayList.add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.0Ae5
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SessionFeedBaseComponentsTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                Fragment fragment = LJI().LJIIL;
                if (fragment != null) {
                    C183P.LIZLLL("LiveFeedBackManager", C183P.LIZIZ(fragment, null).LIZ(FeedbackManager.class));
                    C279640Aqt.LIZIZ(fragment);
                    InterfaceC1117404In interfaceC1117404In = ((C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJJIIJZLJL;
                    if (interfaceC1117404In != null) {
                        C20804016Mh c20804016Mh = (C20804016Mh) C183P.LIZIZ(fragment, null).LIZ(C20804016Mh.class);
                        c20804016Mh.getClass();
                        c20804016Mh.j = interfaceC1117404In;
                        C183Q.LIZ("LiveAntiAddictionManager", c20804016Mh);
                    }
                    C20804016Mh c20804016MhLIZ = C273960Ahj.LIZ();
                    if (c20804016MhLIZ != null) {
                        c20804016MhLIZ.bl1(fragment);
                    }
                }
            }
        });
        arrayList.add(new C04TB(false));
        arrayList.add(new C272570AfU());
        arrayList.add(new C272630Afa(this.b));
        arrayList.add(new C04TA());
        arrayList.add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.0Af7
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "TabPreLoadApiTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                IHostFeed iHostFeed;
                if (TabRequestOptHelper.canRequestTabForEnterRoom() && (iHostFeed = (IHostFeed) ServiceManager.getService(IHostFeed.class)) != null) {
                    iHostFeed.requestTabApi();
                }
                TabRequestOptHelper.hasEnteredRoomForSession = true;
            }
        });
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LIZLLL(C1161304Zk context, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerScrollLifecycle != null) {
            C04QA.LJ(containerScrollLifecycle, new ALambdaS280S0300000_6(c1128804Mx, this, context, 4));
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS531S0200000_6(this, context, 41));
            C04QA.LJIIIZ(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(223));
            C04QA.LJIIIIZZ(containerLifecycle, new ALambdaS837S0100000_6(context, 186));
            C04QA.LJII(containerLifecycle, new ALambdaS531S0200000_6(context, this, 42));
            C04QA.LIZ(containerLifecycle, new ALambdaS280S0300000_6(this, (CommonComponentsBusiness) context, (C1161304Zk) arrayList, (List<C0BC0<C1161304Zk, ?>>) 5));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS280S0300000_6(this, (CommonComponentsBusiness) context, (C1161304Zk) arrayList, (List<C0BC0<C1161304Zk, ?>>) 6));
        }
        return arrayList;
    }
}
