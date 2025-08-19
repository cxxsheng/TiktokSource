package X;

import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Btp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306940Btp {
    public static final C306940Btp LIZ = new C306940Btp();
    public static final C306950Btq LIZIZ = new C306950Btq();

    public static void LIZ(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("to_user_id", toUserId);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_add_time_click", linkedHashMap, IRoom.class);
    }

    public static void LIZIZ(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        toUserId.toString();
        linkedHashMap.put("to_user_id", toUserId);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_add_time_show", linkedHashMap, IRoom.class);
    }

    public static void LJ(String str) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C306950Btq c306950Btq = LIZIZ;
        if (c306950Btq.LIZJ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZIZ != null) {
            TalkRoomLogUtils.LLFF(linkedHashMap);
        } else {
            linkedHashMap.put("seat_fit_status", "off");
        }
        linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(11));
        if (str != null) {
            linkedHashMap.put("function_type2", str);
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap, IRoom.class);
        c306950Btq.LIZJ = true;
        c306950Btq.LIZLLL = System.currentTimeMillis();
    }

    public static String LJIIIIZZ(List list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IPaidLinkmicTag iPaidLinkmicTag = (IPaidLinkmicTag) it.next();
            String name = iPaidLinkmicTag.getName();
            if (name != null && name.length() != 0) {
                sb.append(iPaidLinkmicTag.getName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, StringsKt__StringsKt.getLastIndex(sb));
        strSubstring.toString();
        return strSubstring;
    }

    @JvmStatic
    public static final void LJIIIZ(String anchorId, String roomId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(C309430Bxq.LJ(), linkedHashMap);
        linkedHashMap.put("anchor_id", anchorId);
        linkedHashMap.put("room_id", roomId);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_show", linkedHashMap, IRoom.class);
    }

    public static void LJFF(int i, Integer num) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C306950Btq c306950Btq = LIZIZ;
        if (!c306950Btq.LIZJ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), num, linkedHashMap);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZIZ != null) {
            TalkRoomLogUtils.LLFF(linkedHashMap);
        } else {
            linkedHashMap.put("seat_fit_status", "off");
        }
        linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(11));
        if (System.currentTimeMillis() - c306950Btq.LIZLLL > 0) {
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - c306950Btq.LIZLLL) / 1000));
        }
        if (num != null) {
            num.intValue();
            String strLJIIIIZZ = C297540Bef.LJIIIIZZ(num);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            linkedHashMap.put("layout_type", strLJIIIIZZ);
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class);
        c306950Btq.LIZJ = false;
        c306950Btq.LIZLLL = 0L;
    }

    public static void LIZJ(int i, Integer num) {
        List<Integer> list;
        Object obj;
        String str;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), num, linkedHashMap);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        IRoom value2 = null;
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        String str2 = "off";
        if (list == null) {
            linkedHashMap.put("seat_fit_status", "off");
        } else {
            TalkRoomLogUtils.LLFF(linkedHashMap);
        }
        linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(11));
        C306950Btq c306950Btq = LIZIZ;
        linkedHashMap.put("source", c306950Btq.LIZ);
        linkedHashMap.put("money", String.valueOf(C306950Btq.LIZ()));
        linkedHashMap.put("time", String.valueOf(C306950Btq.LIZIZ()));
        if (num != null) {
            num.intValue();
            String strLJIIIIZZ = C297540Bef.LJIIIIZZ(num);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            linkedHashMap.put("layout_type", strLJIIIIZZ);
        }
        if (!C0C07.LLILLJJLI.LIZ().booleanValue()) {
            obj = "off";
        } else {
            obj = "on";
        }
        linkedHashMap.put("rechargeable_card_status", obj);
        if (C0C07.LLILZIL.LIZ().booleanValue()) {
            str2 = "on";
        }
        linkedHashMap.put("rechargeable_intro_status", str2);
        long jDK0 = 0;
        if (System.currentTimeMillis() - c306950Btq.LJ > 0) {
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - c306950Btq.LJ) / 1000));
        }
        INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
        linkedHashMap.put("rechargeable_label", LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
        linkedHashMap.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
        if (LinkPanelUtilKt.LIZLLL() == 29) {
            str = "open";
        } else {
            str = "close";
        }
        linkedHashMap.put("open_link_source", str);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value2 = room.getValue();
        }
        if (C294890BaO.LJI(value2)) {
            if (C0BSG.LIZ()) {
                C297730Bey.h.getClass();
                InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
                if (interfaceC294910BaQLIZIZ != null) {
                    jDK0 = interfaceC294910BaQLIZIZ.DK0();
                }
            }
            linkedHashMap.put("premium_price", String.valueOf(jDK0));
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C306940Btp r8, java.lang.String r9, java.lang.String r10, int r11) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C306940Btp.LJII(X.0Btp, java.lang.String, java.lang.String, int):void");
    }
}
