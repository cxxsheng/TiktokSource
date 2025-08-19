package X;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MultiCameraBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07JW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JW implements C07VH, C07JV {
    public final DataCenter a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> H2() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.En1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> Ha() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1162204Zt) roomContextLIZLLL.T.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[35]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Integer> LIZIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.km1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<?> LIZJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.getInteractionDataPrepared();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<Long> LIZLLL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Kl1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> LJFF() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Ll1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.LJI();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<PadOrientation> LJII() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.mm1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<ViewModel> LJIIIIZZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.em1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<Object> LJIIIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1702406ep) roomContextLIZLLL.A.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[18]);
    }

    @Override // X.C07JV
    public final C1520605qb LJIIJ() {
        InterfaceC1162704Zy<C1520605qb> interfaceC1162704ZyRn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyRn1 = roomContextLIZLLL.rn1()) != null) {
            return interfaceC1162704ZyRn1.getValue();
        }
        return null;
    }

    @Override // X.C07JV
    public final boolean LJIIJJI() {
        if (C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<C06KF> LJIILIIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.M6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[214]);
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<JsonObject> LJIILJJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return roomContextLIZLLL.xl1();
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Integer> LJIILL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.getCleanMode();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<Long> LJIILLIIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.tl1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<InterfaceC1144304Sw<GestureDetector.SimpleOnGestureListener>> LJIIZILJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.K4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[105]);
    }

    @Override // X.C07JV
    public final Room LJIJI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.pn1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJIJJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.jl1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.on1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<C04W4> LJJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Km1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1607800rpf LJJI() {
        InterfaceC1702406ep<InterfaceC1607800rpf> interfaceC1702406epCo1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epCo1 = roomContextLIZLLL.Co1()) != null) {
            return interfaceC1702406epCo1.getValue();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<IMessageManager> LJJII() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.LJIIL();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<Rect> LJJIIJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1162704Zy) roomContextLIZLLL.D5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[153]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<?> LJJIIJZLJL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Co1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Long> LJJIIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.pl1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJJIIZI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZLLL.X6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[225]);
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<Unit> LJJIJIIJI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Bn1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<InterfaceC1144304Sw<LayerConfig>> LJJIJIIJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.F6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[207]);
    }

    @Override // X.C07JV
    public final User LJJIJIL() {
        InterfaceC1162204Zt<User> user;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (user = roomContextLIZLLL.getUser()) == null) {
            return null;
        }
        return user.getValue();
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<InterfaceC1144304Sw<Function1<MotionEvent, Unit>>> LJJIJL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.L4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[106]);
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJJIJLIJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZLLL.w8.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[306]);
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Do1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<InterfaceC1163104a2> LJJIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Im1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<JsonObject> LJJJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return roomContextLIZLLL.vl1();
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<String> LJJJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1162204Zt) roomContextLIZLLL.K.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[28]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<C0APP> LJJJJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1702406ep) roomContextLIZLLL.P8.LIZ(roomContextLIZLLL, RoomContext.S9[15]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<JsonObject> LJJJJI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.b7.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[229]);
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<RecyclableWidgetManager> LJJJJIZL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return roomContextLIZLLL.sn1();
    }

    @Override // X.C07JV
    public final float LJJJJJ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.P;
        }
        return 0.0f;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Integer> LJJJJJL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1162204Zt) roomContextLIZLLL.u6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[196]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Long> LJJJJL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.wl1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162704Zy<InterfaceC1682106bY> LJJJJLI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZLLL.H6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[209]);
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Boolean> LJJJJLL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Tm1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1616790s4A<Boolean> LJJJJZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.bm1();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> LJJJLL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.bn1();
        }
        return null;
    }

    @Override // X.C07JV
    public final Boolean LLJJIJIIJIL() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return null;
        }
        return Boolean.valueOf(roomContextLIZLLL.LLJJIJIIJIL());
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<Long> cameraId() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.getCameraId();
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1162204Zt<MutableLiveData<Boolean>> j5() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return (InterfaceC1162204Zt) roomContextLIZLLL.t4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[88]);
        }
        return null;
    }

    @Override // X.C07JV
    public final InterfaceC1702306eo<Boolean> l6() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.Fn1();
        }
        return null;
    }

    @Override // X.C07JV
    public final IRoom room() {
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // X.C07JV
    public final ViewModel LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.h5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[128])) != null) {
            return (ViewModel) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @Override // X.C07JV
    public final boolean LJIJ() {
        Room roomPn1;
        EpisodeExtraInfo episodeComponentData;
        MultiCameraBasicInfo multiCameraBasicInfo;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (roomPn1 = roomContextLIZLLL.pn1()) != null && (episodeComponentData = roomPn1.getEpisodeComponentData()) != null && (multiCameraBasicInfo = episodeComponentData.multiCameraBasicInfo) != null && multiCameraBasicInfo.getSupportVSCore()) {
            return true;
        }
        return false;
    }

    @Override // X.C07JV
    public final WRDSManager LJJIFFI() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null) {
            return C1461740o25.LJFF(roomContextLIZLLL.getRoom().getValue().getRoomId(), roomContextLIZLLL);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07JV
    public final boolean LJJJI() {
        InterfaceC1162704Zy<ILandscapeSpiltManager> interfaceC1162704ZyLo1;
        ILandscapeSpiltManager value;
        PropertyOwner state;
        ILandscapeSpiltManager.State state2;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyLo1 = roomContextLIZLLL.lo1()) != null && (value = interfaceC1162704ZyLo1.getValue()) != null && (state = value.getState()) != null && (state2 = (ILandscapeSpiltManager.State) state.c) != null && state2.willShow()) {
            return true;
        }
        return false;
    }

    @Override // X.C07JV
    public final boolean LJJJJZI() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        C04YG c04yg = RoomContext.R9;
        if (C04YG.LIZLLL(c04yg, this.a, 0L, 2) == null || (roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.a, 0L, 2)) == null || (interfaceC1162204ZtLJJJJZI = roomContextLIZLLL.LJJJJZI()) == null) {
            return false;
        }
        return interfaceC1162204ZtLJJJJZI.getValue().booleanValue();
    }

    @Override // X.C07JV
    public final long LJJJLIIL() {
        RoomContext roomContextLIZLLL;
        DataCenter dataCenter = this.a;
        if (dataCenter == null || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) == null) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C04W4 value = roomContextLIZLLL.Km1().getValue();
        return value.LIZ + (jCurrentTimeMillis - value.LIZIZ);
    }

    public C07JW(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }
}
