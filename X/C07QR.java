package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonElement;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.07QR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QR implements InterfaceC1591810rPs {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;
    public final Map<String, String> LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final InterfaceC1702406ep<IMessageManager> LJI;
    public final InterfaceC1702406ep<InterfaceC1591830rPu> LJII;
    public final InterfaceC1162204Zt<Boolean> LJIIIIZZ;
    public final InterfaceC1162204Zt<Boolean> LJIIIZ;
    public final InterfaceC1162204Zt<Boolean> LJIIJ;
    public final InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> LJIIJJI;
    public final InterfaceC1162204Zt<Boolean> LJIIL;
    public final InterfaceC1702406ep<ViewModel> LJIILIIL;
    public final InterfaceC1702406ep<IMessageManager> LJIILJJIL;
    public final Long LJIILL;
    public final InterfaceC1702406ep<C06ZD> LJIILLIIL;
    public final InterfaceC1162204Zt<Integer> LJIIZILJ;
    public final Completable LJIJ;

    @Override // X.InterfaceC1591810rPs
    public final void pb() {
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Cb() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<ViewModel> Ib() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Ja() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1591810rPs
    public final Long LIZ() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<IMessageManager> LJIIL() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean LLFZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<IMessageManager> La() {
        return this.LJI;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> Lb() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<InterfaceC1591830rPu> Nb() {
        return this.LJII;
    }

    @Override // X.InterfaceC1591810rPs
    public final Completable Pb() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC1591810rPs
    public final Class<?> Sb() {
        return Room.class;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Integer> Ta() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Ya() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1591810rPs
    public final DataCenter getDataCenter() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1591810rPs
    public final Map<String, String> ib() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean isMatchRoom() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<C06ZD> vb() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> wb() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1591810rPs
    public final RoomContext Ma() {
        return LIZIZ();
    }

    @Override // X.InterfaceC1591810rPs
    public final ILivePlayerClient sb() {
        return LivePlatformPlayerManager.getCurrentClient();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<InterfaceC1163104a2> Db() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.Im1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<WRDSManager> Ga() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.tn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> H2() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.En1();
    }

    public final RoomContext LIZIZ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            return C04YG.LIZ(j, dataCenter);
        }
        return roomContext;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<C0CCE> LLIIZ() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.hn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean LLJJIJIIJIL() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return Boolean.valueOf(roomContextLIZIZ.LLJJIJIIJIL());
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<C04NO> LLLFZ() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            return (InterfaceC1702406ep) roomContextLIZIZ.Q8.LIZ(roomContextLIZIZ, RoomContext.S9[16]);
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> LLLII() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            return (InterfaceC1162204Zt) roomContextLIZIZ.F7.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[256]);
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<C06KW> Pa() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.gn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<ViewModel> Qb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.Zm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<PadOrientation> U9() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.mm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<C06N3> Xa() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            return (InterfaceC1162704Zy) roomContextLIZIZ.O9.LIZ(roomContextLIZIZ, RoomContext.S9[62]);
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final JsonElement cb() {
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
        PreviewSourceParam value;
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1702406epRo1 = roomContextLIZIZ.ro1()) != null && (value = interfaceC1702406epRo1.getValue()) != null) {
            return value.getShortTouchParams();
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<IDynamicStrategyContext> db() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.Cl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<ViewModel> fb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.nm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<ViewModel> g5() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.em1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<ITemplateContext> getTemplateContext() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.Xm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> i5() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.kn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<String> kb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            return (InterfaceC1162204Zt) roomContextLIZIZ.L6.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[213]);
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean mb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return Boolean.valueOf(roomContextLIZIZ.l6);
    }

    @Override // X.InterfaceC1591810rPs
    public final String ob() {
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
        PreviewSourceParam value;
        String enterFrom;
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null || (interfaceC1702406epRo1 = roomContextLIZIZ.ro1()) == null || (value = interfaceC1702406epRo1.getValue()) == null || (enterFrom = value.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<C04W4> q9() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.Km1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<InterfaceC1682106bY> ub() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ != null) {
            return (InterfaceC1162704Zy) roomContextLIZIZ.H6.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[209]);
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final boolean zb() {
        if (LIZIZ() == null && C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2) == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Bb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162204Zt) roomContextLIZIZ.P2.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[68]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1616790s4A<Boolean> D8() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.dn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.dn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final Room Eb() {
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Room> room2;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null || (room2 = roomContextLIZIZ.getRoom()) == null) {
                return null;
            }
            return room2.getValue();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean Fa() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (Boolean) ((InterfaceC1162304Zu) roomContextLIZIZ.n5.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[137])).getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Long> Fb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.wl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.wl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Long> G2() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.G2();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.G2();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Map<String, String>> Gb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.q6.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[192]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.q6.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[192]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Ha() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162204Zt) roomContextLIZIZ.T.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[35]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Hb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.f5.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[126]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.f5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[126]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<InterfaceC956410at2> Ia() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Bl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Bl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Jb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162204Zt) roomContextLIZIZ.T6.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[221]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Ka() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.jm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.jm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<DataCenter> Kb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.zl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.zl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> LJI() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.LJI();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.LJI();
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean LJJJJZI() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return roomContextLIZIZ.LJJJJZI().getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final float LLLFF() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return 60.0f;
            }
            return roomContextLIZIZ.P;
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return 60.0f;
        }
        return roomContextLIZ.P;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<Integer> Mb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Xl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Xl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<ViewModel> Na() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Sl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Sl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<C1625106Hu> Ob() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Ul1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Ul1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Qa() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.Q6.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[218]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.Q6.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[218]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<WeakReference<ViewGroup>> Ra() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162704Zy) roomContextLIZIZ.x5.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[147]);
    }

    @Override // X.InterfaceC1591810rPs
    public final Room Sa() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.pn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.pn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> Ua() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.B4.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[96]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.B4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[96]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<String> Va() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.fn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.fn1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<C0A1M> Wa() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Eo1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Eo1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<List<IBaseUser>> Za() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.fl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.fl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Long> ab() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.wm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.wm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> bb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.D4.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[98]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.D4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[98]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<C0C5F> eb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Bm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Bm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Integer> gb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Fm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Fm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Long> getCameraId() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.getCameraId();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.getCameraId();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Integer> getCleanMode() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.getCleanMode();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.getCleanMode();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702306eo<CompositeDisposable> getCompositeDisposable() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.ol1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.ol1();
    }

    @Override // X.InterfaceC1591810rPs
    public final Room getCurrentRoom() {
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Room> room2;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null || (room2 = roomContextLIZIZ.getRoom()) == null) {
                return null;
            }
            return room2.getValue();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (room = roomContextLIZ.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Map<String, String>> getEnterRoomParams() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Gl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Gl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<IRoom> getInteractionDataPrepared() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.getInteractionDataPrepared();
        }
        DataCenter dataCenter = this.LIZ;
        if (dataCenter == null) {
            C04YG c04yg = RoomContext.R9;
            long j = this.LIZIZ;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return null;
            }
            return roomContextLIZ.getInteractionDataPrepared();
        }
        C04YG c04yg2 = RoomContext.R9;
        long j2 = this.LIZIZ;
        c04yg2.getClass();
        RoomContext roomContextLIZ2 = C04YG.LIZ(j2, dataCenter);
        if (roomContextLIZ2 == null) {
            return null;
        }
        return roomContextLIZ2.getInteractionDataPrepared();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702306eo<LiveMode> getLiveMode() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Yl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Yl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<InterfaceC639450Ovs> getLiveStream() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.getLiveStream();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.getLiveStream();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<IRoom> getRoom() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.getRoom();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.getRoom();
    }

    @Override // X.InterfaceC1591810rPs
    public final User getUser() {
        InterfaceC1162204Zt<User> user;
        InterfaceC1162204Zt<User> user2;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null || (user2 = roomContextLIZIZ.getUser()) == null) {
                return null;
            }
            return user2.getValue();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (user = roomContextLIZ.getUser()) == null) {
            return null;
        }
        return user.getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> h5() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Ql1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Ql1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> hb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.An1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.An1();
    }

    @Override // X.InterfaceC1591810rPs
    public final boolean isMediaRoom() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return false;
            }
            return roomContextLIZIZ.isMediaRoom();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (room = roomContextLIZ.getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        return value.isMediaRoom();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<MutableLiveData<Boolean>> j5() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162204Zt) roomContextLIZIZ.t4.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[88]);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r0
      0x001d: PHI (r0v1 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v0 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v6 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:3:0x0004, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1591810rPs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean jb() {
        /*
            r4 = this;
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.LIZIZ()
            if (r0 != 0) goto L1d
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.LIZ
            long r0 = r4.LIZIZ
            r3.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r0, r2)
            if (r0 != 0) goto L1d
            r1 = 0
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
        L1d:
            X.04Zt r0 = r0.Jn1()
            java.lang.Object r1 = r0.getValue()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07QR.jb():boolean");
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Map<String, String>> k5() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.Wl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Wl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<C06MW> l5() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.eo1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.eo1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> lb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.C4.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[97]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.C4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[97]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> nb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLIZIZ.A4.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[95]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.A4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[95]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1702406ep<InterfaceC1618680s7D> oc() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.nl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.nl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final LinkedList<BusinessConfigure> qb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        C0APP c0app = (C0APP) ((InterfaceC1702506eq) roomContextLIZIZ.P8.LIZ(roomContextLIZIZ, RoomContext.S9[15])).getValue();
        if (c0app != null) {
            return c0app.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<Rect> rb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162704Zy) roomContextLIZIZ.D5.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[153]);
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<Boolean> tb() {
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return null;
            }
        }
        return (InterfaceC1162204Zt) roomContextLIZIZ.G.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[24]);
    }

    @Override // X.InterfaceC1591810rPs
    public final boolean x0() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return false;
            }
            return roomContextLIZIZ.x0();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return false;
        }
        return roomContextLIZ.x0();
    }

    @Override // X.InterfaceC1591810rPs
    public final boolean x2() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return false;
            }
            return roomContextLIZIZ.x2();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return false;
        }
        return roomContextLIZ.x2();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162704Zy<C1783506ru> xb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.qm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.qm1();
    }

    @Override // X.InterfaceC1591810rPs
    public final InterfaceC1162204Zt<List<IBaseUser>> yb() {
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null) {
                return null;
            }
            return roomContextLIZIZ.fl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.fl1();
    }

    @Override // X.InterfaceC1591810rPs
    public final C07GU Ab() {
        InterfaceC1702506eq interfaceC1702506eq;
        InterfaceC1702506eq interfaceC1702506eq2;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ == null || (interfaceC1702506eq2 = (InterfaceC1702506eq) roomContextLIZIZ.p2.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[60])) == null) {
                return null;
            }
            return (C07GU) interfaceC1702506eq2.getValue();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZ.p2.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[60])) == null) {
            return null;
        }
        return (C07GU) interfaceC1702506eq.getValue();
    }

    @Override // X.InterfaceC1591810rPs
    public final Boolean isAnchor() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor2;
        boolean zBooleanValue = false;
        if (LIZIZ() != null) {
            RoomContext roomContextLIZIZ = LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1702306eoIsAnchor2 = roomContextLIZIZ.isAnchor()) != null) {
                zBooleanValue = interfaceC1702306eoIsAnchor2.getValue().booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null && (interfaceC1702306eoIsAnchor = roomContextLIZ.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public C07QR(C1627510sLS c1627510sLS) {
        this(0L, null);
        this.LIZJ = c1627510sLS instanceof RoomContext ? (RoomContext) c1627510sLS : null;
    }

    @Override // X.InterfaceC1591810rPs
    public final void Rb(Boolean bool) {
        boolean zBooleanValue;
        RoomContext roomContextLIZIZ = LIZIZ();
        if (roomContextLIZIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZIZ == null) {
                return;
            }
        }
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZIZ.W7.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[275]);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        interfaceC1162304Zu.setValue(Boolean.valueOf(zBooleanValue));
    }

    @Override // X.InterfaceC1591810rPs
    public final List Oa(byte[] bArr, long j) throws JSONException {
        List<SdkMessage> list;
        IBaseLiveMessage iBaseLiveMessage;
        ICommonMessageData baseMessage;
        C1620750sAY c1620750sAY = new C1620750sAY(false);
        SdkResponse sdkResponseLIZ = C1DGP.LIZ(bArr);
        ArrayList arrayList = null;
        if (sdkResponseLIZ != null && (list = sdkResponseLIZ.messages) != null) {
            arrayList = new ArrayList();
            for (SdkMessage sdkMessage : list) {
                if (sdkMessage != null) {
                    IMessage iMessageDecode = c1620750sAY.decode(sdkMessage);
                    if (j > 0 && (iMessageDecode instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessageDecode) != null && (baseMessage = iBaseLiveMessage.getBaseMessage()) != null) {
                        baseMessage.setRoomId(j);
                    }
                    if (iMessageDecode != null) {
                        arrayList.add(iMessageDecode);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0146 A[PHI: r0
      0x0146: PHI (r0v66 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v65 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v68 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:79:0x0139, B:81:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d A[PHI: r0
      0x014d: PHI (r0v62 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v61 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v70 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:74:0x0125, B:76:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0152 A[PHI: r0
      0x0152: PHI (r0v58 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v57 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v73 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:69:0x0111, B:71:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0157 A[PHI: r0
      0x0157: PHI (r0v50 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v49 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v76 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:64:0x00fd, B:66:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168 A[PHI: r0
      0x0168: PHI (r0v46 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v45 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v79 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:59:0x00e9, B:61:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d A[PHI: r4
      0x016d: PHI (r4v1 com.bytedance.android.livesdk.chatroom.RoomContext) = (r4v0 com.bytedance.android.livesdk.chatroom.RoomContext), (r4v2 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:54:0x00d5, B:56:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d A[PHI: r0
      0x017d: PHI (r0v37 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v36 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v84 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:49:0x00c1, B:51:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0183 A[PHI: r0
      0x0183: PHI (r0v33 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v32 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v87 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:44:0x00ad, B:46:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0189 A[PHI: r0
      0x0189: PHI (r0v29 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v28 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v90 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:39:0x0099, B:41:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018f A[PHI: r0
      0x018f: PHI (r0v25 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v24 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v93 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:34:0x0085, B:36:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0195 A[PHI: r0
      0x0195: PHI (r0v21 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v20 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v96 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:29:0x0071, B:31:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b A[PHI: r0
      0x019b: PHI (r0v17 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v16 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v99 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:24:0x005d, B:26:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a1 A[PHI: r0
      0x01a1: PHI (r0v13 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v12 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v102 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:19:0x0049, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ab A[PHI: r0
      0x01ab: PHI (r0v5 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v4 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v108 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:9:0x0021, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C07QR(long r6, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07QR.<init>(long, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
