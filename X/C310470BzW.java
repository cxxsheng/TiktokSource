package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310470BzW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Map logMap) {
        IRoom value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 4) {
            if (currentScene != 5) {
                if (currentScene != 12) {
                    switch (currentScene) {
                        case 8:
                            logMap.put("function_type", "radio");
                            break;
                        case 9:
                            logMap.put("function_type", "ktv");
                            break;
                        case 10:
                            logMap.put("function_type", "watch");
                            break;
                    }
                    return;
                }
                logMap.put("function_type", "party");
                return;
            }
            logMap.put("function_type", "radio");
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room == null || (value = room.getValue()) == null || !LinkMicPlayMode.isEqualOnVoice(value)) {
                return;
            }
            logMap.put("function_type", "party");
            return;
        }
        logMap.put("function_type", "audience");
    }

    @JvmStatic
    public static final void LIZ(IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        if (z) {
            Map<String, String> mapMapOf = null;
            if (iVoiceLiveTheme != null) {
                mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("theme_id", String.valueOf(iVoiceLiveTheme.getId())));
            }
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("audio_animated_bg", mapMapOf);
            return;
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("audio_animated_bg");
    }

    public static void LIZLLL(int i, Map params) {
        IRoom value;
        Intrinsics.checkNotNullParameter(params, "params");
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i == 100) {
                        params.put("live_type", "voice_live");
                        params.put("function_type", "chorus");
                    }
                } else {
                    params.put("live_type", "voice_live");
                    params.put("function_type", "live");
                }
            } else {
                params.put("live_type", "voice_live");
                params.put("function_type", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    params.put("function_type", "party");
                }
            }
        } else {
            params.put("live_type", "voice_live");
            params.put("function_type", "ktv");
        }
        params.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
    }

    @JvmStatic
    public static final void LIZIZ(IVoiceLiveTheme iVoiceLiveTheme, boolean z, int i) {
        Long lValueOf;
        String str;
        String str2;
        if (iVoiceLiveTheme == null) {
            return;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            lValueOf = Long.valueOf(currentRoom.getId());
        } else {
            lValueOf = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        String imageUri = iVoiceLiveTheme.getImageUri();
        String str3 = "";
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
                str3 = "dynamic";
            }
        } else {
            str3 = "static";
        }
        linkedHashMap.put("pic_type", str3);
        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(iVoiceLiveTheme.getId())));
        int bgType = iVoiceLiveTheme.getBgType();
        if (bgType != 3 && bgType != 4) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        linkedHashMap.put("live_type", str2);
        LIZLLL(i, linkedHashMap);
        if (lValueOf == null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, new Object[0]);
        } else {
            linkedHashMap.put("room_id", lValueOf.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, IRoom.class);
        }
    }
}
