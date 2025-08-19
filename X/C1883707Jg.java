package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MultiCameraBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883707Jg {
    public static final /* synthetic */ int LIZ = 0;

    public static VSCameraInfo LIZJ(DataCenter dataCenter) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) != null) {
            jLongValue = interfaceC1162204ZtCameraId.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        return LJII(jLongValue, dataCenter);
    }

    public static boolean LJFF(DataCenter dataCenter) {
        IRoom iRoomLJ;
        Long value = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null) {
            return false;
        }
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId();
        if (interfaceC1162204ZtCameraId != null) {
            value = interfaceC1162204ZtCameraId.getValue();
        }
        return LJ(iRoomLJ, value);
    }

    @JvmStatic
    public static final boolean LJIIIZ(IRoom iRoom) {
        boolean zMg;
        if (iRoom != null) {
            zMg = C07NN.LIZ(iRoom.getRoomId(), null).mg(PaidSceneEnum.PAID_PRIVILEGE_CAMERA);
        } else {
            zMg = false;
        }
        if (!C1883907Ji.LIZJ(iRoom) && (!zMg || !RoomKt.LIZ(iRoom))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(DataCenter dataCenter) {
        IRoom iRoomLJ;
        boolean z;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL2;
        if (dataCenter == null || (iRoomLJ = C1883907Ji.LJ(dataCenter)) == null) {
            return false;
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && ((C1883507Je.LIZ.booleanValue() && C1883507Je.LIZJ(dataCenter)) || (AnonymousClass0701.LIZLLL().LJIJ(dataCenter) && (!PadConfigUtils.LIZJ() ? !((!DataCenterExtensionsKt.LIZLLL(dataCenter, true) || (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) == null || !interfaceC1162204ZtLJJIL.getValue().booleanValue()) && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) : !(!OrientationUtils.LJIIL() && ((interfaceC1162204ZtLJJIL2 = c07jvLJIJI.LJJIL()) == null || !interfaceC1162204ZtLJJIL2.getValue().booleanValue())))))) {
            z = true;
        } else {
            z = false;
        }
        if (!RoomKt.LIZ(iRoomLJ) && !C1883907Ji.LIZIZ(iRoomLJ)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        Long value;
        IRoom iRoomLJ;
        Long lValueOf = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null || (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) == null || interfaceC1162204ZtCameraId.getValue().longValue() <= 0) {
            return false;
        }
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId2 = c07jvLJIJI.cameraId();
        if (interfaceC1162204ZtCameraId2 != null) {
            value = interfaceC1162204ZtCameraId2.getValue();
        } else {
            value = null;
        }
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ);
        if (episodeExtraInfoLIZ != null) {
            lValueOf = Long.valueOf(episodeExtraInfoLIZ.defaultCameraId);
        }
        if (Intrinsics.areEqual(value, lValueOf)) {
            return false;
        }
        return true;
    }

    public static String LJI(IRoom iRoom) {
        VSLinkedRoomInfo vSLinkedRoomInfo;
        String title;
        String str;
        MultiCameraBasicInfo multiCameraBasicInfo;
        String name;
        if (iRoom != null) {
            if (RoomKt.LIZ(iRoom) && C1883907Ji.LIZIZ(iRoom)) {
                EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom);
                if (episodeExtraInfoLIZ != null && (multiCameraBasicInfo = episodeExtraInfoLIZ.multiCameraBasicInfo) != null && (name = multiCameraBasicInfo.getName()) != null) {
                    return name;
                }
            } else if (RoomKt.LIZ(iRoom)) {
                EpisodeExtraInfo episodeExtraInfoLIZ2 = C1883907Ji.LIZ(iRoom);
                if (episodeExtraInfoLIZ2 != null && (str = episodeExtraInfoLIZ2.cameraInfosTableTitle) != null) {
                    return str;
                }
            } else {
                if (C1883907Ji.LIZIZ(iRoom)) {
                    EpisodeExtraInfo episodeExtraInfoLIZ3 = C1883907Ji.LIZ(iRoom);
                    if (episodeExtraInfoLIZ3 != null && (vSLinkedRoomInfo = episodeExtraInfoLIZ3.vsLinkedRoomInfo) != null && (title = vSLinkedRoomInfo.getTitle()) != null) {
                        return title;
                    }
                    return "相关直播";
                }
                return "";
            }
            return "多机位";
        }
        return "";
    }

    public static VSCameraInfo LIZ(IRoom iRoom) {
        long j;
        String str;
        long jLongValue;
        long matchId;
        List<Long> listEmptyList;
        List<Long> listEmptyList2;
        MainCameraMatchInfo mainCameraMatchInfo;
        MainCameraMatchInfo mainCameraMatchInfo2;
        MainCameraMatchInfo mainCameraMatchInfo3;
        MainCameraMatchInfo mainCameraMatchInfo4;
        Long l;
        IImageModel iImageModel;
        IImageModel iImageModel2 = null;
        if (iRoom == null) {
            return null;
        }
        VSCameraInfo vSCameraInfo = new VSCameraInfo();
        EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom);
        long contentId = 0;
        if (episodeExtraInfoLIZ != null) {
            j = episodeExtraInfoLIZ.defaultCameraId;
        } else {
            j = 0;
        }
        vSCameraInfo.cameraId = j;
        vSCameraInfo.cameraIdStr = String.valueOf(j);
        EpisodeExtraInfo episodeExtraInfoLIZ2 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ2 == null || (str = episodeExtraInfoLIZ2.mainCameraTitle) == null) {
            EpisodeExtraInfo episodeExtraInfoLIZ3 = C1883907Ji.LIZ(iRoom);
            if (episodeExtraInfoLIZ3 != null) {
                str = episodeExtraInfoLIZ3.title;
            } else {
                str = null;
            }
        }
        vSCameraInfo.title = str;
        EpisodeExtraInfo episodeExtraInfoLIZ4 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ4 != null && (iImageModel = episodeExtraInfoLIZ4.mainCameraCover) != null) {
            iImageModel2 = iImageModel;
        } else {
            EpisodeExtraInfo episodeExtraInfoLIZ5 = C1883907Ji.LIZ(iRoom);
            if (episodeExtraInfoLIZ5 != null) {
                iImageModel2 = episodeExtraInfoLIZ5.cover;
            }
        }
        vSCameraInfo.cover = iImageModel2;
        vSCameraInfo.verticalCover = iRoom.getCover();
        vSCameraInfo.streamUrl = iRoom.getStreamUrl();
        vSCameraInfo.style = C1786106sK.LIZIZ(iRoom);
        EpisodeExtraInfo episodeExtraInfoLIZ6 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ6 != null && (l = episodeExtraInfoLIZ6.groupId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        vSCameraInfo.groupId = jLongValue;
        CameraMatchInfo cameraMatchInfo = new CameraMatchInfo();
        EpisodeExtraInfo episodeExtraInfoLIZ7 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ7 != null && (mainCameraMatchInfo4 = episodeExtraInfoLIZ7.mainCameraMatchInfo) != null) {
            matchId = mainCameraMatchInfo4.getMatchId();
        } else {
            matchId = 0;
        }
        cameraMatchInfo.setMatchId(matchId);
        EpisodeExtraInfo episodeExtraInfoLIZ8 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ8 != null && (mainCameraMatchInfo3 = episodeExtraInfoLIZ8.mainCameraMatchInfo) != null) {
            contentId = mainCameraMatchInfo3.getContentId();
        }
        cameraMatchInfo.setContentId(contentId);
        EpisodeExtraInfo episodeExtraInfoLIZ9 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ9 == null || (mainCameraMatchInfo2 = episodeExtraInfoLIZ9.mainCameraMatchInfo) == null || (listEmptyList = mainCameraMatchInfo2.getEventId()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        cameraMatchInfo.setEventId(listEmptyList);
        EpisodeExtraInfo episodeExtraInfoLIZ10 = C1883907Ji.LIZ(iRoom);
        if (episodeExtraInfoLIZ10 == null || (mainCameraMatchInfo = episodeExtraInfoLIZ10.mainCameraMatchInfo) == null || (listEmptyList2 = mainCameraMatchInfo.getHideTabIds()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        cameraMatchInfo.setHideTabIds(listEmptyList2);
        vSCameraInfo.cameraMatchInfo = cameraMatchInfo;
        return vSCameraInfo;
    }

    public static boolean LJ(IRoom iRoom, Long l) {
        VSCameraInfo vSCameraInfoLJIIIIZZ;
        long j;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        if (l != null && (vSCameraInfoLJIIIIZZ = LJIIIIZZ(l.longValue(), iRoom)) != null) {
            if (iRoom != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom)) != null) {
                j = episodeExtraInfoLIZ.defaultCameraId;
            } else {
                j = 0;
            }
            if (l.longValue() != j && vSCameraInfoLJIIIIZZ.isMatchCamera()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static VSCameraInfo LJII(long j, DataCenter dataCenter) {
        IRoom iRoomLJ;
        VSCameraInfo vSCameraInfo;
        List<VSCameraInfo> list;
        Object next;
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && LIZLLL(dataCenter)) {
            EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ);
            if (episodeExtraInfoLIZ != null && (list = episodeExtraInfoLIZ.cameraInfos) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((VSCameraInfo) next).cameraId == j) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                vSCameraInfo = (VSCameraInfo) next;
            } else {
                vSCameraInfo = null;
            }
            if (vSCameraInfo instanceof VSCameraInfo) {
                return vSCameraInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo LJIIIIZZ(long r9, com.bytedance.android.livesdkapi.depend.model.live.IRoom r11) {
        /*
            r8 = 0
            if (r11 != 0) goto L4
            return r8
        L4:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r6 = X.C1883907Ji.LIZ(r11)
            if (r6 == 0) goto La2
            boolean r0 = com.bytedance.android.livesdkapi.depend.model.live.RoomKt.LIZ(r11)
            if (r0 != 0) goto L15
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = LIZ(r11)
            return r0
        L15:
            long r1 = r6.defaultCameraId
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto L9d
            r2 = 0
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 == 0) goto L9d
            long r4 = r6.id
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 == 0) goto L9d
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r6.cameraInfos
            if (r0 == 0) goto L96
            java.util.Iterator r7 = r0.iterator()
        L2f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r5 = r7.next()
            r0 = r5
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r0
            long r0 = r0.cameraId
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 != 0) goto L2f
        L42:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r5 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r5
            if (r5 == 0) goto L96
            com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo r0 = r5.cameraMatchInfo
            if (r0 != 0) goto L8a
            com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo r4 = new com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo
            r4.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo r0 = r6.mainCameraMatchInfo
            if (r0 == 0) goto L91
            long r0 = r0.getContentId()
        L57:
            r4.setContentId(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo r0 = r6.mainCameraMatchInfo
            if (r0 == 0) goto L62
            long r2 = r0.getMatchId()
        L62:
            r4.setMatchId(r2)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo r0 = r6.mainCameraMatchInfo
            if (r0 == 0) goto L6f
            java.util.List r0 = r0.getEventId()
            if (r0 != 0) goto L73
        L6f:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L73:
            r4.setEventId(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo r0 = r6.mainCameraMatchInfo
            if (r0 == 0) goto L80
            java.util.List r0 = r0.getHideTabIds()
            if (r0 != 0) goto L84
        L80:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L84:
            r4.setHideTabIds(r0)
            r5.setCameraMathInfo(r4)
        L8a:
            boolean r0 = r5 instanceof com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo
            if (r0 == 0) goto L98
            if (r5 == 0) goto L98
            return r5
        L91:
            r0 = 0
            goto L57
        L94:
            r5 = r8
            goto L42
        L96:
            r5 = r8
            goto L8a
        L98:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = LIZ(r11)
            return r0
        L9d:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = LIZ(r11)
            return r0
        La2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1883707Jg.LJIIIIZZ(long, com.bytedance.android.livesdkapi.depend.model.live.IRoom):com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo");
    }
}
