package com.bytedance.android.livesdk.chatroom.utils;

import X.C04YF;
import X.C06VK;
import X.C079C;
import X.C1627510sLS;
import X.C1722406i3;
import X.C1722806i7;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.setting.SettingKeyUtils;
import com.bytedance.android.livesdk.config.LIVE_VR_USE_NEW_STYLE;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VrUtils {
    public static int LIZIZ;
    public static final VrUtils LIZ = new VrUtils();
    public static Integer LIZJ = 0;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(BuildConfig.VERSION_CODE));
    public static int LJ = -1;

    @JvmStatic
    public static final boolean LJ() {
        if (LJJIFFI(null) && C1722406i3.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF() {
        if (C1722806i7.LIZ.getValue().booleanValue()) {
            LIZ.getClass();
            if (!((Boolean) LIZLLL.getValue()).booleanValue()) {
                return false;
            }
        }
        if (LJJIFFI(null)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LJIIJ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String string;
        if (LJJIFFI(null)) {
            int i = LIZIZ;
            if (i > 0) {
                return String.valueOf(i);
            }
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (string = Integer.valueOf(value.getVRType()).toString()) != null) {
                return string;
            }
            return "0";
        }
        return "0";
    }

    @JvmStatic
    public static final boolean LJIILIIL() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        StreamUrl streamUrl;
        Map<String, LiveCoreSDKData.PullData> map;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ == null || (room = middlewareRoomContextLIZ.getRoom()) == null || (value = room.getValue()) == null || (streamUrl = value.getStreamUrl()) == null || (map = streamUrl.pullDatas) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, LiveCoreSDKData.PullData> entry : map.entrySet()) {
            if (entry.getValue().getKind() != 2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILL() {
        IRoom value;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(null, 0L)) != null && (room = roomDataContext2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!LJIJJ(value) || !LJJI() || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (interfaceC1162204ZtI5 = roomDataContext.i5()) == null || !interfaceC1162204ZtI5.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJI() {
        Room value;
        IRoom value2;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1162204Zt<Room> room2;
        if (((Boolean) SettingKeyUtils.LJ.getValue()).booleanValue() && LJJIFFI(null)) {
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
            if (middlewareRoomContextLIZ != null && (room2 = middlewareRoomContextLIZ.getRoom()) != null) {
                value = room2.getValue();
            } else {
                value = null;
            }
            if (LJIJJ(value)) {
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
                    value2 = room.getValue();
                } else {
                    value2 = null;
                }
                if (!LJJ(value2, null) && !PadConfigUtils.LIZJ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        if (LJIJI(dataCenter) && LJJI()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LJIIIZ(DataCenter dataCenter) {
        Integer num;
        if (dataCenter == null || (num = (Integer) dataCenter.get("data_screen_orientation", (String) 1)) == null) {
            return 1;
        }
        if (num.intValue() != 0 && num.intValue() != 6) {
            return 1;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LJIILJJIL(DataCenter dataCenter) {
        Integer num;
        if (dataCenter == null || (num = (Integer) dataCenter.get("cmd_multicamera_biz_type", (String) (-1))) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJJ(IRoom iRoom) {
        if (iRoom == null || !iRoom.isVrRoom() || !LJJIFFI(null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJJLI(DataCenter dataCenter) {
        IRoom iRoomMiddlewareRoom;
        if (dataCenter == null || (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || !iRoomMiddlewareRoom.isVrRoom() || !LJJIFFI(null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (((Boolean) dataCenter.get("cmd_vr_stream_enable", (String) Boolean.TRUE)).booleanValue() && LJJIFFI(null)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        if ((!C079C.LIZJ(dataCenter, true) && (!LJJI() || DataCenterMiddlewareExKt.middlewareRoom(dataCenter).isMediaRoom())) || DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) || !LJJIFFI(dataCenter) || !LJIJI(dataCenter)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJII(DataCenter dataCenter) {
        if (dataCenter != null && ((Boolean) dataCenter.get("data_hide_screen", (String) Boolean.FALSE)).booleanValue() && LJJIFFI(null) && LIVE_VR_USE_NEW_STYLE.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LJIIJJI(DataCenter dataCenter) {
        if (LJJIFFI(null)) {
            if (dataCenter != null) {
                if (LJIJI(dataCenter)) {
                    return String.valueOf(LIZJ);
                }
                if (LJIJ(dataCenter)) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
            Integer num = LIZJ;
            if (num != null && num.intValue() != 0) {
                return String.valueOf(LIZJ);
            }
            return String.valueOf(LIZIZ);
        }
        return "0";
    }

    @JvmStatic
    public static final boolean LJIJ(DataCenter dataCenter) {
        CameraInfo cameraInfo;
        boolean z;
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("cmd_current_camera_info", (String) null);
        if (!(obj instanceof CameraInfo) || (cameraInfo = (CameraInfo) obj) == null) {
            return false;
        }
        if (cameraInfo.getCameraScene() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (cameraInfo.getCameraType() == 1 || !z) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJIFFI(DataCenter dataCenter) {
        IRoom value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!LJJ(value, null) && !LJIJ(dataCenter) && LJ == 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        IBaseStreamUrl streamUrl;
        if ((iRoom == null || !iRoom.isVrRoom()) && !LJIILIIL()) {
            if (iRoom == null || (episodeComponentData = iRoom.getEpisodeComponentData()) == null || (cameraInfos = episodeComponentData.getCameraInfos()) == null) {
                return false;
            }
            for (Object obj : cameraInfos) {
                IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
                IBaseStreamUrl streamUrl2 = iVSCameraInfo.getStreamUrl();
                if ((streamUrl2 != null && streamUrl2.getVrType() == 1) || ((streamUrl = iVSCameraInfo.getStreamUrl()) != null && streamUrl.getVrType() == 2)) {
                    if (obj == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIL(IRoom iRoom) {
        List<? extends IVSCameraInfo> cameraInfos;
        IBaseStreamUrl streamUrl;
        if (LJJIFFI(null) && iRoom != null) {
            if (iRoom.isVrRoom()) {
                return true;
            }
            IEpisodeExtraInfo episodeComponentData = iRoom.getEpisodeComponentData();
            if (episodeComponentData != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
                for (Object obj : cameraInfos) {
                    IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
                    IBaseStreamUrl streamUrl2 = iVSCameraInfo.getStreamUrl();
                    if ((streamUrl2 != null && streamUrl2.getVrType() == 1) || ((streamUrl = iVSCameraInfo.getStreamUrl()) != null && streamUrl.getVrType() == 2)) {
                        if (obj != null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIJI(com.bytedance.ies.sdk.widgets.DataCenter r12) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJIJI(com.bytedance.ies.sdk.widgets.DataCenter):boolean");
    }

    @JvmStatic
    public static final boolean LJIILLIIL(DataCenter dataCenter, boolean z) {
        if (dataCenter == null) {
            return false;
        }
        if ((!z && C079C.LIZJ(dataCenter, true)) || !LIZLLL(dataCenter) || DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) || !LJJIFFI(null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIZILJ(DataCenter dataCenter, boolean z) {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        if (!LJIILLIIL(dataCenter, z) || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (interfaceC1162204ZtI5 = roomDataContext.i5()) == null || !interfaceC1162204ZtI5.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJ(IRoom iRoom, RoomContext roomContext) {
        InterfaceC1613830rzO roomExpService;
        InterfaceC1613830rzO roomExpService2;
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        if (iRoom == null) {
            return false;
        }
        if (!iRoom.isMergeVSRoom() && (!iRoom.isMediaRoom() || (episodeComponentData = iRoom.getEpisodeComponentData()) == null || (cameraInfos = episodeComponentData.getCameraInfos()) == null || !(!cameraInfos.isEmpty()))) {
            if (roomContext != null) {
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService == null || (roomExpService2 = iRoomContextService.getRoomExpService(roomContext)) == null || !roomExpService2.isMergeVSMediaRoom(iRoom)) {
                    return false;
                }
            } else {
                IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService2 == null || (roomExpService = iRoomContextService2.getRoomExpService(null, 0L)) == null || !roomExpService.isMergeVSMediaRoom(iRoom)) {
                    return false;
                }
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Room room, DataCenter dataCenter) {
        List<? extends IVSCameraInfo> cameraInfos;
        InterfaceC1591810rPs roomDataContext;
        Long value;
        Long lValueOf;
        Room roomSa;
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos2;
        IRoomAuthStatus cameraRoomAuth;
        IEpisodeExtraInfo episodeComponentData2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (room == null || room.getRoomAuthStatus() == null) {
            return false;
        }
        IRoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        Intrinsics.checkNotNullExpressionValue(roomAuthStatus, "getRoomAuthStatus(...)");
        IEpisodeExtraInfo episodeComponentData3 = room.getEpisodeComponentData();
        if (episodeComponentData3 != null && (cameraInfos = episodeComponentData3.getCameraInfos()) != null && (!cameraInfos.isEmpty())) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            Object obj = null;
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
                InterfaceC1162204Zt<Long> cameraId = roomDataContext.getCameraId();
                InterfaceC1162204Zt<Long> cameraId2 = roomDataContext.getCameraId();
                if (cameraId2 != null && cameraId2.getValue().longValue() > 0) {
                    InterfaceC1162204Zt<Long> cameraId3 = roomDataContext.getCameraId();
                    if (cameraId3 != null) {
                        value = cameraId3.getValue();
                    } else {
                        value = null;
                    }
                    Room roomSa2 = roomDataContext.Sa();
                    if (roomSa2 != null && (episodeComponentData2 = roomSa2.getEpisodeComponentData()) != null) {
                        lValueOf = Long.valueOf(episodeComponentData2.getDefaultCameraId());
                    } else {
                        lValueOf = null;
                    }
                    if (!Intrinsics.areEqual(value, lValueOf) && (roomSa = roomDataContext.Sa()) != null && (episodeComponentData = roomSa.getEpisodeComponentData()) != null && (cameraInfos2 = episodeComponentData.getCameraInfos()) != null) {
                        Iterator<T> it = cameraInfos2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) next;
                            if (cameraId != null && iVSCameraInfo.getCameraId() == cameraId.getValue().longValue()) {
                                obj = next;
                                break;
                            }
                        }
                        IVSCameraInfo iVSCameraInfo2 = (IVSCameraInfo) obj;
                        if (iVSCameraInfo2 != null && (cameraRoomAuth = iVSCameraInfo2.getCameraRoomAuth()) != null) {
                            roomAuthStatus = cameraRoomAuth;
                        }
                    }
                }
            } else {
                if (roomAuthStatus.getCastScreenExplicit() != 1) {
                    return false;
                }
                return true;
            }
        }
        if (roomAuthStatus.getCastScreenExplicit() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZ(List viewItems, CompositeDisposable compositeDisposable, RoomContext roomContext) {
        IRoomContextService iRoomContextService;
        InterfaceC1613830rzO roomExpService;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJI;
        Intrinsics.checkNotNullParameter(viewItems, "viewItems");
        if (LIVE_VR_USE_NEW_STYLE.INSTANCE.getValue().booleanValue() && LJJIFFI(null) && roomContext != null && (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomExpService = iRoomContextService.getRoomExpService(roomContext)) != null && (interfaceC1162204ZtLJIJI = roomExpService.LJIJI()) != null) {
            if (interfaceC1162204ZtLJIJI.getValue().booleanValue()) {
                LIZIZ(true, viewItems, roomContext);
            }
            RxUtilKt.LIZIZ(interfaceC1162204ZtLJIJI.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(viewItems, (List<C06VK>) roomContext, (C1627510sLS) 71), 345)), compositeDisposable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bb, code lost:
    
        r8.add(r3);
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(boolean r9, java.util.List<X.C06VK> r10, X.C1627510sLS r11) {
        /*
            java.lang.String r0 = "viewItems"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            if (r3 == 0) goto L108
            r1 = 0
            r0 = 0
            X.0rPs r3 = r3.getRoomDataContext(r0, r1)
            if (r3 == 0) goto L108
            kotlin.Lazy r1 = com.bytedance.android.livesdk.chatroom.setting.SettingKeyUtils.LIZIZ
            java.lang.Object r2 = r1.getValue()
            java.lang.String r1 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            if (r1 == 0) goto L108
            boolean r1 = LJJIFFI(r0)
            if (r1 == 0) goto L108
            if (r11 == 0) goto L108
            X.04Zt r1 = r3.getRoom()
            if (r1 == 0) goto L3f
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
        L3f:
            boolean r0 = LJIIL(r0)
            if (r0 != 0) goto L46
            return
        L46:
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L4d
            return
        L4d:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r0 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r0
            if (r0 == 0) goto L108
            X.0rzO r0 = r0.getRoomExpService(r11)
            if (r0 == 0) goto L108
            X.04Zy r0 = r0.LJJII()
            if (r0 == 0) goto L108
            java.lang.Object r8 = r0.getValue()
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            if (r8 == 0) goto L108
            if (r9 == 0) goto Lbf
            java.lang.String r7 = "add"
        L6f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Before "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r6 = ", vrCleanModeAnchorViews has "
            r1.append(r6)
            int r0 = r8.size()
            r1.append(r0)
            java.lang.String r5 = " item(s)."
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "VrUtils"
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            if (r9 == 0) goto Lc2
            java.util.Iterator r9 = r10.iterator()
        L9b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r3 = r9.next()
            java.util.Iterator r2 = r8.iterator()
        La9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto La9
            if (r1 != 0) goto L9b
        Lbb:
            r8.add(r3)
            goto L9b
        Lbf:
            java.lang.String r7 = "remove"
            goto L6f
        Lc2:
            java.util.Iterator r3 = r10.iterator()
        Lc6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r2 = r3.next()
            java.util.Iterator r1 = r8.iterator()
        Ld4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc6
            java.lang.Object r0 = r1.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Ld4
            r1.remove()
            goto Ld4
        Le8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "After "
            r1.append(r0)
            r1.append(r7)
            r1.append(r6)
            int r0 = r8.size()
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
        L108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.VrUtils.LIZIZ(boolean, java.util.List, X.0sLS):void");
    }
}
