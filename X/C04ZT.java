package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomAcceleratedHolder;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.ies.sdk.widgets.priority.PriorityManager;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.04ZT, reason: invalid class name */
/* loaded from: classes23.dex */
public class C04ZT extends C04YA implements C04ZZ, C04ZY, InterfaceC282640Avj {
    public final AbsSessionEngine c = new AbsSessionEngine();
    public final C04ZV d = new InterfaceC272730Afk() { // from class: X.04ZV
        @Override // X.InterfaceC1445020nb7
        public final /* synthetic */ void qh1() {
        }

        @Override // X.InterfaceC272730Afk
        public final Fragment lT0() {
            return this.a;
        }

        @Override // X.InterfaceC272730Afk
        public final boolean Ga1() {
            return this.a.isViewValid();
        }

        @Override // X.InterfaceC272730Afk
        public final boolean Ra1() {
            return this.a.mStatusActive;
        }

        @Override // X.InterfaceC272730Afk
        public final int c91() {
            return this.a.hashCode();
        }

        @Override // X.InterfaceC272730Afk
        public final boolean ft() {
            return this.a.isActive();
        }

        @Override // X.InterfaceC272730Afk
        public final View o1() {
            return this.a.getView();
        }
    };

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void H8(long j, ExternalRoomExitReason externalRoomExitReason) {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ boolean LJJJJL() {
        return false;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ C078C LLJLIL() {
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void Pn() {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void Td() {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void d7(C776450URc c776450URc, String str) {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/LiveRoomFragmentV2";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveRoomFragmentV2";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a215";
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void gi(String str) {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void prePrepare(String str) {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void prePullStream(boolean z, String str) {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void rw(C273730AhM c273730AhM) {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void tN(Room room) {
    }

    @Override // X.C04ZY
    public final void D0() {
        U3().D0();
    }

    @Override // X.InterfaceC282640Avj
    public final String JU() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC1121404Kb QG() {
        return new C04ZW(this);
    }

    @Override // X.InterfaceC282640Avj
    public final boolean bM() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final C04OO f7() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void forceSmoothExit() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final C04K2 g7() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC275220Ajl getCurrentFragment() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final int getCurrentPosition() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC282640Avj getRealAction() {
        return U3();
    }

    @Override // X.InterfaceC282640Avj
    public final void h7() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final boolean isNestedOutside() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void onUserLeaveHint() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final Fragment self() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.C04ZZ
    public final C04JT U3() {
        C04JT c04jtLIZJ = this.c.LIZJ();
        Objects.requireNonNull(c04jtLIZJ);
        return c04jtLIZJ;
    }

    @Override // X.C04ZY
    public final boolean onBackPressed() {
        return U3().onBackPressed();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.c.LIZ(ContainerLifecycle.ON_PAUSE, null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.c.LIZ(ContainerLifecycle.ON_RESUME, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.c.LIZ(ContainerLifecycle.ON_START, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.c.LIZ(ContainerLifecycle.ON_STOP, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.04ZV] */
    public C04ZT() {
        LiveRoomAcceleratedHolder.LIZ();
        C2273021DrF.b.getGlobalLiveLifecycle(2).onEnter();
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        Room currentRoom;
        HashMap map = new HashMap();
        map.put("business_id", "");
        map.put("uni_key", Integer.valueOf(hashCode()));
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            map.put("room_id", Long.valueOf(currentRoom.getId()));
        }
        return map;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("LiveRoomFragmentV2.onDestroy");
        }
        this.c.LIZ(ContainerLifecycle.ON_DESTROY, null);
        C2273021DrF.b.getGlobalLiveLifecycle(2).onExit();
    }

    @Override // X.InterfaceC282640Avj
    public final void e7(String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void jA(C04OO c04oo) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void nc(C04K2 c04k2) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void setNestedOutside(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC282640Avj
    public final void stopRoom(String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        this.c.LIZ(ContainerLifecycle.ON_ATTACH, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.c.LIZ(ContainerLifecycle.ON_ACTIVITY_CREATED, new C04OA(null, null, bundle));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.LIZ(ContainerLifecycle.ON_CONFIGURATION_CHANGED, new C04OA(null, configuration, null));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.c.LIZ(ContainerLifecycle.ON_SAVE_INSTANCE_STATE, new C04OA(null, null, bundle));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        InterfaceC275220Ajl currentFragment = U3().getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.getRealAction().setUserVisibleHint(z);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(null);
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy liveInitExecutorProxy = LiveInitExecutorProxy.INSTANCE;
            liveInitExecutorProxy.doInitActionFromBack("LiveRoomFragment");
            liveInitExecutorProxy.ensureLazy("LiveRoomFragmentV2.onCreate");
        }
        if (TTLiveSDKContext.getHostService() == null || TTLiveService.getLiveService() == null) {
            ALogger.e("LiveRoomFragmentV2", "livesdk not Initialized");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        this.c.LIZIZ(getArguments(), getActivity(), this, this.d, C272540AfR.LIZ());
    }

    @Override // X.InterfaceC282640Avj
    public final void G6(Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    public static C04ZT uV(long j, Bundle bundle) {
        Bundle bundleLJI = C271460Adh.LJI(j, bundle);
        PriorityManager.getInstance().updateDiffConfig(C277960AoB.LIZ.getValue().LIZ());
        C04ZT c04zt = new C04ZT();
        if (ServiceManager.getService(IHostBusiness.class) != null) {
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).notifyNewRoomFragment(c04zt.hashCode());
        }
        boolean z = true;
        if (!bundleLJI.getBoolean("IS_LIVE_EXTERNAL_MODE")) {
            z = false;
        }
        C04S5 c04s5 = new C04S5();
        c04s5.LIZ = Boolean.valueOf(z);
        if (bundleLJI.getBoolean("finish_current_activity")) {
            c04s5.LIZIZ = Boolean.TRUE;
        }
        RxBus.LIZJ().LIZ(c04s5);
        if (ServiceManager.getService(IHostBusiness.class) != null) {
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).notifyNewRoomFragment(c04zt.hashCode());
        }
        C274870AjC.LIZLLL(Long.valueOf(j), bundleLJI);
        c04zt.setArguments(bundleLJI);
        c04zt.c.LIZLLL(c04zt.getArguments(), c04zt.getActivity(), c04zt, c04zt.d, C272540AfR.LIZ());
        return c04zt;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLIZIZ = LiveInflateUtil.LIZIZ("LiveRoomFragment", LiveNitaViewInfo.TTLIVE_FRAGMENT_LIVE_ROOM, getActivity(), viewGroup);
        this.c.LIZ(ContainerLifecycle.ON_CREATE_VIEW, new C04OA(viewLIZIZ, null, null));
        return viewLIZIZ;
    }
}
