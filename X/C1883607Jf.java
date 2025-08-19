package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraPanelEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883607Jf implements InterfaceC1876707Go, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LIZ(DataCenter dataCenter) {
        return C1883707Jg.LIZLLL(dataCenter);
    }

    @Override // X.InterfaceC1876707Go
    public final VSCameraInfo LJIILLIIL(DataCenter dataCenter) {
        return C1883707Jg.LIZJ(dataCenter);
    }

    @Override // X.InterfaceC1876707Go
    public final VSCameraInfo LJIJJ(IRoom iRoom) {
        return C1883707Jg.LIZ(iRoom);
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJJIFFI(DataCenter dataCenter) {
        return C1883707Jg.LIZIZ(dataCenter);
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJIIJJI(DataCenter dataCenter) {
        VSCameraInfo vSCameraInfoLIZJ = C1883707Jg.LIZJ(dataCenter);
        if (vSCameraInfoLIZJ != null && vSCameraInfoLIZJ.cameraType == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1876707Go
    public final void LJIILIIL(DataCenter dataCenter) {
        Integer numValueOf;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            MultiCameraPanelEvent multiCameraPanelEvent = MultiCameraPanelEvent.LIZIZ;
            c1631206KdLIZ.LIZIZ(MultiCameraPanelEvent.LIZJ);
        }
    }

    @Override // X.InterfaceC1876707Go
    public final long LIZIZ(DataCenter dataCenter) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MainCameraMatchInfo mainCameraMatchInfo;
        CameraMatchInfo cameraMatchInfo;
        VSCameraInfo vSCameraInfoLIZJ = C1883707Jg.LIZJ(dataCenter);
        if (vSCameraInfoLIZJ != null && (cameraMatchInfo = vSCameraInfoLIZJ.cameraMatchInfo) != null) {
            return cameraMatchInfo.getMatchId();
        }
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (mainCameraMatchInfo = episodeExtraInfoLIZ.mainCameraMatchInfo) != null) {
            return mainCameraMatchInfo.getMatchId();
        }
        return 0L;
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJFF(DataCenter dataCenter) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) != null) {
            jLongValue = interfaceC1162204ZtCameraId.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        VSCameraInfo vSCameraInfoLJII = C1883707Jg.LJII(jLongValue, dataCenter);
        if (vSCameraInfoLJII != null && vSCameraInfoLJII.isPaidCamera()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJIILL(DataCenter dataCenter) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        IBaseStreamUrl iBaseStreamUrl;
        IRoom iRoomLJ = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null || (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) == null) {
            return false;
        }
        long jLongValue = interfaceC1162204ZtCameraId.getValue().longValue();
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        }
        VSCameraInfo vSCameraInfoLJIIIIZZ = C1883707Jg.LJIIIIZZ(jLongValue, iRoomLJ);
        if (vSCameraInfoLJIIIIZZ == null) {
            return false;
        }
        IBaseStreamUrl iBaseStreamUrl2 = vSCameraInfoLJIIIIZZ.streamUrl;
        if ((iBaseStreamUrl2 == null || iBaseStreamUrl2.getVrType() != 1) && ((iBaseStreamUrl = vSCameraInfoLJIIIIZZ.streamUrl) == null || iBaseStreamUrl.getVrType() != 2)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1876707Go
    public final VSCameraInfo LJIIZILJ(Room room) {
        VSCameraInfo vSCameraInfo;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        List<VSCameraInfo> list;
        Object next;
        if (room != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(room)) != null && (list = episodeExtraInfoLIZ.cameraInfos) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    VSCameraInfo vSCameraInfo2 = (VSCameraInfo) next;
                    if (vSCameraInfo2.isPaidCamera() && !vSCameraInfo2.viewRight()) {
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
        if (!(vSCameraInfo instanceof VSCameraInfo)) {
            return null;
        }
        return vSCameraInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r7 != null) goto L26;
     */
    @Override // X.InterfaceC1876707Go
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl LJJI(com.bytedance.ies.sdk.widgets.DataCenter r11) {
        /*
            r10 = this;
            r7 = 0
            r0 = 0
            X.07JV r9 = X.AnonymousClass0701.LJIJI(r11, r0)
            if (r11 == 0) goto L50
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r8 = X.C1883907Ji.LJ(r11)
            if (r8 == 0) goto L51
            boolean r0 = X.C1883707Jg.LIZLLL(r11)
            if (r0 == 0) goto L51
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = X.C1883907Ji.LIZ(r8)
            if (r0 == 0) goto L5c
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r0.cameraInfos
            if (r0 == 0) goto L5c
            java.util.Iterator r6 = r0.iterator()
        L22:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r5 = r6.next()
            r1 = r5
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r1
            if (r9 == 0) goto L22
            X.04Zt r0 = r9.cameraId()
            if (r0 == 0) goto L22
            long r3 = r1.cameraId
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L22
            r7 = r5
        L48:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r7 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r7
            if (r7 == 0) goto L5c
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r7 = r7.streamUrl
            if (r7 == 0) goto L5c
        L50:
            return r7
        L51:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = X.C1883907Ji.LJ(r11)
            if (r0 == 0) goto L50
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r7 = r0.getStreamUrl()
            return r7
        L5c:
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r7 = r8.getStreamUrl()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1883607Jf.LJJI(com.bytedance.ies.sdk.widgets.DataCenter):com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl");
    }

    @Override // X.InterfaceC1876707Go
    public final C1886707Kk LJII(DataCenter dataCenter) {
        boolean z;
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MainCameraMatchInfo mainCameraMatchInfo;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        CameraMatchInfo cameraMatchInfo;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId2;
        VSCameraInfo vSCameraInfoLIZJ = C1883707Jg.LIZJ(dataCenter);
        int i = 0;
        if (vSCameraInfoLIZJ != null && vSCameraInfoLIZJ.cameraType == 2) {
            z = true;
        } else {
            z = false;
        }
        Long value = null;
        if (z) {
            VSCameraInfo vSCameraInfoLIZJ2 = C1883707Jg.LIZJ(dataCenter);
            if (vSCameraInfoLIZJ2 != null && (cameraMatchInfo = vSCameraInfoLIZJ2.cameraMatchInfo) != null) {
                long matchId = cameraMatchInfo.getMatchId();
                List<Long> eventId = cameraMatchInfo.getEventId();
                long contentId = cameraMatchInfo.getContentId();
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
                if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId2 = c07jvLJIJI.cameraId()) != null) {
                    value = interfaceC1162204ZtCameraId2.getValue();
                }
                return new C1886707Kk(matchId, eventId, contentId, value, vSCameraInfoLIZJ2.cameraType);
            }
        } else if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (mainCameraMatchInfo = episodeExtraInfoLIZ.mainCameraMatchInfo) != null) {
            long matchId2 = mainCameraMatchInfo.getMatchId();
            List<Long> eventId2 = mainCameraMatchInfo.getEventId();
            long contentId2 = mainCameraMatchInfo.getContentId();
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI2 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI2.cameraId()) != null) {
                value = interfaceC1162204ZtCameraId.getValue();
            }
            VSCameraInfo vSCameraInfoLIZJ3 = C1883707Jg.LIZJ(dataCenter);
            if (vSCameraInfoLIZJ3 != null) {
                i = vSCameraInfoLIZJ3.cameraType;
            }
            return new C1886707Kk(matchId2, eventId2, contentId2, value, i);
        }
        return null;
    }

    @Override // X.InterfaceC1876707Go
    public final VSCameraInfo LIZLLL(long j, DataCenter dataCenter) {
        return C1883707Jg.LJII(j, dataCenter);
    }

    @Override // X.InterfaceC1876707Go
    public final VSCameraInfo LJIILJJIL(long j, Room room) {
        return C1883707Jg.LJIIIIZZ(j, room);
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJJII(Room room, Long l) {
        return C1883707Jg.LJ(room, l);
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJIIJ(long j, long j2) {
        if (j > 0 && j != j2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJIL(long j, DataCenter dataCenter) {
        VSCameraInfo vSCameraInfoLJII = C1883707Jg.LJII(j, dataCenter);
        if (vSCameraInfoLJII != null && vSCameraInfoLJII.isPaidCamera()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1876707Go
    public final long LJIJI(IRoom iRoom, Long l) {
        long jLongValue;
        if (!RoomKt.LIZ(iRoom)) {
            return 0L;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        VSCameraInfo vSCameraInfoLJIIIIZZ = C1883707Jg.LJIIIIZZ(jLongValue, iRoom);
        if (vSCameraInfoLJIIIIZZ == null) {
            return 0L;
        }
        return vSCameraInfoLJIIIIZZ.groupId;
    }

    @Override // X.InterfaceC1876707Go
    public final List<Long> LJIIIZ(IRoom iRoom, DataCenter dataCenter) {
        long jLongValue;
        CameraMatchInfo cameraMatchInfo;
        List<Long> hideTabIds;
        Long l;
        if (iRoom == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (dataCenter != null && (l = (Long) dataCenter.get("cmd_vs_room_enter_in_cameraid")) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        VSCameraInfo vSCameraInfoLJIIIIZZ = C1883707Jg.LJIIIIZZ(jLongValue, iRoom);
        if (vSCameraInfoLJIIIIZZ != null && (cameraMatchInfo = vSCameraInfoLJIIIIZZ.cameraMatchInfo) != null && (hideTabIds = cameraMatchInfo.getHideTabIds()) != null) {
            return hideTabIds;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1876707Go
    public final String LJIJ(long j, IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        if (iRoom != null && (episodeComponentData = iRoom.getEpisodeComponentData()) != null && episodeComponentData.getDefaultCameraId() == j) {
            return "major";
        }
        VSCameraInfo vSCameraInfoLJIIIIZZ = C1883707Jg.LJIIIIZZ(j, iRoom);
        if (vSCameraInfoLJIIIIZZ != null && vSCameraInfoLJIIIIZZ.isMatchCamera()) {
            return "others_game";
        }
        return "others";
    }

    @Override // X.InterfaceC1876707Go
    public final void LJJ(DataCenter dataCenter, Map<String, String> map) {
        String string;
        IRoom iRoomLJ;
        IEpisodeExtraInfo episodeComponentData;
        IRoom iRoomLJ2;
        IRoom iRoomLJ3;
        String title;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLJJJIL;
        String str;
        Intrinsics.checkNotNullParameter(map, "map");
        VSCameraInfo vSCameraInfoLIZJ = C1883707Jg.LIZJ(dataCenter);
        String str2 = "";
        if (vSCameraInfoLIZJ != null) {
            String str3 = vSCameraInfoLIZJ.title;
            if (str3 != null) {
                str2 = str3;
            }
            map.put("vs_machine_title", str2);
            map.put("vs_machine_id", vSCameraInfoLIZJ.cameraIdStr);
            if (vSCameraInfoLIZJ.isMatchCamera()) {
                str = "others_game";
            } else {
                str = "others";
            }
            map.put("vs_machine_type", str);
            if (vSCameraInfoLIZJ.isPaidCamera()) {
                C07NN.LIZLLL(dataCenter).LIZJ().LJIILL(vSCameraInfoLIZJ, map);
            }
        } else {
            if (dataCenter != null && (((iRoomLJ2 = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ2)) != null && (title = episodeExtraInfoLIZ.title) != null) || ((iRoomLJ3 = C1883907Ji.LJ(dataCenter)) != null && (title = iRoomLJ3.getTitle()) != null))) {
                str2 = title;
            }
            map.put("vs_machine_title", str2);
            if (dataCenter == null || (iRoomLJ = C1883907Ji.LJ(dataCenter)) == null || (episodeComponentData = iRoomLJ.getEpisodeComponentData()) == null || (string = Long.valueOf(episodeComponentData.getDefaultCameraId()).toString()) == null) {
                string = "0";
            }
            map.put("vs_machine_id", string);
            map.put("vs_machine_type", "major");
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJJIL = c07jvLJIJI.LJJJIL()) != null) {
            map.put("platform", interfaceC1162204ZtLJJJIL.getValue());
        }
    }

    @Override // X.InterfaceC1876707Go
    public final void LIZJ(List<Long> list, long j, long j2, DataCenter dataCenter) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MainCameraMatchInfo mainCameraMatchInfo;
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (mainCameraMatchInfo = episodeExtraInfoLIZ.mainCameraMatchInfo) != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            mainCameraMatchInfo.setEventId(list);
            mainCameraMatchInfo.setContentId(j);
            mainCameraMatchInfo.setMatchId(j2);
        }
    }

    @Override // X.InterfaceC1876707Go
    public final boolean LJIIIIZZ(long j, Long l, IRoom iRoom, boolean z) {
        boolean z2 = false;
        if (j <= 0 || ((l != null && j == l.longValue()) || (!C1883707Jg.LJ(iRoom, Long.valueOf(j)) && z))) {
            z2 = true;
        }
        return !z2;
    }
}
