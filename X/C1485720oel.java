package X;

import Y.AActionS414S0200000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.room.RevLiveMode;
import com.bytedance.android.livesdk.revenue.room.RevRoomContextImpl;
import com.bytedance.android.livesdk.revenue.room.RevRoomPermission;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485720oel implements C17O1 {
    public final ConcurrentHashMap<RoomContext, C17G4> a = new ConcurrentHashMap<>();
    public final C1485760oep b = new InterfaceC1485770oeq() { // from class: X.0oep
        @Override // X.InterfaceC1485770oeq
        public final void handleLiveAdExtraData(JSONObject adExtra) {
            Intrinsics.checkNotNullParameter(adExtra, "adExtra");
            C18452074l.LJFF(adExtra);
        }
    };

    @Override // X.C17O1
    public final void KO0() {
    }

    @Override // X.C17O1
    public final boolean isLocalTest() {
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17O1
    public final InterfaceC21063117Ny Co0() {
        return new InterfaceC21063117Ny() { // from class: X.0oeo
            @Override // X.InterfaceC21063117Ny
            public final void LIZ(View view) {
                C1808706vy.LIZ(view);
            }

            @Override // X.InterfaceC21063117Ny
            public final boolean LIZIZ(Boolean bool) {
                return C1808706vy.LIZIZ(bool);
            }
        };
    }

    @Override // X.C17O1
    public final InterfaceC1485770oeq zK() {
        return this.b;
    }

    @Override // X.C17O1
    public final boolean S10() {
        return PadConfigUtils.LIZJ();
    }

    @Override // X.C17O1
    public final String ab() {
        return VrUtils.LJIIJ();
    }

    @Override // X.C17O1
    public final int getLocationPermissionParam() {
        return C442590HHa.LIZIZ();
    }

    @Override // X.C17O1
    public final boolean Ze0() {
        C1783506ru.d.getClass();
        return C1783606rv.LIZ();
    }

    @Override // X.C17O1
    public final boolean kT() {
        return ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).inLivingRoom();
    }

    @Override // X.C17O1
    public final C1485740oen eA() {
        String loginPromptForFollow = CoreSettingUtil.getLoginPromptForFollow();
        Intrinsics.checkNotNullExpressionValue(loginPromptForFollow, "getLoginPromptForFollow(...)");
        String loginImageForFollow = CoreSettingUtil.getLoginImageForFollow();
        if (loginImageForFollow == null) {
            loginImageForFollow = "";
        }
        return new C1485740oen(loginPromptForFollow, loginImageForFollow);
    }

    @Override // X.C17O1
    public final IRoom getRoom() throws Throwable {
        InterfaceC1162204Zt<IRoom> room;
        C17G4 c17g4Sn0 = Sn0();
        if (c17g4Sn0 != null && (room = c17g4Sn0.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // X.C17O1
    @Deprecated(message = "迁移后的代码请使用宿主服务的IRevRoomService.roomContext或平台层基建的IRoomDataService，这两个都是房间级的，不需要find")
    public final C17G4 Sn0() throws Throwable {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || roomContextLIZLLL.isCleared()) {
            return null;
        }
        C17G4 c17g4 = this.a.get(roomContextLIZLLL);
        if (c17g4 != null) {
            return c17g4;
        }
        RevRoomContextImpl revRoomContextImpl = new RevRoomContextImpl(roomContextLIZLLL);
        this.a.put(roomContextLIZLLL, revRoomContextImpl);
        roomContextLIZLLL.Yk1().subscribe(new AActionS414S0200000_30(this, roomContextLIZLLL, 3));
        return revRoomContextImpl;
    }

    @Override // X.C17O1
    public final long vz0() {
        Room value;
        InterfaceC1162204Zt<Long> cameraId;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI == null) {
            return 0L;
        }
        C04YG c04yg = RoomContext.R9;
        Long value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (cameraId = roomContextLIZLLL2.getCameraId()) != null) {
            value2 = cameraId.getValue();
        }
        return interfaceC1876707GoLJIIJJI.LJIJI(value, value2);
    }

    @Override // X.C17O1
    public final boolean Qy(FragmentActivity fragmentActivity) {
        return OrientationUtils.LJI(fragmentActivity);
    }

    @Override // X.C17O1
    public final String getVrMachineLogStr(DataCenter dataCenter) {
        return VrUtils.LJIIJJI(dataCenter);
    }

    @Override // X.C17O1
    public final String JL0(DataCenter dataCenter) {
        CameraInfo cameraInfo;
        VrUtils vrUtils = VrUtils.LIZ;
        if (dataCenter == null) {
            return null;
        }
        Object obj = dataCenter.get("cmd_current_camera_info", (String) null);
        if (!(obj instanceof CameraInfo) || (cameraInfo = (CameraInfo) obj) == null) {
            return null;
        }
        return cameraInfo.LIZ();
    }

    @Override // X.C17O1
    public final Bundle Q91(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Bundle bundleLIZJ = ArgumentsBuilder.LIZJ((Room) room);
        Intrinsics.checkNotNullExpressionValue(bundleLIZJ, "buildRoomArgs(...)");
        return bundleLIZJ;
    }

    @Override // X.C17O1
    public final InterfaceC1790606t3 hF(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C07GC.B2.getClass();
        final C07GC c07gcLIZ = C07GL.LIZ(dataCenter);
        return new InterfaceC1790606t3(c07gcLIZ) { // from class: X.06t2
            public final C07GC LIZ;

            @Override // X.InterfaceC1790606t3
            public final Observable<Boolean> LIZ() {
                Property<C1873007Fd> propertyDB = this.LIZ.dB("room_auth_gift");
                if (propertyDB != null) {
                    return propertyDB.map(new Function() { // from class: X.06t1
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            C1873007Fd it = (C1873007Fd) obj;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(it.LIZ());
                        }
                    });
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(c07gcLIZ, "original");
                this.LIZ = c07gcLIZ;
            }
        };
    }

    @Override // X.C17O1
    public final File pM0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileLJII = C1480860oWv.LJII(context, "head");
        Intrinsics.checkNotNullExpressionValue(fileLJII, "getIndividualCacheDirectory(...)");
        return fileLJII;
    }

    @Override // X.C17O1
    public final boolean vS0(RevRoomPermission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        C1783606rv c1783606rv = C1783506ru.d;
        if (C17NG.LIZ[permission.ordinal()] == 1) {
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILJJIL;
            c1783606rv.getClass();
            return C1783606rv.LIZIZ(liveRoomPermission);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C17O1
    public final C17NH iQ(RevLiveMode revLiveMode) {
        Intrinsics.checkNotNullParameter(revLiveMode, "revLiveMode");
        switch (C17NG.LIZIZ[revLiveMode.ordinal()]) {
            case 1:
                return LiveMode.VIDEO;
            case 2:
                return LiveMode.AUDIO;
            case 3:
                return LiveMode.THIRD_PARTY;
            case 4:
                return LiveMode.SCREEN_RECORD;
            case 5:
                return LiveMode.MEDIA;
            case 6:
                return LiveMode.OFFICIAL_ACTIVITY;
            case 7:
                return LiveMode.ACQUAINTANCE;
            case 8:
                return LiveMode.UNDEFINED;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.C17O1
    public final void Sb(FragmentActivity fragmentActivity, String str) {
        C1781206rX.LIZ(fragmentActivity, str);
    }

    @Override // X.C17O1
    public final <T> void Rq(long j, Class<T> cls, Function0<Unit> function0, Function2<? super Long, ? super String, Unit> function2, Function3<? super T, ? super BackendGeneratedData, ? super BackendItem, Unit> function3, Function3<? super List<? extends T>, ? super BackendGeneratedData, ? super BackendItem, Unit> function32, CompositeDisposable compositeDisposable) {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, null, cls, function0, function2, function3, function32, null, compositeDisposable, false, false, false, 3714, null);
        }
    }
}
