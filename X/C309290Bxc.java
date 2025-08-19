package X;

import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309290Bxc {
    public static final C310290BzE LIZ() {
        C310290BzE logger;
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ == null || (logger = iVoiceChatGuestServiceLIZ.getLogger()) == null) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                return interfaceC309820ByTLIZ.getLogger();
            }
            return null;
        }
        return logger;
    }

    public static final void LJFF(boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        linkedHashMap.put("is_ai_lyric_recognition", str);
        LIZIZ(linkedHashMap);
        if (C302670Bmw.LIZJ()) {
            TalkRoomLogUtils.LJJJ(null, 19, linkedHashMap, 0L, 19);
            return;
        }
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ == null) {
            return;
        }
        C310290BzE.LJIJJLI(c310290BzELIZ, 19, linkedHashMap, 0L, 19);
    }

    public static final void LJIIIIZZ(boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        linkedHashMap.put("is_ai_lyric_recognition", str);
        LIZIZ(linkedHashMap);
        if (C302670Bmw.LIZJ()) {
            TalkRoomLogUtils.LJJJI(null, 19, linkedHashMap, false, 19);
            return;
        }
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ == null) {
            return;
        }
        C310290BzE.LJIL(c310290BzELIZ, 19, linkedHashMap, false, 19);
    }

    public static final void LIZIZ(Map<String, String> paramsMap) {
        List<Long> arrayList;
        Iterable arrayList2;
        List<Long> arrayList3;
        Collection arrayList4;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtAl1;
        InterfaceC1162304Zu interfaceC1162304Zu3;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtZk1 = interactiveSongContextLIZIZ.Zk1()) == null || (arrayList = interfaceC1162204ZtZk1.getValue()) == null) {
            arrayList = new ArrayList<>();
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 == null || (interfaceC1162304Zu3 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ2.k.LIZ(interactiveSongContextLIZIZ2, InteractiveSongContext.y[8])) == null || (arrayList2 = (List) interfaceC1162304Zu3.getValue()) == null) {
            arrayList2 = new ArrayList();
        }
        paramsMap.put("request_song_gift_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
        paramsMap.put("request_song_gift_money", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
        paramsMap.put("request_song_gift_cnt", String.valueOf(arrayList.size()));
        if (C302690Bmy.LJI(null)) {
            InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ3 == null || (interfaceC1162204ZtAl1 = interactiveSongContextLIZIZ3.al1()) == null || (arrayList3 = interfaceC1162204ZtAl1.getValue()) == null) {
                arrayList3 = new ArrayList<>();
            }
            InteractiveSongContext interactiveSongContextLIZIZ4 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ4 == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ4.f5883m.LIZ(interactiveSongContextLIZIZ4, InteractiveSongContext.y[10])) == null || (arrayList4 = (List) interfaceC1162304Zu2.getValue()) == null) {
                arrayList4 = new ArrayList();
            }
            if ((!arrayList3.isEmpty()) && (!arrayList4.isEmpty())) {
                paramsMap.put("test_song_gift_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
                paramsMap.put("test_song_gift_money", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
                paramsMap.put("test_song_gift_cnt", String.valueOf(arrayList3.size()));
            }
            InteractiveSongContext interactiveSongContextLIZIZ5 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ5 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ5.n.LIZ(interactiveSongContextLIZIZ5, InteractiveSongContext.y[11])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            paramsMap.put("is_rule_show", str);
        }
    }

    public static final void LIZJ(String mvId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mv_id", mvId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_privileged_mv", str);
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ != null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_mv_show", c310290BzELIZ.LIZ(linkedHashMap, true), IRoom.class, C274780Aj3.class);
        }
    }

    public static final void LIZLLL(int i, String mvTab, String itemId) {
        Intrinsics.checkNotNullParameter(mvTab, "mvTab");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mv_tab", mvTab);
        linkedHashMap.put("is_mv", String.valueOf(i));
        linkedHashMap.put("item_id", itemId);
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ != null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_page_show", c310290BzELIZ.LIZ(linkedHashMap, false), IRoom.class, C274780Aj3.class);
        }
    }

    public static final void LJII(String str, String str2, boolean z) {
        boolean z2;
        Object obj;
        String str3;
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLIZJ;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.s.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[13])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_seat_enlarge", obj);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("open_user_type", str);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        linkedHashMap.put("is_ai_lyric_recognition", str3);
        if (str2 == null) {
            str2 = "classic";
        }
        linkedHashMap.put("play_layout", str2);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && c0pn5LIZ.w) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_multiplayer", str4);
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 != null && (interfaceC1162704ZyBl1 = c0pn5LIZ2.bl1()) != null && (value2 = interfaceC1162704ZyBl1.getValue()) != null) {
            linkedHashMap.put("avatar_id", String.valueOf(value2.longValue()));
        }
        LIZIZ(linkedHashMap);
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLIZJ = value.LIZJ()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLIZJ.LIZIZ);
        } else {
            numValueOf = null;
        }
        String strLJIIIIZZ = C297540Bef.LJIIIIZZ(numValueOf);
        if (C302670Bmw.LIZJ()) {
            TalkRoomLogUtils.LJJIL(19, null, null, null, null, null, linkedHashMap, 251);
            return;
        }
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ == null) {
            return;
        }
        C310290BzE.LJIILJJIL(c310290BzELIZ, strLJIIIIZZ, 19, null, null, null, null, null, linkedHashMap, 249);
    }

    public static final void LJI(String source, String userType, String str, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        String str2;
        String string;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(userType, "userType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", source);
        linkedHashMap.put("open_user_type", userType);
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("mv_autoplay", obj);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.s.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[13])) == null || !((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_seat_enlarge", obj2);
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        linkedHashMap.put("is_ai_lyric_recognition", str2);
        if (str == null) {
            str = "classic";
        }
        linkedHashMap.put("play_layout", str);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ == null || (interfaceC1162704ZyBl1 = c0pn5LIZ.bl1()) == null || (value2 = interfaceC1162704ZyBl1.getValue()) == null || (string = value2.toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("avatar_id", string);
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 == null || (interfaceC1702406epEl1 = c0pn5LIZ2.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null || !value.m0()) {
            str3 = "0";
        }
        linkedHashMap.put("is_multiplayer", str3);
        LIZIZ(linkedHashMap);
        if (C302670Bmw.LIZJ()) {
            TalkRoomLogUtils.LJJIJLIJ(19, linkedHashMap, 3);
            return;
        }
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ == null) {
            return;
        }
        C310290BzE.LJIILIIL(c310290BzELIZ, 19, linkedHashMap, 3);
    }

    public static final void LJ(long j, String mvTab, String mvId, String itemId, String endType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(mvTab, "mvTab");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(endType, "endType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mv_tab", mvTab);
        linkedHashMap.put("duration", String.valueOf(j / 1000));
        linkedHashMap.put("end_type", endType);
        linkedHashMap.put("item_id", itemId);
        linkedHashMap.put("mv_id", mvId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_privileged_mv", str);
        C310290BzE c310290BzELIZ = LIZ();
        if (c310290BzELIZ != null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_play_duration", c310290BzELIZ.LIZ(linkedHashMap, false), IRoom.class, C274780Aj3.class);
        }
    }
}
