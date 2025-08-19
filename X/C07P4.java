package X;

import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PaidLiveCamBaseInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07P4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07P4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter) {
        IRoom iRoom;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null) {
            return LJ(iRoom, null);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r2
      0x0027: PHI (r2v1 com.bytedance.android.livesdkapi.depend.model.live.IRoom) = 
      (r2v0 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r2v3 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
     binds: [B:12:0x0024, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.InterfaceC1591810rPs r3) {
        /*
            if (r3 == 0) goto L23
            X.04Zt r0 = r3.getRoom()
            if (r0 == 0) goto L23
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
        Le:
            X.04Zt r0 = r3.getCameraId()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
        L1e:
            boolean r0 = LIZLLL(r0, r2)
            return r0
        L23:
            r2 = 0
            if (r3 == 0) goto L27
            goto Le
        L27:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07P4.LIZ(X.0rPs):boolean");
    }

    @Deprecated(message = "使用IPaidManageService.sceneFullRight 如果是点击阻断类操作 使用onPaidClickCheck")
    @JvmStatic
    public static final boolean LIZIZ(IRoom iRoom) {
        InterfaceC1591810rPs roomDataContext;
        List<? extends IVSCameraInfo> cameraInfos;
        C07P2 cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfoLIZ;
        PaidLiveCamBaseInfo paidLiveCamBaseInfoLIZ2;
        InterfaceC1162204Zt<Long> cameraId;
        Integer numMo326getDelivery;
        if (iRoom == null) {
            return true;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Object obj = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, iRoom.getId());
        } else {
            roomDataContext = null;
        }
        if (LJ(iRoom, null) && !LIZ(roomDataContext)) {
            IPaidLiveData paidLiveData = iRoom.getPaidLiveData();
            if (paidLiveData == null || paidLiveData.getViewRight() == 0 || (numMo326getDelivery = paidLiveData.mo326getDelivery()) == null || numMo326getDelivery.intValue() != 1) {
                return false;
            }
        } else if (LIZ(roomDataContext)) {
            IEpisodeExtraInfo episodeComponentData = iRoom.getEpisodeComponentData();
            if (episodeComponentData != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
                Iterator<T> it = cameraInfos.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) next;
                    if (iVSCameraInfo.isPaidCamera() && roomDataContext != null && (cameraId = roomDataContext.getCameraId()) != null && iVSCameraInfo.getCameraId() == cameraId.getValue().longValue()) {
                        obj = next;
                        break;
                    }
                }
                IVSCameraInfo iVSCameraInfo2 = (IVSCameraInfo) obj;
                if (iVSCameraInfo2 != null) {
                    C07P2 cameraPaidInfo2 = iVSCameraInfo2.getCameraPaidInfo();
                    if ((cameraPaidInfo2 == null || (paidLiveCamBaseInfoLIZ2 = cameraPaidInfo2.LIZ()) == null || paidLiveCamBaseInfoLIZ2.e != 0) && (cameraPaidInfo = iVSCameraInfo2.getCameraPaidInfo()) != null && (paidLiveCamBaseInfoLIZ = cameraPaidInfo.LIZ()) != null && paidLiveCamBaseInfoLIZ.f == 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean LJI(IRoom iRoom, Bundle bundle) {
        if (iRoom == null) {
            if (bundle == null) {
                return false;
            }
            boolean z = bundle.getBoolean("paid_room", false);
            boolean z2 = bundle.getBoolean("paid_live_temp_watch_end", false);
            if (!z && !z2) {
                return false;
            }
            return true;
        }
        return iRoom.isPaidRoom();
    }

    public static boolean LIZLLL(long j, IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        Object obj = null;
        if (iRoom != null && (episodeComponentData = iRoom.getEpisodeComponentData()) != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
            Iterator<T> it = cameraInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((IVSCameraInfo) next).getCameraId() == j) {
                    obj = next;
                    break;
                }
            }
            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
            if (iVSCameraInfo != null && iVSCameraInfo.isPaidCamera()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(IRoom iRoom, Bundle bundle) {
        long id;
        Long value;
        IEpisodeExtraInfo episodeComponentData;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        long jLongValue = 0;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        String string = null;
        InterfaceC1591810rPs roomDataContext = iRoomContextService.getRoomDataContext(null, id);
        if (roomDataContext != null) {
            InterfaceC1162204Zt<Long> cameraId = roomDataContext.getCameraId();
            if (cameraId == null || cameraId.getValue().longValue() != 0) {
                InterfaceC1162204Zt<Long> cameraId2 = roomDataContext.getCameraId();
                if (cameraId2 != null) {
                    value = cameraId2.getValue();
                } else {
                    value = null;
                }
                String strValueOf = String.valueOf(value);
                if (iRoom != null && (episodeComponentData = iRoom.getEpisodeComponentData()) != null) {
                    string = Long.valueOf(episodeComponentData.getDefaultCameraId()).toString();
                }
                if (!Intrinsics.areEqual(strValueOf, string)) {
                    InterfaceC1162204Zt<Long> cameraId3 = roomDataContext.getCameraId();
                    if (cameraId3 != null) {
                        jLongValue = cameraId3.getValue().longValue();
                    }
                    return LIZLLL(jLongValue, iRoom);
                }
            }
            return LJI(iRoom, bundle);
        }
        return LJI(iRoom, bundle);
    }

    @JvmStatic
    public static final boolean LIZJ(IRoom room, Long l) {
        Long lValueOf;
        List<? extends IVSCameraInfo> cameraInfos;
        Object next;
        C07P2 cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfoLIZ;
        IPaidLiveData paidLiveData;
        Intrinsics.checkNotNullParameter(room, "room");
        if (l == null || l.longValue() != 0) {
            IEpisodeExtraInfo episodeComponentData = room.getEpisodeComponentData();
            if (episodeComponentData != null) {
                lValueOf = Long.valueOf(episodeComponentData.getDefaultCameraId());
            } else {
                lValueOf = null;
            }
            if (!Intrinsics.areEqual(l, lValueOf)) {
                IEpisodeExtraInfo episodeComponentData2 = room.getEpisodeComponentData();
                if (episodeComponentData2 != null && (cameraInfos = episodeComponentData2.getCameraInfos()) != null) {
                    Iterator<T> it = cameraInfos.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) next;
                            if (iVSCameraInfo.isPaidCamera()) {
                                long cameraId = iVSCameraInfo.getCameraId();
                                if (l != null && cameraId == l.longValue()) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IVSCameraInfo iVSCameraInfo2 = (IVSCameraInfo) next;
                    if (iVSCameraInfo2 != null && iVSCameraInfo2.getCameraPaidInfo() != null && ((cameraPaidInfo = iVSCameraInfo2.getCameraPaidInfo()) == null || (paidLiveCamBaseInfoLIZ = cameraPaidInfo.LIZ()) == null || paidLiveCamBaseInfoLIZ.e != 0)) {
                        return true;
                    }
                }
                return false;
            }
        }
        if (room.isPaidRoom() && ((paidLiveData = room.getPaidLiveData()) == null || paidLiveData.getViewRight() != 0)) {
            return true;
        }
        return false;
    }
}
