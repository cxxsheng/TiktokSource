package X;

import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;

/* renamed from: X.0BzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310460BzV {
    public static void LIZ(IVoiceLiveTheme iVoiceLiveTheme, boolean z, int i) {
        Long lValueOf;
        String str;
        Object obj;
        if (iVoiceLiveTheme == null) {
            return;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        IRoom value = null;
        if (currentRoom != null) {
            lValueOf = Long.valueOf(currentRoom.getId());
        } else {
            lValueOf = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        linkedHashMap.put("anchor_id", currentUserIdStr);
        String imageUri = iVoiceLiveTheme.getImageUri();
        String str2 = "";
        if (imageUri == null) {
            imageUri = "";
        }
        linkedHashMap.put("pic_uri", imageUri);
        linkedHashMap.put("template_id", String.valueOf(iVoiceLiveTheme.getId()));
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_default", str);
        if (lValueOf == null) {
            linkedHashMap.put("event_page", "live_take_page");
        } else {
            linkedHashMap.put("event_page", "live_take_detail");
        }
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        int formatType = iVoiceLiveTheme.getFormatType();
        if (formatType != 1) {
            if (formatType == 2) {
                str2 = "dynamic";
            }
        } else {
            str2 = "static";
        }
        linkedHashMap.put("pic_type", str2);
        int bgType = iVoiceLiveTheme.getBgType();
        if (bgType != 3 && bgType != 4) {
            obj = "voice_live";
        } else {
            obj = "video_live";
        }
        linkedHashMap.put("live_type", obj);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 100) {
                                linkedHashMap.put("live_type", "voice_live");
                                linkedHashMap.put("function_type", "chorus");
                            }
                        } else {
                            linkedHashMap.put("live_type", "voice_live");
                            linkedHashMap.put("function_type", "live");
                        }
                    } else {
                        linkedHashMap.put("live_type", "video_live");
                        linkedHashMap.put("function_type", "ktv");
                    }
                } else {
                    linkedHashMap.put("live_type", "video_live");
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                }
            } else {
                linkedHashMap.put("live_type", "voice_live");
                linkedHashMap.put("function_type", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    linkedHashMap.put("function_type", "party");
                }
            }
        } else {
            linkedHashMap.put("live_type", "voice_live");
            linkedHashMap.put("function_type", "ktv");
        }
        linkedHashMap.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(iVoiceLiveTheme.getId())));
        if (lValueOf == null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, new Object[0]);
        } else {
            linkedHashMap.put("room_id", lValueOf.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, IRoom.class);
        }
    }
}
