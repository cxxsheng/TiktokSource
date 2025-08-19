package X;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0761, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0761 {
    public static final AnonymousClass0761 LIZ = new AnonymousClass0761();

    public final void LIZJ(VSJumpCameraEvent event, DataCenter dataCenter) {
        IEpisodeExtraInfo episodeComponentData;
        IBaseStreamUrl streamUrl;
        Intrinsics.checkNotNullParameter(event, "event");
        if (dataCenter != null) {
            int i = 1;
            if (event.getStreamUrl() != null) {
                IBaseStreamUrl streamUrl2 = event.getStreamUrl();
                if (streamUrl2 != null) {
                    streamUrl2.validatePullUrl();
                }
                IBaseStreamUrl streamUrl3 = event.getStreamUrl();
                if (streamUrl3 != null && streamUrl3.hasLiveCoreSDKData() && (streamUrl = event.getStreamUrl()) != null) {
                    streamUrl.validateMultiPullData();
                    return;
                }
                return;
            }
            Object obj = null;
            IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            if (iRoom == null || (episodeComponentData = iRoom.getEpisodeComponentData()) == null) {
                return;
            }
            if (event.getCameraId() == episodeComponentData.getDefaultCameraId()) {
                event.setStyle(C1786106sK.LIZIZ(iRoom));
                if (event.getStyle() == 0) {
                    IBaseStreamUrl streamUrl4 = iRoom.getStreamUrl();
                    if (streamUrl4 == null || streamUrl4.getStreamOrientation() != 2) {
                        i = 2;
                    }
                    event.setStyle(i);
                }
                event.setStreamUrl(iRoom.getStreamUrl());
                return;
            }
            List<? extends IVSCameraInfo> cameraInfos = episodeComponentData.getCameraInfos();
            if (cameraInfos == null) {
                return;
            }
            Iterator<T> it = cameraInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((IVSCameraInfo) next).getCameraId() == event.getCameraId()) {
                    obj = next;
                    break;
                }
            }
            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
            if (iVSCameraInfo == null) {
                return;
            }
            event.setStyle(C1786106sK.LIZ(iVSCameraInfo));
            event.setStreamUrl((IBaseStreamUrl) ModelUtilsKt.LIZ(IBaseStreamUrl.class, iVSCameraInfo.getStreamUrl()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055 A[PHI: r13
      0x0055: PHI (r13v8 java.lang.String) = (r13v6 java.lang.String), (r13v9 java.lang.String) binds: [B:25:0x0053, B:22:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9 A[PHI: r13
      0x00d9: PHI (r13v3 java.lang.String) = (r13v1 java.lang.String), (r13v5 java.lang.String) binds: [B:51:0x00d7, B:49:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.ugc.live.sdk.message.interfaces.IMessageManager r18, com.bytedance.ies.sdk.widgets.DataCenter r19) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0761.LIZ(com.ss.ugc.live.sdk.message.interfaces.IMessageManager, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public final void LIZLLL(RoomSession roomSession, Room room, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJ;
        List<? extends IVSCameraInfo> cameraInfos;
        if (room == null || roomSession == null) {
            return;
        }
        IEpisodeExtraInfo episodeComponentData = room.getEpisodeComponentData();
        if (episodeComponentData != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
            Iterator<T> it = cameraInfos.iterator();
            while (it.hasNext()) {
                IBaseStreamUrl iBaseStreamUrl = (IBaseStreamUrl) ModelUtilsKt.LIZ(IBaseStreamUrl.class, ((IVSCameraInfo) it.next()).getStreamUrl());
                if (iBaseStreamUrl != null) {
                    iBaseStreamUrl.validatePullUrl();
                    if (iBaseStreamUrl.getLiveCoreSDKData() != null) {
                        iBaseStreamUrl.validateMultiPullData();
                    }
                }
            }
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJIJJ = c07jvLJIJI.LJIJJ()) != null) {
            interfaceC1162204ZtLJIJJ.setValue(Boolean.FALSE);
        }
    }

    public final void LIZIZ(RoomSession roomSession, IRoom iRoom, DataCenter dataCenter) {
        long jLongValue;
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        Object next;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        List<? extends IVSCameraInfo> cameraInfos2;
        Object next2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId2;
        List<? extends IVSCameraInfo> cameraInfos3;
        IBaseStreamUrl iBaseStreamUrl;
        if (iRoom == null || roomSession == null) {
            return;
        }
        IEpisodeExtraInfo episodeComponentData2 = iRoom.getEpisodeComponentData();
        if (episodeComponentData2 != null && (cameraInfos3 = episodeComponentData2.getCameraInfos()) != null) {
            Iterator<T> it = cameraInfos3.iterator();
            while (it.hasNext()) {
                IBaseStreamUrl streamUrl = ((IVSCameraInfo) it.next()).getStreamUrl();
                if (streamUrl != null && (iBaseStreamUrl = (IBaseStreamUrl) ModelUtilsKt.LIZ(IBaseStreamUrl.class, streamUrl)) != null) {
                    iBaseStreamUrl.validatePullUrl();
                    if (iBaseStreamUrl.getLiveCoreSDKData() != null) {
                        iBaseStreamUrl.validateMultiPullData();
                    }
                }
            }
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId2 = c07jvLJIJI.cameraId()) != null) {
            jLongValue = interfaceC1162204ZtCameraId2.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        int iLIZIZ = C1786106sK.LIZIZ(iRoom);
        boolean z = true;
        if (jLongValue > 0 && RoomKt.LIZ(iRoom)) {
            IEpisodeExtraInfo episodeComponentData3 = iRoom.getEpisodeComponentData();
            if (episodeComponentData3 != null && (cameraInfos2 = episodeComponentData3.getCameraInfos()) != null) {
                Iterator<T> it2 = cameraInfos2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (((IVSCameraInfo) next2).getCameraId() == jLongValue) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) next2;
                if (iVSCameraInfo != null) {
                    iLIZIZ = C1786106sK.LIZ(iVSCameraInfo);
                }
            }
        } else if (RoomKt.LIZ(iRoom)) {
            long defaultCameraId = roomSession.getDefaultCameraId();
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI2 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI2.cameraId()) != null) {
                interfaceC1162204ZtCameraId.setValue(Long.valueOf(defaultCameraId));
            }
            IEpisodeExtraInfo episodeComponentData4 = iRoom.getEpisodeComponentData();
            if ((episodeComponentData4 == null || defaultCameraId != episodeComponentData4.getDefaultCameraId()) && (episodeComponentData = iRoom.getEpisodeComponentData()) != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
                Iterator<T> it3 = cameraInfos.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (((IVSCameraInfo) next).getCameraId() == defaultCameraId) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IVSCameraInfo iVSCameraInfo2 = (IVSCameraInfo) next;
                if (iVSCameraInfo2 != null) {
                    iLIZIZ = C1786106sK.LIZ(iVSCameraInfo2);
                }
            }
        }
        C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI3 != null && (interfaceC1162204ZtLJJIL = c07jvLJIJI3.LJJIL()) != null) {
            if (iLIZIZ != 2) {
                z = false;
            }
            interfaceC1162204ZtLJJIL.setValue(Boolean.valueOf(z));
        }
    }
}
