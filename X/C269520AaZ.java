package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269520AaZ {
    public static final C269360AaJ LIZ = new C269360AaJ();

    public static void LIZLLL() {
        String ownerUserIdString;
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1;
        ChorusViewModel value;
        MutableLiveData<ChorusInfo> mutableLiveData;
        ChorusInfo value2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value3;
        LIZ.LIZ = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C271180AdF.LJIIIZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJJI(linkedHashMap);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value3 = room.getValue()) == null || (ownerUserIdString = value3.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1702406epBl1 = c307620BuvLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (mutableLiveData = value.b) != null && (value2 = mutableLiveData.getValue()) != null) {
            String leadSingerIdString = value2.getLeadSingerIdString();
            leadSingerIdString.toString();
            if (Intrinsics.areEqual(ownerUserIdString, leadSingerIdString)) {
                linkedHashMap.put("role_type", "leader");
            } else {
                linkedHashMap.put("role_type", "follower");
            }
            linkedHashMap.put("chorus_id", String.valueOf(value2.getChorusId()));
        }
        linkedHashMap.put("play_mode", "pk_chorus");
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap, IRoom.class);
    }

    public static void LJ() {
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C271180AdF.LJIIIZ(linkedHashMap);
        C269360AaJ c269360AaJ = LIZ;
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c269360AaJ.LIZ)));
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        ChorusInfo chorusInfo = c269360AaJ.LIZIZ;
        if (chorusInfo != null) {
            String leadSingerIdString = chorusInfo.getLeadSingerIdString();
            leadSingerIdString.toString();
            if (Intrinsics.areEqual(ownerUserIdString, leadSingerIdString)) {
                linkedHashMap.put("role_type", "leader");
            } else {
                linkedHashMap.put("role_type", "follower");
            }
            linkedHashMap.put("chorus_id", String.valueOf(chorusInfo.getChorusId()));
        }
        linkedHashMap.put("play_mode", "pk_chorus");
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class);
    }

    public static void LIZ(Map logMap) {
        String ownerUserIdString;
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1;
        ChorusViewModel value;
        MutableLiveData<ChorusInfo> mutableLiveData;
        ChorusInfo value2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value3 = room.getValue()) == null || (ownerUserIdString = value3.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1702406epBl1 = c307620BuvLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (mutableLiveData = value.b) != null && (value2 = mutableLiveData.getValue()) != null) {
            String leadSingerIdString = value2.getLeadSingerIdString();
            leadSingerIdString.toString();
            if (Intrinsics.areEqual(ownerUserIdString, leadSingerIdString)) {
                logMap.put("role_type", "leader");
            } else {
                logMap.put("role_type", "follower");
            }
            logMap.put("chorus_id", String.valueOf(value2.getChorusId()));
        }
    }

    public static void LIZIZ(Map logMap) {
        String ownerUserIdString;
        C307620Buv c307620BuvLIZIZ;
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1;
        ChorusViewModel value;
        MutableLiveData<ChorusInfo> mutableLiveData;
        ChorusInfo value2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value3 = room.getValue()) == null || (ownerUserIdString = value3.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL() && (c307620BuvLIZIZ = C269530Aaa.LIZIZ()) != null && (interfaceC1702406epBl1 = c307620BuvLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (mutableLiveData = value.b) != null && (value2 = mutableLiveData.getValue()) != null) {
            String leadSingerIdString = value2.getLeadSingerIdString();
            leadSingerIdString.toString();
            if (Intrinsics.areEqual(ownerUserIdString, leadSingerIdString)) {
                logMap.put("role_type", "leader");
            } else {
                logMap.put("role_type", "follower");
            }
        }
    }

    public static void LIZJ(String orderUserId, Map logMap) {
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1;
        ChorusViewModel value;
        MutableLiveData<ChorusInfo> mutableLiveData;
        ChorusInfo value2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(orderUserId, "orderUserId");
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1702406epBl1 = c307620BuvLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (mutableLiveData = value.b) != null && (value2 = mutableLiveData.getValue()) != null) {
            if (Intrinsics.areEqual(orderUserId, value2.getLeadSingerIdString())) {
                logMap.put("song_type", "leader");
            } else {
                logMap.put("song_type", "follower");
            }
        }
    }
}
