package X;

import android.util.LongSparseArray;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817110xHG {
    public static volatile ConcurrentHashMap<String, XrRoomInfo> LIZ = new ConcurrentHashMap<>();
    public static final VoipRoomInfoManager LIZIZ = new VoipRoomInfoManager(new InterfaceC1817150xHK() { // from class: X.0xHI
        @Override // X.InterfaceC1817150xHK
        public final XrRoomInfo LIZJ(String str) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            return C1817110xHG.LIZJ(str);
        }

        @Override // X.InterfaceC1817150xHK
        public final boolean LIZIZ(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            boolean zContains = C1817110xHG.LIZ.contains(key);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeRomInfo, contain = ");
            sb.append(zContains);
            xrRtcLogger.LIZIZ(key, "XrtcRoomInfoManager", StringBuilderCache.release(sb));
            C1817110xHG.LIZ.remove(key);
            return zContains;
        }

        @Override // X.InterfaceC1817150xHK
        public final void LIZ(VoipRoomInfo info, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(info, "info");
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addXrRoomInfo, info = ");
            sb.append(info);
            xrRtcLogger.LIZIZ(key, "XrtcRoomInfoManager", StringBuilderCache.release(sb));
            C1817110xHG.LIZ.put(key, info);
        }
    });

    public static XrRoomInfo LIZJ(String str) {
        if (str == null) {
            return null;
        }
        return LIZ.get(str);
    }

    public static XrRoomInfo LIZIZ(Long l) {
        Long conversationShortId;
        Map.Entry<String, XrRoomInfo> next;
        Iterator<Map.Entry<String, XrRoomInfo>> it = LIZ.entrySet().iterator();
        do {
            conversationShortId = null;
            if (!it.hasNext()) {
                return null;
            }
            next = it.next();
            ServerRoom serverRoom = next.getValue().LIZJ;
            if (serverRoom != null) {
                conversationShortId = serverRoom.getConversationShortId();
            }
        } while (!Intrinsics.areEqual(conversationShortId, l));
        return next.getValue();
    }

    public static void LJ(String pushContent, String sequenceId) {
        VoipRoomInfo voipRoomInfo;
        Intrinsics.checkNotNullParameter(pushContent, "pushContent");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        VoipRoomInfoManager voipRoomInfoManager = LIZIZ;
        voipRoomInfoManager.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleWsSimpleInfoMessage info: ");
        sb.append(pushContent);
        C1822560xQ3.LIZLLL(xrRtcLogger, "VoipRoomInfoManager", StringBuilderCache.release(sb), null, 4);
        Gson gson = C1815290xEK.LIZ;
        SimpleRoomInfo simpleRoomInfo = (SimpleRoomInfo) C1817140xHJ.LIZIZ(SimpleRoomInfo.class, pushContent);
        LongSparseArray<HashMap<String, Integer>> longSparseArray = C1816570xGO.LIZ;
        if (C1816570xGO.LIZ(simpleRoomInfo.getRoom_id(), sequenceId)) {
            XrRoomInfo xrRoomInfoLIZJ = voipRoomInfoManager.LIZ.LIZJ(String.valueOf(simpleRoomInfo.getRoom_id()));
            if (xrRoomInfoLIZJ == null) {
                voipRoomInfoManager.LIZ.LIZ(new VoipRoomInfo(null, simpleRoomInfo, null, null, 13), String.valueOf(simpleRoomInfo.getRoom_id()));
            } else if ((xrRoomInfoLIZJ instanceof VoipRoomInfo) && (voipRoomInfo = (VoipRoomInfo) xrRoomInfoLIZJ) != null) {
                voipRoomInfo.LJJJJLI = simpleRoomInfo;
            }
            InterfaceC1817180xHN interfaceC1817180xHN = voipRoomInfoManager.LIZIZ;
            if (interfaceC1817180xHN != null) {
                interfaceC1817180xHN.LIZ(simpleRoomInfo);
            }
            voipRoomInfoManager.LIZJ = simpleRoomInfo;
        }
    }

    public static XrRoomInfo LIZ(VoipInfoV2 voipInfo, RoomUpdateReason reason, RoomRole roomRole, boolean z, int i) {
        if ((i & 4) != 0) {
            roomRole = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(voipInfo, "voipInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return LIZIZ.LIZ(voipInfo, reason, roomRole, z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:13|(2:15|(2:21|(2:25|26))(2:19|20))|60|27|56|28|58|33|(2:64|34)|62|39|(2:66|40)|45|(2:47|48)(2:49|(2:53|54)(1:68))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x018b, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01dc  */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.bytedance.android.xr.xrsdk_api.model.Individual] */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.bytedance.android.xr.xrsdk_api.model.Individual] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.bytedance.android.xr.xrsdk_api.model.Individual] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(long r29, long r31, long r33, long r35, int r37, boolean r38, long r39, com.google.gson.JsonElement r41, com.google.gson.JsonElement r42, com.google.gson.JsonElement r43) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817110xHG.LIZLLL(long, long, long, long, int, boolean, long, com.google.gson.JsonElement, com.google.gson.JsonElement, com.google.gson.JsonElement):void");
    }
}
