package X;

import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q9A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9A {
    public static final C0Q9I LIZ = new C0Q9I();

    public static void LJIIIZ() {
        C0Q9I c0q9i = LIZ;
        Map<String, Boolean> map = c0q9i.LIZLLL;
        Boolean bool = Boolean.FALSE;
        map.put("ksong", bool);
        c0q9i.LIZLLL.put("clean_screen", bool);
        c0q9i.LIZLLL.put("record", bool);
        c0q9i.LIZLLL.put("key_board", bool);
        c0q9i.LIZJ.put("ksong", 0L);
        c0q9i.LIZJ.put("clean_screen", 0L);
        c0q9i.LIZJ.put("record", 0L);
        c0q9i.LIZJ.put("key_board", 0L);
    }

    public static long LIZ(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Long l = LIZ.LIZJ.get(requestPage);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static String LIZIZ(Integer num) {
        int iOrdinal = LinkmicSubtitleType.Enlarged.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            return "enlarge";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static void LIZJ(boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("action_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_rt_caption_privilege_setting", linkedHashMap, IRoom.class);
    }

    public static void LIZLLL(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        LJIIIIZZ(linkedHashMap);
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_close", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null) {
            if (Intrinsics.areEqual(interfaceC1591810rPsLJIIJ.isAnchor(), Boolean.TRUE)) {
                str = "anchor";
            } else {
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    str = "guest";
                } else {
                    str = "audience";
                }
            }
            logMap.put("user_type", str);
        }
    }

    public static void LJFF(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        Long l = LIZ.LIZJ.get(requestPage);
        long seconds = 0;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - jLongValue);
            }
        }
        linkedHashMap.put("duration", String.valueOf(seconds));
        linkedHashMap.put("request_page", requestPage);
        LJIIIIZZ(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_caption_pause_duration", linkedHashMap, IRoom.class);
    }

    public static void LJI(String requestPage, String btnType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        LJIIIIZZ(linkedHashMap);
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("btn_type", btnType);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_caption_setting_menu_click", linkedHashMap, IRoom.class);
    }

    public static void LJII(String str, String subtitleType) {
        Intrinsics.checkNotNullParameter(subtitleType, "subtitleType");
        C0Q9C.e.getClass();
        if (!C0Q9D.LJ()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        LJIIIIZZ(linkedHashMap);
        if (str != null) {
            linkedHashMap.put("enlarge_show_type", str);
        }
        linkedHashMap.put("caption_type", subtitleType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_use", linkedHashMap, IRoom.class);
    }

    public static void LJ(String str, String str2, String subtitleType) {
        Intrinsics.checkNotNullParameter(subtitleType, "subtitleType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        LJIIIIZZ(linkedHashMap);
        if (str != null) {
            linkedHashMap.put("request_page", str);
        }
        C0Q9I c0q9i = LIZ;
        c0q9i.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c0q9i.LIZIZ)));
        if (str2 != null) {
            linkedHashMap.put("enlarge_show_type", str2);
        }
        linkedHashMap.put("caption_type", subtitleType);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        if (c0q9i.LIZIZ != 0) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_layout_use_duration", linkedHashMap, IRoom.class);
        }
    }
}
