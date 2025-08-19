package X;

import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessageKt;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587060rID {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_CLICK_SEND_EVENT
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final void LIZ(Map<String, String> map, IMessage iMessage) {
        IPublicAreaCommon publicAreaCommon;
        Map<String, String> trackingParams;
        String str;
        if (iMessage != null && (publicAreaCommon = IPublicScreenMessageKt.getPublicAreaCommon(iMessage)) != null && (trackingParams = publicAreaCommon.getTrackingParams()) != null && (str = trackingParams.get("msg_show_type")) != null && str.length() > 0 && map != null) {
            map.put("msg_show_type", str);
        }
    }

    @JvmStatic
    public static final void LIZJ(AbstractC1587520rIx<?> message, String clickType) {
        IPublicScreenMessage iPublicScreenMessage;
        IPublicAreaCommon orInitPublicAreaCommon;
        String messageMethod;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        T t2 = message.LIZIZ;
        if ((t2 instanceof IPublicScreenMessage) && (iPublicScreenMessage = (IPublicScreenMessage) t2) != null && (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) != null && orInitPublicAreaCommon.getSuffixText() != null) {
            HashMap map = new HashMap();
            T t3 = message.LIZIZ;
            if (t3 == 0 || (messageMethod = t3.getMessageMethod()) == null) {
                messageMethod = "";
            }
            map.put(PushMessageHelper.MESSAGE_TYPE, messageMethod);
            map.put("click_area", clickType);
            Map<String, String> trackingParams = orInitPublicAreaCommon.getTrackingParams();
            if (trackingParams != null) {
                map.putAll(trackingParams);
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_tag_priority_display_user_message_click", map, IRoom.class);
        }
    }

    public static void LIZIZ(String str, String str2, Map map) {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        String str3;
        String str4;
        if (LIZ.booleanValue() && (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("is_anchor", str3);
            if (str == null) {
                str = "";
            }
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("click_type", str2);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            if (map == null || (str4 = (String) map.get("msg_show_type")) == null || str4.length() <= 0) {
                str4 = "public_screen_normal";
            }
            linkedHashMap.put("msg_show_type", str4);
            MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_message_click_event", linkedHashMap, IRoom.class);
        }
    }
}
