package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalSyncData;
import com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599360rc3 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ = true;
    public static boolean LIZLLL;

    public static boolean LIZIZ() {
        if ((!new SettingKey<Boolean>() { // from class: X.0Unn
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() || !PadConfigUtils.LIZJ()) && PadConfigUtils.LIZJ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ;
        InterfaceC1702406ep<C1594060rTV> interfaceC1702406epZ21;
        C1594060rTV value;
        WRDSSettingItem<GeneralCarnivalSyncData> wRDSSettingItemAl1;
        GeneralCarnivalSyncData generalCarnivalSyncDataLIZJ;
        GeneralCarnivalMessage generalCarnivalMessage;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value2;
        InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ2 = C1578090r3k.LIZIZ();
        if (((interfaceC1599400rc7LIZIZ2 != null && (interfaceC1162704ZyGs = interfaceC1599400rc7LIZIZ2.gs()) != null && (value2 = interfaceC1162704ZyGs.getValue()) != null && value2.z == 1) || ((interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ()) != null && (interfaceC1702406epZ21 = interfaceC1599400rc7LIZIZ.z21()) != null && (value = interfaceC1702406epZ21.getValue()) != null && (wRDSSettingItemAl1 = value.al1()) != null && (generalCarnivalSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && (generalCarnivalMessage = generalCarnivalSyncDataLIZJ.b) != null && generalCarnivalMessage.x == 1)) && new SettingKey<Boolean>() { // from class: X.0rcD
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        LiveMode streamType;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Integer value2 = LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR.INSTANCE.getValue();
        Boolean value3 = new SettingKey<Boolean>() { // from class: X.0rcC
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || (streamType = value.getStreamType()) == null) {
            streamType = LiveMode.VIDEO;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open contour: contourEnable:");
        sb.append(value3);
        sb.append(",anchorPhoneType:");
        sb.append(value2);
        sb.append(",livemode:");
        sb.append(streamType);
        sb.append(",scene:");
        sb.append(LIZJ);
        sb.append(",hasDownloadModel:");
        sb.append(LIZLLL);
        sb.append(",sceneSupport:");
        sb.append(LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        if (LIZ) {
            DanmakuMonitor.LIZIZ("judge", strRelease);
        }
        if (LIZ && value3.booleanValue() && LIZIZ() && value2.intValue() <= 2) {
            if ((streamType == LiveMode.VIDEO || streamType == LiveMode.MEDIA) && LIZJ && !LIZIZ && LIZLLL) {
                return true;
            }
            return false;
        }
        return false;
    }
}
