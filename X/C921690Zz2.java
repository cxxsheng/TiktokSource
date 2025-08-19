package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.api.ILoggerDepend;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0Zz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921690Zz2 extends AbstractC1816306xC<Room> implements IMiddlewareRoomFilter<Room> {
    public final C651402Zh<Long, Room> LJ;
    public String LJFF;
    public String LJI;
    public CameraInfo LJII;
    public boolean LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public Pair<String, String> LJIILJJIL;
    public String LJIIIIZZ = "non_6dof";
    public String LJIIL = "0";
    public String LJIILIIL = "";
    public final Map<String, String> LIZIZ = Collections.synchronizedMap(new HashMap());
    public final Map<String, String> LIZJ = Collections.synchronizedMap(new HashMap());
    public final Map<Long, Room> LIZLLL = Collections.synchronizedMap(new HashMap());

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final boolean isPrivacy() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void LIZ() {
        this.LJIIIIZZ = "6dof";
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final String getCurrentUserIdStr() {
        return String.valueOf(this.LJI);
    }

    public C921690Zz2() {
        C279520Aqh c279520Aqh = C279520Aqh.LIZ;
        if (c279520Aqh.getValue().LIZ()) {
            int iLIZIZ = c279520Aqh.getValue().LIZIZ();
            this.LJ = new C651402Zh<>(iLIZIZ <= 0 ? 50 : iLIZIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void setCurrentCameraInfo(CameraInfo cameraInfo) {
        this.LJII = cameraInfo;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void setCurrentVrType(String str) {
        this.LJIIL = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void setRoomId(String str) {
        this.LJFF = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void LIZIZ(Map<String, String> map) {
        LJI(null, map);
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final String getRoomLogPb(String str) {
        if (this.LIZIZ.containsKey(str)) {
            return this.LIZIZ.get(str);
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final String getRoomRequestId(String str) {
        if (this.LIZJ.containsKey(str)) {
            return this.LIZJ.get(str);
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final Room getRoomById(long j) {
        C651402Zh<Long, Room> c651402Zh = this.LJ;
        if (c651402Zh != null) {
            return c651402Zh.get(Long.valueOf(j));
        }
        if (this.LIZLLL.containsKey(Long.valueOf(j))) {
            return this.LIZLLL.get(Long.valueOf(j));
        }
        return null;
    }

    public final void LJFF(Map<String, String> map) {
        String str;
        Map<String, String> map2 = this.LIZ;
        if (map2 != null && map2.containsKey("home_team_state")) {
            String str2 = "";
            if (StringUtils.equal(this.LIZ.get("home_team_state"), ProfileManager.VERSION)) {
                map.put("home_team_state", ProfileManager.VERSION);
                if (this.LIZ.get("team_id") == null) {
                    str = "";
                } else {
                    str = this.LIZ.get("team_id");
                }
                map.put("team_id", str);
                if (this.LIZ.get("team_name") != null) {
                    str2 = this.LIZ.get("team_name");
                }
                map.put("team_name", str2);
                return;
            }
            map.put("home_team_state", "0");
            map.put("team_id", "0");
            map.put("team_name", "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        String desktopParams;
        Object obj;
        super.filter(map);
        long j = this.LJIIJJI;
        String str = ProfileManager.VERSION;
        if (j != 0 && j == this.LJIIJ) {
            map.put("is_related_room", ProfileManager.VERSION);
        } else {
            map.put("is_related_room", "0");
        }
        if (this.LIZJ.get(this.LJFF) != null) {
            map.put("request_id", this.LIZJ.get(this.LJFF));
        }
        map.put("log_pb", this.LIZIZ.get(this.LJFF));
        Pair<String, String> pair = this.LJIILJJIL;
        if (pair != null && (obj = pair.first) != null && ((String) obj).equals(this.LJFF)) {
            map.put("audience_type", this.LJIILJJIL.second);
        }
        Map<String, String> map2 = this.LIZ;
        if (map2 != null && map2.containsKey("room_type")) {
            map.put("room_type", this.LIZ.get("room_type"));
        }
        Map<String, String> map3 = this.LIZ;
        if (map3 != null && map3.containsKey("is_life")) {
            map.put("is_life", this.LIZ.get("is_life"));
        }
        Map<String, String> map4 = this.LIZ;
        if (map4 != null && map4.containsKey("vr_type")) {
            map.put("vr_type", this.LIZ.get("vr_type"));
        }
        Map<String, String> map5 = this.LIZ;
        if (map5 != null && map5.containsKey("visibility_range")) {
            map.put("visibility_range", this.LIZ.get("visibility_range"));
        }
        Map<String, String> map6 = this.LIZ;
        if (map6 != null && map6.containsKey("is_ecom_live")) {
            map.put("is_ecom_live", this.LIZ.get("is_ecom_live"));
        }
        ILoggerDepend loggerDepend = LoggerDependHolder.getLoggerDepend();
        if (loggerDepend != null) {
            if (loggerDepend.isUIPhysicalLandscapeInResConfiguration()) {
                map.put("liveroom_orientation", ProfileManager.VERSION);
                map.put("is_full_screen", ProfileManager.VERSION);
                map.put("vs_screen_type", "landscape");
            } else {
                map.put("liveroom_orientation", "0");
                map.put("is_full_screen", "0");
                map.put("vs_screen_type", "portrait");
            }
            if (TextUtils.isEmpty(this.LJIILIIL)) {
                this.LJIILIIL = loggerDepend.isDeviceTypePad();
            }
            map.put("is_pad", this.LJIILIIL);
            map.put("function_type", loggerDepend.getFuntionType());
            if (!loggerDepend.isEnableSwitchLandscape()) {
                str = "0";
            }
            map.put("is_landscape_screen_judge", str);
            loggerDepend.putSjbUgcExtraRenderParams(this.LJFF, map);
        }
        Map<String, String> map7 = this.LIZ;
        if (map7 != null && map7.containsKey("live_type")) {
            map.put("live_type", this.LIZ.get("live_type"));
        }
        LJFF(map);
        LJI(null, map);
        map.put("vr_6dof_type", this.LJIIIIZZ);
        Map<String, String> map8 = this.LIZ;
        if (map8 != null && map8.containsKey("multi_tab_room")) {
            map.put("multi_tab_room", this.LIZ.get("multi_tab_room"));
        }
        LJIIIIZZ("is_key_anchor", map);
        LJIIIIZZ("game_category_id", map);
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (desktopParams = iHostBusiness.getDesktopParams()) != null) {
            map.put("launch_method", desktopParams);
        }
        LJIIIIZZ("is_game_live", map);
        LJIIIIZZ("game_tag_id", map);
        LJIIIIZZ("has_game_cp", map);
        LJIIIIZZ("dual_live_type", map);
        LJIIIIZZ("is_anchor", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C921690Zz2.setData(java.lang.Object):void");
    }

    public final void LJIIIIZZ(String str, Map map) {
        Map<String, String> map2 = this.LIZ;
        if (map2 != null && map2.containsKey(str)) {
            map.put(str, this.LIZ.get(str));
        }
    }

    public static void LJII(Room room, Map map) {
        String str;
        if (room.mBasisRoomData != null && room.isLiveTypeAudio()) {
            if (room.mBasisRoomData.isCustomizeAudioRoom().booleanValue()) {
                str = "customize";
            } else {
                str = "head";
            }
            map.put("voice_mode", str);
        }
    }

    public final void LJI(Room room, Map<String, String> map) {
        String str;
        boolean z;
        String str2;
        C651402Zh<Long, Room> c651402Zh;
        Map<Long, Room> map2;
        long jLJFF = C918490Zts.LJFF(this.LJFF);
        if (room == null && (((c651402Zh = this.LJ) == null || (room = c651402Zh.get(Long.valueOf(jLJFF))) == null) && (map2 = this.LIZLLL) != null)) {
            room = map2.get(Long.valueOf(jLJFF));
        }
        String str3 = ProfileManager.VERSION;
        if (room == null || room.getToolbarData() == null || room.getToolbarData().getToolbarDataList() == null) {
            str = "0";
        } else {
            Iterator<IToolbarComponentData> it = room.getToolbarData().getToolbarDataList().iterator();
            while (it.hasNext()) {
                if (it.next().getId() == 42) {
                    str = ProfileManager.VERSION;
                    break;
                }
            }
            str = "0";
        }
        map.put("is_multi_camera_mode_on", str);
        CameraInfo cameraInfo = this.LJII;
        if (cameraInfo != null) {
            map.put("multi_camera_serial", String.valueOf(cameraInfo.getCameraId()));
            map.put("stream_id", String.valueOf(this.LJII.getStreamId()));
            boolean z2 = false;
            if (this.LJII.getCameraType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (this.LJII.getCameraScene() == 1) {
                z2 = true;
            }
            if (z || !z2) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_vr_machine", str2);
            if (this.LJII.getCameraType() != 1) {
                str3 = "0";
            }
            map.put("is_host_camera", str3);
            return;
        }
        map.put("is_vr_machine", this.LJIIL);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        String ownerUserIdString;
        String desktopParams;
        Room room = (Room) obj;
        if (room != null) {
            long j = this.LJIIJJI;
            String str = "0";
            if (j != 0 && j == this.LJIIJ) {
                map.put("is_related_room", ProfileManager.VERSION);
            } else {
                map.put("is_related_room", "0");
            }
            if (room.getId() != 0) {
                map.put("room_id", String.valueOf(room.getId()));
            }
            if (!TextUtils.isEmpty(room.getRequestId())) {
                map.put("request_id", room.getRequestId());
            }
            if (!TextUtils.isEmpty(room.getLog_pb())) {
                map.put("log_pb", room.getLog_pb());
            }
            if (room.getOwner() != null) {
                ownerUserIdString = room.getOwner().getIdStr();
            } else {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            map.put("anchor_id", ownerUserIdString);
            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = room.sceneTypeInfo;
            if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                if (room.getOwner() != null) {
                    map.put("joint_anchor_id", String.valueOf(room.getOwner().getIdStr()));
                } else {
                    map.put("joint_anchor_id", String.valueOf(room.getOwnerUserIdString()));
                }
                map.put("is_joint_room", ProfileManager.VERSION);
            }
            if (room.isSimilarRoom) {
                map.put("is_similar", ProfileManager.VERSION);
            }
            Map<String, String> map2 = this.LIZ;
            if (map2 != null && map2.containsKey("is_life")) {
                map.put("is_life", this.LIZ.get("is_life"));
            }
            Map<String, String> map3 = this.LIZ;
            if (map3 != null && map3.containsKey("vr_type")) {
                map.put("vr_type", this.LIZ.get("vr_type"));
            }
            Map<String, String> map4 = this.LIZ;
            if (map4 != null && map4.containsKey("visibility_range")) {
                map.put("visibility_range", this.LIZ.get("visibility_range"));
            } else {
                map.put("visibility_range", String.valueOf(room.visibilityRange));
            }
            Map<String, String> map5 = this.LIZ;
            if (map5 != null && map5.containsKey("is_ecom_live")) {
                map.put("is_ecom_live", this.LIZ.get("is_ecom_live"));
            }
            if (!TextUtils.isEmpty(room.getSourceType())) {
                map.put("moment_room_source", room.getSourceType());
            }
            LJII(room, map);
            ILoggerDepend loggerDepend = LoggerDependHolder.getLoggerDepend();
            if (loggerDepend != null) {
                map.put("live_type", loggerDepend.getEventLiveType(room.getStreamType()));
                map.put("function_type", loggerDepend.getFuntionType());
                if (loggerDepend.isUIPhysicalLandscapeInResConfiguration()) {
                    map.put("liveroom_orientation", ProfileManager.VERSION);
                    map.put("is_full_screen", ProfileManager.VERSION);
                    map.put("vs_screen_type", "landscape");
                } else {
                    map.put("liveroom_orientation", "0");
                    map.put("is_full_screen", "0");
                    map.put("vs_screen_type", "portrait");
                }
                if (TextUtils.isEmpty(this.LJIILIIL)) {
                    this.LJIILIIL = loggerDepend.isDeviceTypePad();
                }
                map.put("is_pad", this.LJIILIIL);
                if (loggerDepend.isEnableSwitchLandscape()) {
                    str = ProfileManager.VERSION;
                }
                map.put("is_landscape_screen_judge", str);
                loggerDepend.putSjbUgcExtraRenderParams(String.valueOf(room.getId()), map);
            }
            if (room.getLiveHashTagInfo() != null) {
                map.put("tag_id", room.getLiveHashTagInfo().LIZ);
            }
            LJFF(map);
            LJI(room, map);
            map.put("vr_6dof_type", this.LJIIIIZZ);
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && (desktopParams = iHostBusiness.getDesktopParams()) != null) {
                map.put("launch_method", desktopParams);
            }
            map.put("is_game_live", String.valueOf(room.isGameRoom()));
            map.put("game_tag_id", String.valueOf(room.getGameTagId()));
            map.put("has_game_cp", String.valueOf(room.isGameCPRoom()));
            map.put("dual_live_type", String.valueOf(room.getCompoundSceneType()));
            if (C1860507Ai.LIZ(this, ownerUserIdString)) {
                map.put("is_anchor", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter
    public final void addRoomLogPbMap(String str, String str2, String str3) {
        this.LIZIZ.put(str, str2);
        this.LIZJ.put(str, str3);
    }
}
