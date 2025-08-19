package X;

import Y.AConsumerS141S0300000_6;
import Y.AConsumerS272S0200000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObserverS239S0100000_6;
import Y.ARunnableS147S0200000_6;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BlockTouchUpdateEvent;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0AeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271800AeF extends C04Q7<C271670Ae2> {
    public C1161304Zk b;
    public C275780Akf d;
    public C271790AeE e;
    public C271560Adr f;
    public C271500Adl g;
    public String i;
    public final LiveUserBehaviorComponent c = new LiveUserBehaviorComponent();
    public boolean h = false;
    public final C279290AqK j = new C279290AqK(new InterfaceC273800AhT() { // from class: X.0Aeg
        @Override // X.InterfaceC273800AhT
        public final void AJ(C279300AqL c279300AqL) {
            InterfaceC272740Afl interfaceC272740Afl = ((C271670Ae2) this.a.a).LIZJ;
            if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC273300Agf)) {
                ((InterfaceC273300Agf) interfaceC272740Afl).LJIILJJIL(c279300AqL);
            }
            C271890AeO c271890AeO = (C271890AeO) this.a.b.LIZIZ("RoomSessionTaskConst_live_room_container_data");
            C271800AeF c271800AeF = this.a;
            C271570Ads.LIZLLL(c271890AeO, (C271670Ae2) c271800AeF.a, c271800AeF.b, true, LoadMoreTrigger.DO_RETRY_LOAD_TRIGGER.getSource());
        }
    });
    public final C272160Aep k = new LiveVerticalViewPager.MoveDistanceCallBack() { // from class: X.0Aep
        @Override // com.bytedance.android.livesdk.widget.LiveVerticalViewPager.MoveDistanceCallBack
        public final void moveDistance(float f, float f2) {
            C271800AeF c271800AeF = this.LIZ;
            if (f2 < 0.0f) {
                ((C271670Ae2) c271800AeF.a).LJJIII.getClass();
                if (C279290AqK.LIZ()) {
                    if ((((C271670Ae2) c271800AeF.a).LIZJ instanceof DrawRoomListProvider) && c271800AeF.b.LJIILL == r2.size() - 1) {
                        ((C271670Ae2) c271800AeF.a).LJJIII.LIZIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            c271800AeF.getClass();
        }
    };
    public final C272400AfD l = new LiveVerticalViewPager.IPageScrollFinishedListener() { // from class: X.0AfD
        @Override // com.bytedance.android.livesdk.widget.LiveVerticalViewPager.IPageScrollFinishedListener
        public final void onScrollFinished(int i) {
            C278370Aoq c278370Aoq;
            C278300Aoj c278300Aoj = ((C271670Ae2) this.LIZ.a).LJJJI;
            if (c278300Aoj != null && c278300Aoj.LIZLLL.LJ() && (c278370Aoq = c278300Aoj.LIZJ) != null) {
                c278370Aoq.LIZLLL();
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C272820Aft f1354m = new InterfaceC277070Amk() { // from class: X.0Aft
        @Override // X.InterfaceC277070Amk
        public final void onChange() {
            this.LIZ.f.IR0();
        }
    };

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomSessionTaskConst_live_room_inner_feed_data";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C271670Ae2();
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk c1161304Zk) {
        this.b = c1161304Zk;
        C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        this.d = new C275780Akf((C271670Ae2) this.a);
        C271670Ae2 c271670Ae2 = (C271670Ae2) this.a;
        this.e = new C271790AeE(c271670Ae2, c271890AeO, c1161304Zk);
        C271560Adr c271560Adr = new C271560Adr(c271670Ae2, c1161304Zk);
        this.f = c271560Adr;
        this.g = new C271500Adl(c271670Ae2, c1161304Zk);
        c271670Ae2.getClass();
        c1161304Zk.LIZJ(InterfaceC272500AfN.class, c271560Adr);
        c1161304Zk.LIZJ(InterfaceC272830Afu.class, this.d);
        c1161304Zk.LIZJ(InterfaceC272860Afx.class, new C273940Ahh(c1161304Zk, (C272640Afb) this.b.LIZIZ("RoomSessionTaskConst_live_room_check_live_data"), (C271670Ae2) this.a));
        c1161304Zk.LIZJ(InterfaceC272850Afw.class, this.g);
        c1161304Zk.LIZJ(InterfaceC273270Agc.class, this.e);
        c1161304Zk.LIZJ(InterfaceC272660Afd.class, new C272320Af5());
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk c1161304Zk) {
        C272640Afb c272640Afb = (C272640Afb) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_check_live_data");
        C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(BlockTouchUpdateEvent.class, new AConsumerS272S0200000_6(c1161304Zk, this, 7));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C276240AlP.class, new AConsumerS94S0100000_6(this, 311));
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).registerInteractStateChangeListener(this.f1354m);
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(ClearScreenEvent.class, new AConsumerS272S0200000_6(c271890AeO, this, 8));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C1530205s9.class, new AConsumerS272S0200000_6(c271890AeO, this, 9));
        if (C278500Ap3.LIZ.getValue().LIZ()) {
            ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C273860AhZ.class, new AConsumerS141S0300000_6(this, c271890AeO, c1161304Zk, 3));
        }
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C1135704Po.class, new AConsumerS141S0300000_6(this, c271890AeO, c1161304Zk, 4));
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C273850AhY.class, new AConsumerS272S0200000_6(c1161304Zk, this, 10));
        ArrayList arrayList = new ArrayList();
        C272650Afc c272650Afc = new C272650Afc(c272640Afb);
        ?? r0 = this.a;
        if (r0 != 0) {
            c272650Afc.LJFF = r0;
        }
        arrayList.add(c272650Afc);
        C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0AeJ
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "MergeDrawerInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
            public final List<String> LIZLLL() {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("RoomSessionTaskConst_CheckLiveRefreshRoomInitTask");
                return arrayList2;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                FragmentActivity fragmentActivity;
                final C271670Ae2 c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                final C1161304Zk c1161304ZkLJI = LJI();
                Activity activity = LJI().LJIIJJI;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                final C279790Ar8 c279790Ar8 = LJ().LJIILL;
                LJ();
                final boolean z = LJ().LJIJI;
                C275840Akl c275840Akl = (C275840Akl) ViewModelProviders.of(fragmentActivity).get(C275840Akl.class);
                c271670Ae2.LIZLLL = c275840Akl;
                c275840Akl.Yk1(fragmentActivity);
                c271670Ae2.LIZLLL.b.observe(fragmentActivity, new AObserverS239S0100000_6(c271670Ae2, 11));
                c271670Ae2.LIZLLL.a.observe(fragmentActivity, new Observer() { // from class: X.0Aei
                    public final /* synthetic */ IOverScrollDecor d = null;

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C275840Akl c275840Akl2;
                        C271670Ae2 c271670Ae22 = c271670Ae2;
                        C1161304Zk c1161304Zk2 = c1161304ZkLJI;
                        C279790Ar8 c279790Ar82 = c279790Ar8;
                        IOverScrollDecor iOverScrollDecor = this.d;
                        boolean z2 = z;
                        Boolean bool = (Boolean) obj;
                        if (c271670Ae22.LIZJ != null && c271670Ae22.LJII != null && c271670Ae22.LJ != null) {
                            if (bool.booleanValue()) {
                                int currentItem = c271670Ae22.LJ.getCurrentItem();
                                if (currentItem >= 0) {
                                    LoadMoreTrigger.MERGE_DRAWER_AUTO_TRIGGER.getSource();
                                    C271570Ads.LIZIZ(c1161304Zk2, c271670Ae22, c279790Ar82, iOverScrollDecor, z2, currentItem);
                                    ((InterfaceC272860Afx) c1161304Zk2.LIZ(InterfaceC272860Afx.class)).WY();
                                    return;
                                }
                                return;
                            }
                            int currentItem2 = c271670Ae22.LJ.getCurrentItem();
                            if (currentItem2 < 0 || (c275840Akl2 = c271670Ae22.LIZLLL) == null || c275840Akl2.c == null) {
                                return;
                            }
                            if (c271670Ae22.LIZJ.LJJIIJ() != null && c271670Ae22.LIZJ.LJJIIJ().size() <= 6) {
                                LoadMoreTrigger.MERGE_DRAWER_AUTO_TRIGGER.getSource();
                                C271570Ads.LIZIZ(c1161304Zk2, c271670Ae22, c279790Ar82, iOverScrollDecor, z2, currentItem2);
                                c271670Ae22.LIZLLL.c.setValue(new C277060Amj(c271670Ae22.LIZJ.LJJIIJ(), currentItem2, true));
                                ((InterfaceC272860Afx) c1161304Zk2.LIZ(InterfaceC272860Afx.class)).WY();
                                return;
                            }
                            c271670Ae22.LIZLLL.c.setValue(new C277060Amj(c271670Ae22.LIZJ.LJJIIJ(), currentItem2, true));
                        }
                    }
                });
                Activity activity2 = LJI().LJIIJJI;
                if (activity2 != null) {
                    c271670Ae2.LJJIIJ = (C04ZS) ViewModelProviders.of((FragmentActivity) activity2).get(C04ZS.class);
                }
            }
        };
        c0bc0.LJFF = c271890AeO;
        arrayList.add(c0bc0);
        return arrayList;
    }

    public void onMediaEvent(C271890AeO c271890AeO, C1530205s9 c1530205s9) {
        C0B2A c0b2a;
        c1530205s9.getClass();
        if (c271890AeO.LJIILIIL != null && (c0b2a = c271890AeO.LJIILJJIL) != null) {
            c0b2a.LJIIIZ(false);
        }
    }

    public void onEvent(C271890AeO c271890AeO, ClearScreenEvent clearScreenEvent) {
        C0B2A c0b2a;
        if (c271890AeO.LJIILIIL != null && (c0b2a = c271890AeO.LJIILJJIL) != null) {
            c0b2a.LJIIIZ(clearScreenEvent.cleared);
        }
        LiveUserBehaviorComponent liveUserBehaviorComponent = this.c;
        if (liveUserBehaviorComponent != null) {
            liveUserBehaviorComponent.onClearScreen(clearScreenEvent.cleared);
        }
    }

    public void onSaveBackRoomInfoEvent(C1161304Zk c1161304Zk, C273850AhY c273850AhY) {
        if (c273850AhY != null && c273850AhY.LIZ) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_click_more_live_to_live_tab_save", true);
            this.g.G6(c1161304Zk.LJIILJJIL, bundle);
        }
        LiveMultiTabHandler.LJIIZILJ(c273850AhY, c1161304Zk.LJIILJJIL);
    }

    public void onBlockTouchUpdateEvent(BlockTouchUpdateEvent blockTouchUpdateEvent, C1161304Zk c1161304Zk) {
        int height;
        if (C06OJ.LIZ.getValue().booleanValue() && blockTouchUpdateEvent != null && ((C271670Ae2) this.a).LJ != null) {
            if (blockTouchUpdateEvent.isBlock()) {
                if (((C271670Ae2) this.a).LJ.getHeight() <= 0) {
                    height = ScreenUtils.getPortraitHeight();
                } else {
                    height = ((C271670Ae2) this.a).LJ.getHeight();
                }
                float f = height;
                ((C271670Ae2) this.a).LJ.setBlockTouchArea((int) (blockTouchUpdateEvent.getTop() * f), (int) (blockTouchUpdateEvent.getBottom() * f));
                return;
            }
            ((C271670Ae2) this.a).LJ.setBlockTouchArea(0, 0);
        }
    }

    public void onRecommendLoadRetryEvent(C1161304Zk c1161304Zk, C271890AeO c271890AeO, C1135704Po c1135704Po) {
        if (c1135704Po == null) {
            return;
        }
        C277830Any.LJII("onRecommendLoadRetryEvent is called.");
        C271570Ads.LIZLLL(c271890AeO, (C271670Ae2) this.a, c1161304Zk, false, LoadMoreTrigger.RECOMMEND_LOAD_RETRY_TRIGGER.getSource());
    }

    /* JADX WARN: Type inference failed for: r0v151, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v248, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v249, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v251, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v252, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v254, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk c1161304Zk, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        IRoom curRoom;
        Integer num;
        C0B2A c0b2a;
        C0B2A c0b2a2;
        boolean z;
        LiveVerticalViewPager liveVerticalViewPager;
        boolean z2;
        LiveVerticalViewPager liveVerticalViewPager2;
        boolean z3;
        int iLJIIIZ;
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle == ContainerLifecycle.ON_ROOM_DATA_CHANGED) {
            TimonTransmit.android_view_View_post(((C271670Ae2) this.a).LJ, new ARunnableS147S0200000_6(c1161304Zk, this, 5));
        }
        if (containerLifecycle == ContainerLifecycle.ON_ACTIVITY_CREATED) {
            if (ServiceManager.getService(IRoomService.class) != null) {
                ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).onRoomFragmentCreate(c1161304Zk.LJIILIIL);
            }
            this.i = c1161304Zk.LJIILJJIL.getString("live.intent.extra.sub_tab_unique_label", "");
            ((C271670Ae2) this.a).LJJJIL = new C275360Ajz();
            C275860Akn c275860Akn = ((C272390AfC) this.b.LIZIZ("RoomSessionTaskConst_live_room_preload_setting_data")).LIZJ;
            if (c275860Akn != null && c275860Akn.LIZ()) {
                ((C271670Ae2) this.a).LJJJI = new C278300Aoj();
                C278300Aoj c278300Aoj = ((C271670Ae2) this.a).LJJJI;
                c278300Aoj.getClass();
                c278300Aoj.LIZIZ = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                c278300Aoj.LIZJ = new C278370Aoq(c278300Aoj.LIZIZ);
            }
            ((C271670Ae2) this.a).LJJIII = this.j;
            if (ServiceManager.getService(IRoomStateService.class) != null) {
                ((IRoomStateService) ServiceManager.getService(IRoomStateService.class)).onEnterRoom(c1161304Zk.LJIILIIL);
            }
            C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
            C279790Ar8.hl1(c1161304Zk.LJIIL);
            if (!c271890AeO.LJIL) {
                C279800Ar9.Zk1(this.b.LJIIL, c1161304Zk.LJIILJJIL, c271890AeO.LJIIZILJ, new C273700AhJ());
            }
            C281230AtS.LLFFF((FragmentActivity) c1161304Zk.LJIIJJI);
            C0BC0<C1161304Zk, C271670Ae2> c0bc0 = new C0BC0<C1161304Zk, C271670Ae2>() { // from class: X.0Aeb
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "RoomSessionTaskConst_session_inner_feed_reset_task";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.BOOT;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    Bundle bundle;
                    C1161304Zk c1161304ZkLJI = LJI();
                    if (c1161304ZkLJI != null) {
                        ((InterfaceC272480AfL) c1161304ZkLJI.LIZ(InterfaceC272480AfL.class)).Vj0();
                    }
                    C271990AeY.LIZ(LJ());
                    C1161304Zk c1161304ZkLJI2 = LJI();
                    if (c1161304ZkLJI2 != null) {
                        bundle = c1161304ZkLJI2.LJIILJJIL;
                    } else {
                        bundle = null;
                    }
                    C278480Ap1.LIZ(bundle);
                }
            };
            ?? r0 = this.a;
            if (r0 != 0) {
                c0bc0.LJFF = r0;
            }
            arrayList.add(c0bc0);
            C0BC0<C1161304Zk, C271670Ae2> c0bc02 = new C0BC0<C1161304Zk, C271670Ae2>() { // from class: X.0Af2
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "SessionInnerFeedInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    C271670Ae2 c271670Ae2LJ = LJ();
                    if (c271670Ae2LJ != null) {
                        c271670Ae2LJ.LJIIJ = new C274130Ai0();
                    }
                }
            };
            ?? r02 = this.a;
            if (r02 != 0) {
                c0bc02.LJFF = r02;
            }
            arrayList.add(c0bc02);
            if (!C271460Adh.LJ()) {
                C271550Adq c271550Adq = new C271550Adq(this.k, this.l, this.c);
                ?? r03 = this.a;
                if (r03 != 0) {
                    c271550Adq.LJFF = r03;
                }
                arrayList.add(c271550Adq);
            } else {
                this.h = true;
            }
            C0BC0<C1161304Zk, C271670Ae2> c0bc03 = new C0BC0<C1161304Zk, C271670Ae2>() { // from class: X.0AeQ
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "InnerFeedHelperInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("RoomSessionTaskConst_session_inner_feed_reset_task");
                    if (!C271460Adh.LJ()) {
                        arrayList2.add("RoomSessionTaskConst_SessionFeedInnerContextInitTask");
                    }
                    return arrayList2;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    LJ().LJIL.LJII(LJI().LJ, LJI().LJFF);
                    if (LJ().LIZJ instanceof DrawRoomListProvider) {
                        LiveInnerFeedHelper liveInnerFeedHelper = LJ().LJIL;
                        DrawRoomListProvider listProvider = (DrawRoomListProvider) LJ().LIZJ;
                        liveInnerFeedHelper.getClass();
                        Intrinsics.checkNotNullParameter(listProvider, "listProvider");
                        liveInnerFeedHelper.LJIIIZ = listProvider;
                    }
                }
            };
            ?? r04 = this.a;
            if (r04 != 0) {
                c0bc03.LJFF = r04;
            }
            arrayList.add(c0bc03);
            C0BC0<C1161304Zk, C271670Ae2> c0bc04 = new C0BC0<C1161304Zk, C271670Ae2>() { // from class: X.0AeH
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "InnerFeedRefreshStrategyInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    if (!C271460Adh.LJ()) {
                        return Collections.singletonList("RoomSessionTaskConst_SessionFeedInnerContextInitTask");
                    }
                    return this.LIZJ;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    C1161304Zk c1161304ZkLJI = LJI();
                    if (!"homepage_follow".equals(c1161304ZkLJI.LJ) && !"drawer_follow".equals(c1161304ZkLJI.LJ) && (LJ().LIZJ instanceof DrawRoomListProvider)) {
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        if (iFeatureService != null && iStrategyService != null && iFeatureService.getFeatureManager() != null) {
                            String str = (String) iStrategyService.getFactor("feed_refresh_eventlist", "", true, true).getValue();
                            int iIntValue = ((Integer) iStrategyService.getFactor("feed_refresh_duration", (String) 30000, false, true).getValue()).intValue();
                            if (str != null) {
                                LJ().LJJIIZI = new C272050Aee(this, str, iIntValue);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(str);
                                iFeatureService.getFeatureManager().LJIIL(str, LJ().LJJIIZI);
                                iFeatureService.getFeatureManager().LJIILLIIL(LJ().LJJIIZI, arrayList2);
                            }
                        }
                    }
                }
            };
            ?? r05 = this.a;
            if (r05 != 0) {
                c0bc04.LJFF = r05;
            }
            arrayList.add(c0bc04);
        }
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            ((C271670Ae2) this.a).LJIL.LJIIIIZZ();
            ((C271670Ae2) this.a).LJIIZILJ = false;
        }
        AbstractC272200Aet liveRoomListProvider = null;
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            ((C271670Ae2) this.a).LJIJJ.LJIIJJI(null);
            Activity activity = c1161304Zk.LJIIJJI;
            if (activity != null && activity.isFinishing()) {
                C271670Ae2 c271670Ae2 = (C271670Ae2) this.a;
                if (c271670Ae2.LIZJ instanceof InterfaceC273830AhW) {
                    int currentItem = c271670Ae2.LJ.getCurrentItem();
                    if (currentItem >= 0 && currentItem < ((C271670Ae2) this.a).LIZJ.size()) {
                        long j = ((C271670Ae2) this.a).LIZJ.LJIIJJI(currentItem).getLong("live.intent.extra.ROOM_ID", 0L);
                        if (j != 0) {
                            ((InterfaceC273830AhW) ((C271670Ae2) this.a).LIZJ).LJIILL(j);
                        }
                    }
                } else if (c271670Ae2.LJIIL == 0 && C274740Aiz.LIZ.getValue().intValue() == 1 && ((C271670Ae2) this.a).LJIIL == 0) {
                    LiveRoomListDataSource liveRoomListDataSource = LiveRoomListDataSource.LIZIZ;
                    if (liveRoomListDataSource != null && liveRoomListDataSource.getLiveRoomListProvider() != null) {
                        liveRoomListProvider = liveRoomListDataSource.getLiveRoomListProvider();
                    }
                    int currentItem2 = ((C271670Ae2) this.a).LJ.getCurrentItem();
                    if (currentItem2 > 0 && currentItem2 < ((C271670Ae2) this.a).LIZJ.size() && liveRoomListProvider != null && (iLJIIIZ = liveRoomListProvider.LJIIIZ(((C271670Ae2) this.a).LIZJ.LJIIJJI(0))) >= 0) {
                        liveRoomListProvider.LJIJJLI(iLJIIIZ, ((C271670Ae2) this.a).LIZJ.LJIJI(currentItem2));
                    }
                }
            }
            int i = C1155604Xf.LIZ;
            ((C271670Ae2) this.a).LJIL.LJ();
            C278020AoH.LJIILL().LJIJ((FragmentActivity) c1161304Zk.LJIIJJI);
            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).onLivePagePause();
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP) {
            InterfaceC272670Afe interfaceC272670Afe = ((C271670Ae2) this.a).LJIIJ;
            if (interfaceC272670Afe != null) {
                interfaceC272670Afe.d();
            }
            C21694319oY.LJI().LIZJ(c1161304Zk.LJIIJJI);
        }
        if (containerLifecycle == ContainerLifecycle.ON_CONFIGURATION_CHANGED) {
            C04JB c04jb = (C04JB) c1128804Mx;
            Configuration configuration = c04jb.LIZ;
            C271890AeO c271890AeO2 = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
            Context contextLJI = c1161304Zk.LJIILIIL;
            if (contextLJI == null && (contextLJI = C1621630sBy.LJI()) == null) {
                if (configuration.orientation == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c271890AeO2.LJIJI = z3;
            } else {
                c271890AeO2.LJIJI = OrientationUtils.LJIIJ(contextLJI, configuration);
            }
            LiveVerticalViewPager liveVerticalViewPager3 = ((C271670Ae2) this.a).LJ;
            if (liveVerticalViewPager3 != null) {
                liveVerticalViewPager3.setIsPortrait(!c271890AeO2.LJIJI);
            }
            ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).IR0();
            C275780Akf c275780Akf = this.d;
            boolean z4 = c271890AeO2.LJIJI;
            C271670Ae2 c271670Ae22 = c275780Akf.b;
            IOverScrollDecor iOverScrollDecor = c271670Ae22.LJIIIZ;
            if (iOverScrollDecor != null) {
                if (z4) {
                    iOverScrollDecor.setRefreshEnable(false);
                } else {
                    if (c271670Ae22.LJIILL && (liveVerticalViewPager2 = c271670Ae22.LJ) != null && liveVerticalViewPager2.getCurrentItem() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iOverScrollDecor.setRefreshEnable(z2);
                }
            }
            C271670Ae2 c271670Ae23 = c275780Akf.b;
            LiveSwipeRefreshLayout liveSwipeRefreshLayout = c271670Ae23.LJI;
            if (liveSwipeRefreshLayout != null) {
                if (z4) {
                    liveSwipeRefreshLayout.setEnabled(false);
                } else {
                    if (c271670Ae23.LJIILLIIL && (liveVerticalViewPager = c271670Ae23.LJ) != null && liveVerticalViewPager.getCurrentItem() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveSwipeRefreshLayout.setEnabled(z);
                }
            }
            if (c271890AeO2.LJIILIIL != null && (c0b2a2 = c271890AeO2.LJIILJJIL) != null) {
                c0b2a2.LJIIIZ(c271890AeO2.LJIJI);
            }
            Activity activity2 = c1161304Zk.LJIIJJI;
            if (activity2 != null && (c0b2a = c271890AeO2.LJIILJJIL) != null) {
                c0b2a.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2), configuration);
            }
            C04K2 c04k2 = c271890AeO2.LJJI;
            if (c04k2 != null) {
                c04k2.onConfigurationChanged(configuration);
            }
            final Configuration configuration2 = c04jb.LIZ;
            C0BC0<C1161304Zk, C271670Ae2> c0bc05 = new C0BC0<C1161304Zk, C271670Ae2>(configuration2) { // from class: X.0AeD
                public final Configuration LJI;

                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "LandScapeSlideContextInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    int i2;
                    OverScrollFooterView overScrollFooterView;
                    C271890AeO c271890AeO3 = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    boolean z5 = true;
                    if (this.LJI.orientation == 2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
                    if (c281190AtOLIZLLL != null) {
                        c281190AtOLIZLLL.e = i2;
                    }
                    if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
                        c271890AeO3.LJIIL = false;
                        if (this.LJI.orientation != 2) {
                            z5 = false;
                        }
                        C271890AeO c271890AeO4 = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
                        InterfaceC273270Agc interfaceC273270Agc = (InterfaceC273270Agc) LJI().LIZ(InterfaceC273270Agc.class);
                        LiveInnerFeedHelper liveInnerFeedHelper = ((C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data")).LJIL;
                        liveInnerFeedHelper.LJFF = z5;
                        if (z5) {
                            QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILIIL);
                            QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILJJIL);
                            if (!c271890AeO4.LJIL) {
                                interfaceC273270Agc.z61();
                            }
                        } else {
                            liveInnerFeedHelper.LJIIIIZZ();
                        }
                        interfaceC273270Agc.Y91();
                    }
                    IOverScrollDecor iOverScrollDecor2 = LJ().LJIIIZ;
                    C274880AjD c274880AjD = C272560AfT.LIZ;
                    if (iOverScrollDecor2 != null) {
                        View footerView = iOverScrollDecor2.getFooterView();
                        if ((footerView instanceof OverScrollFooterView) && (overScrollFooterView = (OverScrollFooterView) footerView) != null) {
                            overScrollFooterView.setLoading(false);
                        }
                    }
                }

                {
                    this.LJI = configuration2;
                }
            };
            ?? r06 = this.a;
            if (r06 != 0) {
                c0bc05.LJFF = r06;
            }
            arrayList.add(c0bc05);
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            InterfaceC272670Afe interfaceC272670Afe2 = ((C271670Ae2) this.a).LJIIJ;
            if (interfaceC272670Afe2 != null) {
                interfaceC272670Afe2.onDestroy();
            }
            ((InterfaceC272480AfL) this.b.LIZ(InterfaceC272480AfL.class)).kO0();
            C275860Akn c275860Akn2 = ((C272390AfC) this.b.LIZIZ("RoomSessionTaskConst_live_room_preload_setting_data")).LIZJ;
            if (c275860Akn2 != null && c275860Akn2.LIZ()) {
                T t2 = this.a;
                C278300Aoj c278300Aoj2 = ((C271670Ae2) t2).LJJJI;
                if (c278300Aoj2 != null) {
                    c278300Aoj2.LIZIZ = null;
                    c278300Aoj2.LIZJ = null;
                    ((C271670Ae2) t2).LJJJI = null;
                }
            }
            C271790AeE c271790AeE = this.e;
            if (c271790AeE != null) {
                c271790AeE.Y91();
            }
            ((IRoomStateService) ServiceManager.getService(IRoomStateService.class)).onExitRoom();
            if (ServiceManager.getService(IRoomService.class) != null) {
                ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).onRoomFragmentDestroy();
            }
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).removeInteractStateChangeListener(this.f1354m);
            if (C271460Adh.LIZLLL((C271670Ae2) this.a, (FragmentActivity) this.b.LJIIJJI)) {
                ((InterfaceC272480AfL) this.b.LIZ(InterfaceC272480AfL.class)).Vj0();
                C271990AeY.LIZ((C271670Ae2) this.a);
                LiveRoomListDataSource.LIZIZ.LIZ = null;
                C278480Ap1.LIZ = null;
            } else {
                final FragmentActivity fragmentActivity = (FragmentActivity) this.b.LJIIJJI;
                if (fragmentActivity != null) {
                    fragmentActivity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0Aea
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (fragmentActivity.isFinishing() && event.equals(Lifecycle.Event.ON_DESTROY)) {
                                C271800AeF c271800AeF = this.b;
                                ((InterfaceC272480AfL) c271800AeF.b.LIZ(InterfaceC272480AfL.class)).Vj0();
                                C271990AeY.LIZ((C271670Ae2) c271800AeF.a);
                                LiveRoomListDataSource.LIZIZ.LIZ = null;
                                C278480Ap1.LIZ = null;
                            }
                        }
                    });
                }
            }
            if (this.h) {
                this.h = false;
            } else {
                InterfaceC275220Ajl currentFragment = this.f.getCurrentFragment();
                if (currentFragment != null) {
                    curRoom = currentFragment.getRealAction().getCurRoom();
                } else {
                    curRoom = null;
                }
                Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                if (currentRoom == null || curRoom == null || currentRoom.getId() == curRoom.getId()) {
                    ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setCurrentRoom(null);
                }
            }
            ((LiveRoomCacheManager) ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomCacheManager()).LIZ();
            T t3 = this.a;
            if (t3 != 0) {
                ((C271670Ae2) t3).LJJIJL.LJIIJ();
                LiveInnerFeedHelper liveInnerFeedHelper = ((C271670Ae2) this.a).LJIL;
                QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILIIL);
                QmiHandler.removeCallbacks2(liveInnerFeedHelper.LJIIJJI, liveInnerFeedHelper.LJIILJJIL);
                LiveInnerFeedHelper liveInnerFeedHelper2 = ((C271670Ae2) this.a).LJIL;
                liveInnerFeedHelper2.getClass();
                IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper2.LIZLLL();
                if (iHostCheckLiveLIZLLL != null) {
                    iHostCheckLiveLIZLLL.unRegisterCallback("inner_draw");
                }
                LiveInnerFeedHelper liveInnerFeedHelper3 = ((C271670Ae2) this.a).LJIL;
                liveInnerFeedHelper3.getClass();
                IHostCheckLive iHostCheckLiveLIZLLL2 = liveInnerFeedHelper3.LIZLLL();
                if (iHostCheckLiveLIZLLL2 != null) {
                    iHostCheckLiveLIZLLL2.LJJII("inner_feed");
                }
                AbstractC272200Aet abstractC272200Aet = ((C271670Ae2) this.a).LIZJ;
                if (abstractC272200Aet instanceof DrawRoomListProvider) {
                    ((DrawRoomListProvider) abstractC272200Aet).LJJLIIIJ();
                }
                T t4 = this.a;
                C271670Ae2 c271670Ae24 = (C271670Ae2) t4;
                c271670Ae24.LJJIJ = false;
                c271670Ae24.LJJIJIIJI = false;
                int i2 = C1155604Xf.LIZ;
                if (t4 != 0) {
                    C275340Ajx c275340Ajx = ((C271670Ae2) t4).LJFF;
                    if (c275340Ajx != null) {
                        c275340Ajx.A = -1;
                        RenderFrameOptManager.LIZ = 0;
                        RenderFrameOptManager.LIZLLL = 0;
                        c275340Ajx.n = false;
                        QmiHandler.removeCallbacks2(c275340Ajx.d.LJIJI, c275340Ajx.B);
                        ((C271670Ae2) this.a).LJFF.j = null;
                    }
                    T t5 = this.a;
                    C277870Ao2 c277870Ao2 = ((C271670Ae2) t5).LJIJJ;
                    if (c277870Ao2 != null) {
                        C277860Ao1 c277860Ao1 = c277870Ao2.LJIILJJIL;
                        c277860Ao1.LJFF = "";
                        c277860Ao1.LIZIZ = "";
                        c277860Ao1.LIZJ = "";
                        c277860Ao1.LIZLLL = "";
                        c277860Ao1.LJ = "";
                    }
                    ((C271670Ae2) t5).LJFF = null;
                }
            }
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (XTabRoomCacheService.LJIILLIIL(this.i)) {
                XTabRoomCacheService xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
                String str = this.i;
                xTabRoomCacheService.getClass();
                InterfaceC279550Aqk interfaceC279550AqkLJIILL = XTabRoomCacheService.LJIILL(str);
                interfaceC279550AqkLJIILL.setDraw(0);
                interfaceC279550AqkLJIILL.setDrawRoomId(0L);
                interfaceC279550AqkLJIILL.LJIIIZ("0");
            } else if (iHostBusiness != null && iHostBusiness.getTabliveUnbindLiveInitOpt()) {
                XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                xTabRoomCacheService2.setDraw(0);
                xTabRoomCacheService2.setDrawRoomId(0L);
                XTabRoomCacheService.LJ = "0";
            } else {
                InterfaceC2267101Dhh xTabRoomCacheService3 = TTLiveService.getLiveService().getXTabRoomCacheService();
                if (xTabRoomCacheService3 != null) {
                    xTabRoomCacheService3.setDraw(0);
                    xTabRoomCacheService3.setDrawRoomId(0L);
                    xTabRoomCacheService3.LJIIIZ("0");
                }
            }
            ((LinkedHashMap) C1143804Sr.LIZ).clear();
            C1143804Sr.LIZIZ = false;
            ((LinkedHashMap) C04WL.LIZ).clear();
            C04WL.LIZIZ = false;
            ((LinkedHashMap) C1141804Rx.LIZ).clear();
            C1141804Rx.LIZIZ = false;
            if (!((C271890AeO) this.b.LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJIIJ || !LiveMultiTabOptConfig.LJI.getValue().LJ()) {
                C187O.LIZJ().LIZIZ();
            }
            if (C461801kD.LIZ.booleanValue()) {
                ((ConcurrentHashMap) C461801kD.LIZIZ).clear();
            }
            ComponentCallbacks2 componentCallbacks2 = this.b.LJIIJJI;
            if ((componentCallbacks2 instanceof InterfaceC273840AhX) && !((C271670Ae2) this.a).LJIIZILJ) {
                ((InterfaceC273840AhX) componentCallbacks2).LIZ();
            }
            C271670Ae2 c271670Ae25 = (C271670Ae2) this.a;
            if (c271670Ae25.LJJJIL != null) {
                num = null;
                c271670Ae25.LJJJIL = null;
            } else {
                num = null;
            }
            C279290AqK c279290AqK = this.j;
            QmiHandler.removeMessages2(c279290AqK.e, 10086);
            c279290AqK.b = 0;
            c279290AqK.d = num;
            c279290AqK.c = false;
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && iFeatureService.getFeatureManager() != null && ((C271670Ae2) this.a).LJJIIZI != null) {
                iFeatureService.getFeatureManager().LIZJ(((C271670Ae2) this.a).LJJIIZI);
                iFeatureService.getFeatureManager().LJIIJ(((C271670Ae2) this.a).LJJIIZI);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_JUMP_OTHER_ROOM) {
            ((C271670Ae2) this.a).LJJIJL.LIZIZ(-1);
            ((C271670Ae2) this.a).LJIIZILJ = true;
        }
        return arrayList;
    }
}
