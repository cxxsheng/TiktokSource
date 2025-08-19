package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312410C6i {
    public static final C312420C6j LIZ = new C312420C6j();

    public static void LIZJ() {
        LIZ.LJFF = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "self_discipline");
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class);
    }

    public static void LIZLLL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "self_discipline");
        C312420C6j c312420C6j = LIZ;
        c312420C6j.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c312420C6j.LJFF)));
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class);
    }

    public static void LJ() {
        LIZ.LIZLLL = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "self_discipline");
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap, IRoom.class);
    }

    public static void LIZIZ(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("discipline_theme", target);
        C312420C6j c312420C6j = LIZ;
        c312420C6j.getClass();
        SelfDisciplineContext.i.getClass();
        linkedHashMap.put("room_info", String.valueOf(SelfDisciplineContext.l));
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c312420C6j.LIZJ)));
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        linkedHashMap.put("open_source", c312420C6j.LIZIZ);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) TalkRoomLogUtils.LJII;
        if (!TextUtils.isEmpty((CharSequence) linkedHashMap2.get(17))) {
            Object obj = linkedHashMap2.get(17);
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put("source", obj);
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap, IRoom.class);
    }

    public static void LIZ(long j, String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C312420C6j c312420C6j = LIZ;
        c312420C6j.LIZJ = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("discipline_theme", target);
        linkedHashMap.put("discipline_time_target", String.valueOf(j / 60));
        SelfDisciplineContext.i.getClass();
        linkedHashMap.put("room_info", String.valueOf(SelfDisciplineContext.l));
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("source", c312420C6j.LIZ);
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        TalkRoomLogUtils.LJII.put(17, c312420C6j.LIZ);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", linkedHashMap, IRoom.class);
    }
}
