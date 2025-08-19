package X;

import Y.ACallableS393S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.anchor.AnchorRoomContainerBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.SessionRoomConnectionBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.SimpleComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.VirtualContainerInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.SessionPreloadBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai.LiveSessionAiBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.basecomponents.session.CommonComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.session.CommonLoggerComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.network.NetworkGlobalConfigBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.network.WeakNetworkBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.clearscreen.SessionClearScreenBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.degrade.SessionDegradeBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.innerfeed.SessionCheckLiveBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.slidetip.session.LiveRoomSlideTipsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.logger.LiveSessionEcomBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.network.NetworkComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.player.session.SessionPlayerBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.preview.LiveEndSessionBackToPreviewBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.rev.SessionRevBusiness;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272540AfR {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SessionContainerContextInitBusiness());
        arrayList.add(new CommonLoggerComponentsBusiness());
        arrayList.add(new C04Q7<C272900Ag1>() { // from class: X.0AfS
            @Override // X.C04Q5
            public final String LIZ() {
                return "RoomSessionTaskConst_live_room_extension_monitor_data";
            }

            @Override // X.C04Q5
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return new C272900Ag1();
            }

            @Override // X.C04Q7
            public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk c1161304Zk) {
                IRoomEnterExtensionMonitor iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor;
                C272900Ag1 c272900Ag1 = (C272900Ag1) this.a;
                Bundle bundle = c1161304Zk.LJIILJJIL;
                if (bundle != null && ServiceManager.getService(IRoomModuleService.class) != null) {
                    iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newRoomEnterExtensionMonitor(bundle.getString("live.intent.extra.MONITOR_SESSION", String.valueOf(System.currentTimeMillis())));
                    CompositeDisposable compositeDisposable = new CompositeDisposable();
                    compositeDisposable.add(Single.fromCallable(new ACallableS393S0100000_6(iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor, 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(compositeDisposable, 418)));
                } else {
                    iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor = null;
                }
                c272900Ag1.LIZJ = iRoomEnterExtensionMonitorNewRoomEnterExtensionMonitor;
                return null;
            }

            @Override // X.C04Q7
            public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
                    T t2 = this.a;
                    if (((C272900Ag1) t2).LIZJ != null) {
                        ((C272900Ag1) t2).LIZJ.clearExtraEnterRecord();
                    }
                }
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }
        });
        arrayList.add(new C271800AeF());
        arrayList.add(new CommonComponentsBusiness());
        arrayList.add(new AnchorRoomContainerBusiness());
        arrayList.add(new SessionClearScreenBusiness());
        arrayList.add(new SessionCheckLiveBusiness());
        arrayList.add(new WeakNetworkBusiness());
        arrayList.add(new NetworkComponentsBusiness());
        arrayList.add(new NetworkGlobalConfigBusiness());
        arrayList.add(new SessionRevBusiness());
        arrayList.add(new LiveRoomSlideTipsBusiness());
        arrayList.add(new LiveSessionAiBusiness());
        arrayList.add(new SessionPreloadBusiness());
        arrayList.add(new SessionDegradeBusiness());
        arrayList.add(new LiveSessionEcomBusiness());
        arrayList.add(new C274450AiW());
        arrayList.add(new C04Q7<LiveContext>() { // from class: X.04Zg
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.C04Q7
            public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk c1161304Zk, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                final FragmentActivity fragmentActivity;
                ArrayList arrayList2 = new ArrayList();
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
                    final C271670Ae2 c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    if (!C271460Adh.LIZLLL(c271670Ae2, (FragmentActivity) c1161304Zk.LJIIJJI) && (fragmentActivity = (FragmentActivity) c1161304Zk.LJIIJJI) != null) {
                        fragmentActivity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.04Zh
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (fragmentActivity.isFinishing() && event.equals(Lifecycle.Event.ON_DESTROY)) {
                                    getClass();
                                }
                            }
                        });
                    }
                }
                if (containerLifecycle == ContainerLifecycle.ON_ACTIVITY_CREATED) {
                    c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    arrayList2.add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.04Zf
                        public final InterfaceC278680ApL LJI = null;

                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "RadioBundleInserterInitTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                        public final List<String> LIZLLL() {
                            ArrayList arrayList3 = new ArrayList();
                            if (!C271460Adh.LJ()) {
                                arrayList3.add("RoomSessionTaskConst_SessionFeedInnerContextInitTask");
                                arrayList3.add("RoomSessionTaskConst_SessionInitProviderAndExtraTask");
                            }
                            return arrayList3;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            InterfaceC278680ApL interfaceC278680ApL;
                            C271670Ae2 c271670Ae22 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                            if (!C271460Adh.LJ() && c271670Ae22.LIZJ != null && (interfaceC278680ApL = this.LJI) != null) {
                                interfaceC278680ApL.LIZ(c271670Ae22.LJII.g);
                            }
                        }
                    });
                }
                return arrayList2;
            }
        });
        arrayList.add(new C274520Aid());
        arrayList.add(new SessionPlayerBusiness());
        arrayList.add(new C04QD());
        arrayList.add(new C271880AeN());
        arrayList.add(new C275900Akr());
        arrayList.add(new C271830AeI());
        arrayList.add(new LiveEndSessionBackToPreviewBusiness());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSessionBusinessList time=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1136204Pt.LIZJ("time", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static List LIZIZ(FragmentManager fragmentManager, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VirtualContainerInitBusiness(z));
        arrayList.add(new CommonLoggerComponentsBusiness());
        arrayList.add(new SimpleComponentsBusiness());
        arrayList.add(new AnchorRoomContainerBusiness());
        arrayList.add(new NetworkComponentsBusiness());
        arrayList.add(new SessionDegradeBusiness());
        arrayList.add(new LiveSessionEcomBusiness());
        arrayList.add(new C274450AiW());
        arrayList.add(new C274520Aid());
        arrayList.add(new SessionPlayerBusiness());
        arrayList.add(new C04QD());
        arrayList.add(new C271880AeN());
        arrayList.add(new C275900Akr());
        arrayList.add(new C271830AeI());
        arrayList.add(new SessionRoomConnectionBusiness(fragmentManager));
        return arrayList;
    }
}
