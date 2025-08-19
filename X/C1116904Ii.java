package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.LiveRoomAcceleratedHolder;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine;
import com.bytedance.android.livesdk.event.RoomEnterEvent;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1116904Ii extends C04YA implements InterfaceC275220Ajl, C04MS, InterfaceC1129004Mz, OnMessageListener {
    public AbsRoomEngine c;
    public C1120604Jt d;
    public final C04JT e;
    public final C04K7 f;
    public boolean g;

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/LivePlayFragmentV2";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LivePlayFragmentV2";
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void attachSurfaceView() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void detachSurfaceView() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void exitWormhole() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final IRoom getCurRoom() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveRoomState getCurState() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC275220Ajl getRealAction() {
        return this.c.LIZIZ();
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isAllWidgetLoaded() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isInWormhole() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP1WidgetLoaded() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP2WidgetLoaded() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isRoomEnd() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isSmoothLeaveDoubleRenderSurface() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.C04YA
    public final boolean isViewValid() {
        return super.isViewValid();
    }

    @Override // X.InterfaceC275220Ajl
    public final void notifyToolbarWidgetClearData() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void onScrolling() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void onUserLeaveHint() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void preBackendRoom() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void preEnterRoom() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void preInitLandscapeRoomUIContext() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void prePlaySwitchRes() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void preload() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void resetSmoothDoubleRenderSurface() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopInteractionLoad() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopPlayerForNextRoomPrePullStream() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopRoomWithoutReleasePlayer() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateCurrentController() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateEnterRoomMonitor() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void wormholeNoStreamCheck() {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.04K7] */
    public C1116904Ii() {
        this.f = new InterfaceC1122804Kp() { // from class: X.04K7
            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.InterfaceC1122804Kp
            public final C04JT Ct() {
                return this.a.e;
            }

            @Override // X.InterfaceC1122804Kp
            public final boolean Rp0() {
                return this.a.isViewValid();
            }
        };
        this.g = true;
    }

    @Override // X.C04MS
    public final InterfaceC1116404Id U3() {
        InterfaceC1116404Id interfaceC1116404IdLIZIZ = this.c.LIZIZ();
        Objects.requireNonNull(interfaceC1116404IdLIZIZ);
        return interfaceC1116404IdLIZIZ;
    }

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
        if (!isAdded()) {
            return;
        }
        this.c.LJFF(50, null);
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC282640Avj parentPage() {
        return getRealAction().parentPage();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() throws Throwable {
        if (this.g) {
            super.onStart();
        } else {
            super.onStart();
            this.c.LIZ(ContainerLifecycle.ON_START, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() throws Throwable {
        if (this.g) {
            super.onStop();
        } else {
            super.onStop();
            this.c.LIZ(ContainerLifecycle.ON_STOP, null);
        }
    }

    @Override // X.InterfaceC275220Ajl, X.InterfaceC1129004Mz
    public final boolean onBackPressed() throws Throwable {
        if (this.g || !isAdded()) {
            return false;
        }
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        if (fragments != null) {
            for (ActivityResultCaller activityResultCaller : fragments) {
                if ((activityResultCaller instanceof InterfaceC1129004Mz) && ((InterfaceC1129004Mz) activityResultCaller).onBackPressed()) {
                    return true;
                }
            }
        }
        this.c.LIZ(ContainerLifecycle.ON_BACK_PRESSED, null);
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() throws Throwable {
        if (this.g) {
            super.onDestroy();
            this.g = false;
            return;
        }
        super.onDestroy();
        this.c.LIZ(ContainerLifecycle.ON_DESTROY, null);
        if (this.d == null) {
            this.d = new C1120604Jt();
        }
        this.d.onExit();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() throws Throwable {
        if (this.g) {
            super.onPause();
            return;
        }
        super.onPause();
        AbsRoomEngine absRoomEngine = this.c;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_PAUSE;
        Boolean bool = Boolean.FALSE;
        absRoomEngine.LIZ(containerLifecycle, new C04J0(bool, null, bool, null, null, null, null, null, null));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() throws Throwable {
        if (this.g) {
            super.onResume();
        } else {
            super.onResume();
            this.c.LIZ(ContainerLifecycle.ON_RESUME, new C04J0(Boolean.TRUE, null, Boolean.FALSE, null, null, null, null, null, null));
        }
    }

    @Override // X.InterfaceC275220Ajl
    public final void startRoom() {
        this.c.LIZLLL(new C04J5(getArguments(), getActivity(), getContext(), Long.valueOf(getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L))));
    }

    @Override // X.InterfaceC275220Ajl
    public final void addDoChangePageDelayTime(long j) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void ensureMute(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void enterWormhole(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void goneOnPageSelected(int i) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void initLogger(Bundle bundle) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void injectOperateRecorder(C275720AkZ c275720AkZ) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void mutePlayerClient(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageScrollStateChanged(int i) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSelected(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void preFetchRoomInfo(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final boolean prePrepare(String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void scrollEnd(boolean z) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLiveRoomListener(InterfaceC1117404In interfaceC1117404In) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void setRefreshStatusObservable(PublishSubject<Boolean> publishSubject) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void setScrollStatusObservable(PublishSubject<Boolean> publishSubject) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void showPlayerBackground(String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopRoom(String str) {
        this.c.LJ(str);
    }

    @Override // X.InterfaceC275220Ajl
    public final void tryPauseStream(String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateRoomSession(long j) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateStartTimeForLog(long j) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.04K7] */
    public C1116904Ii(C04JT c04jt) {
        ?? r1 = new InterfaceC1122804Kp() { // from class: X.04K7
            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.InterfaceC1122804Kp
            public final C04JT Ct() {
                return this.a.e;
            }

            @Override // X.InterfaceC1122804Kp
            public final boolean Rp0() {
                return this.a.isViewValid();
            }
        };
        this.f = r1;
        this.g = false;
        this.e = c04jt;
        this.c = new AbsRoomEngine(this, r1);
        if (this.d == null) {
            this.d = new C1120604Jt();
        }
        this.d.onEnter();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws Throwable {
        if (this.g) {
            super.onActivityCreated(bundle);
            return;
        }
        super.onActivityCreated(bundle);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("AbsInteractionFragment");
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.c.LIZ(ContainerLifecycle.ON_ACTIVITY_CREATED, null);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws Throwable {
        if (this.g) {
            super.onConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
            this.c.LIZ(ContainerLifecycle.ON_CONFIGURATION_CHANGED, new C04J0(null, null, null, null, null, null, null, new C04JB(configuration, null), null));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPictureInPictureModeChanged(boolean z) throws Throwable {
        if (this.g) {
            super.onPictureInPictureModeChanged(z);
        } else {
            super.onPictureInPictureModeChanged(z);
            this.c.LIZ(ContainerLifecycle.ON_PICTURE_IN_PICTURE_MODE_CHANGED, new C04J0(null, null, null, null, null, null, new C1119504Ji(z, getUserVisibleHint()), null, null));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) throws Throwable {
        if (this.g) {
            super.onSaveInstanceState(bundle);
        } else {
            super.onSaveInstanceState(bundle);
            this.c.LIZ(ContainerLifecycle.ON_SAVE_INSTANCE_STATE, new C04J0(Boolean.valueOf(isResumed()), null, Boolean.FALSE, null, null, bundle, null, null, null));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws Throwable {
        if (this.g) {
            super.setUserVisibleHint(z);
        } else {
            super.setUserVisibleHint(z);
            this.c.LIZ(ContainerLifecycle.ON_SET_USER_VISIBLE_HINT, new C04J0(Boolean.valueOf(isResumed()), null, Boolean.FALSE, null, Boolean.valueOf(z), null, null, null, null));
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(final Bundle bundle) {
        C1116604If c1116604If;
        String str;
        String str2 = null;
        if (this.g) {
            super.onCreate(null);
            return;
        }
        if (this.c == null) {
            this.c = new AbsRoomEngine(this, this.f);
        }
        super.onCreate(bundle);
        final Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        AbsRoomEngine absRoomEngine = this.c;
        final FragmentActivity activity = getActivity();
        final Context context = getContext();
        final Long lValueOf = Long.valueOf(C04IB.LIZIZ(getArguments()));
        final boolean zLJI = C04IB.LJI(getArguments());
        new Object(activity, context, lValueOf, zLJI, arguments, bundle) { // from class: X.01uE
            public final Activity LIZ;
            public final Context LIZIZ;
            public final Long LIZJ;
            public final boolean LIZLLL;
            public final Bundle LJ;
            public final Bundle LJFF;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C523901uE)) {
                    return false;
                }
                C523901uE c523901uE = (C523901uE) obj;
                return Intrinsics.areEqual(this.LIZ, c523901uE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c523901uE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c523901uE.LIZJ) && this.LIZLLL == c523901uE.LIZLLL && Intrinsics.areEqual(this.LJ, c523901uE.LJ) && Intrinsics.areEqual(this.LJFF, c523901uE.LJFF);
            }

            public final int hashCode() {
                Activity activity2 = this.LIZ;
                int iHashCode = (activity2 == null ? 0 : activity2.hashCode()) * 31;
                Context context2 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (context2 == null ? 0 : context2.hashCode())) * 31;
                Long l = this.LIZJ;
                int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
                Bundle bundle2 = this.LJ;
                int iHashCode4 = (iHashCode3 + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
                Bundle bundle3 = this.LJFF;
                return iHashCode4 + (bundle3 != null ? bundle3.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OnCreateContainerOutData(activity=");
                sb.append(this.LIZ);
                sb.append(", context=");
                sb.append(this.LIZIZ);
                sb.append(", roomId=");
                sb.append(this.LIZJ);
                sb.append(", isFirstRoom=");
                sb.append(this.LIZLLL);
                sb.append(", args=");
                sb.append(this.LJ);
                sb.append(", savedInstanceState=");
                sb.append(this.LJFF);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = activity;
                this.LIZIZ = context;
                this.LIZJ = lValueOf;
                this.LIZLLL = zLJI;
                this.LJ = arguments;
                this.LJFF = bundle;
            }
        };
        absRoomEngine.getClass();
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null) {
            c1116204Ib.LJIIIZ = activity;
            c1116204Ib.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
            c1116204Ib.LJIIJ = context;
            c1116204Ib.LIZJ = lValueOf;
            c1116204Ib.LJIIL = zLJI;
            c1116204Ib.LIZLLL = arguments;
        }
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_CONTAINER_FINISH;
        liveRoomNewState.setExtraContainerData(new C04JK(bundle));
        absRoomEngine.e.transition(liveRoomNewState);
        C1116204Ib c1116204Ib2 = absRoomEngine.b;
        if (c1116204Ib2 != null && (c1116604If = c1116204Ib2.LJJIFFI) != null) {
            c1116604If.LIZ = Boolean.valueOf(c1116204Ib2.LJIIL);
            c1116604If.LIZIZ = Boolean.TRUE;
            C1116204Ib c1116204Ib3 = absRoomEngine.b;
            if (c1116204Ib3 != null) {
                str = c1116204Ib3.LJI;
            } else {
                str = null;
            }
            c1116604If.LJIIL = str;
            if (c1116204Ib3 != null) {
                str2 = c1116204Ib3.LJFF;
            }
            c1116604If.LJIILIIL = str2;
        }
        RxBus.LIZJ().LIZ(new RoomEnterEvent());
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageSelected(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void prePullStream(boolean z, String str) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        if (this.g) {
            super.onViewCreated(view, bundle);
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.LivePlayFragmentV2", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        super.onViewCreated(view, bundle);
        this.c.LIZ(ContainerLifecycle.ON_VIEW_CREATE, new C04J0(Boolean.valueOf(isResumed()), view, Boolean.FALSE, null, null, null, null, null, null));
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLinkShareInviteId(String str, String str2, long j) {
        throw new UnsupportedOperationException("不支持调用，需要通过getRealAction来调用");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewLIZIZ;
        if (C1126204Lx.LIZ.getValue().booleanValue() && C04MA.LIZ.getValue().LIZIZ()) {
            viewLIZIZ = C2273021DrF.b.lookup(LiveRoomAcceleratedHolder.LIZ, ViewGroup.class, getActivity(), viewGroup, R.layout.__res_0x7f0d3bd0);
        } else {
            viewLIZIZ = LiveInflateUtil.LIZIZ("LivePlayFragmentV2", LiveNitaViewInfo.TTLIVE_FRAGMENT_LIVE_PLAY, getActivity(), viewGroup);
        }
        if (this.g) {
            return viewLIZIZ;
        }
        this.c.LIZ(ContainerLifecycle.ON_CREATE_VIEW, new C04J0(Boolean.valueOf(isResumed()), viewLIZIZ, Boolean.FALSE, null, null, null, null, null, null));
        return viewLIZIZ;
    }
}
