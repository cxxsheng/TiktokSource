package X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297250BeC {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static String LJ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return "anchor";
        }
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
            return "user";
        }
        return "guest";
    }

    public static String LJFF() {
        long jLJJJJLL;
        if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL() == 0) {
            jLJJJJLL = LIZ;
        } else {
            jLJJJJLL = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL();
        }
        return String.valueOf(jLJJJJLL);
    }

    public static void LJIIL(Map map) {
        LJIIJJI(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene(), map);
    }

    public static void LJIIJ(Map map) {
        LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
    }

    public static void LIZ(TextView textView) {
        if (textView != null) {
            int paddingStart = textView.getPaddingStart() + textView.getPaddingEnd();
            textView.measure(0, 0);
            int measuredWidth = textView.getMeasuredWidth() + paddingStart;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = measuredWidth;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setBackgroundResource(R.drawable.__res_0x7f08609d);
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(Map<String, String> logMap) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            logMap.put("anchor_id", value.getOwnerUserIdString());
            logMap.put("room_id", String.valueOf(value.getId()));
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(Map<String, String> logMap) {
        String str;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epHn1 = roomContextLIZLLL.hn1()) != null && (value = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
            str = "video_friend";
        } else {
            str = "";
        }
        logMap.put("play_type", str);
    }

    @JvmStatic
    public static final void LJIILL(Map<String, String> logMap) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epHn1 = roomContextLIZLLL.hn1()) != null && (value = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ)) {
                logMap.put("seat_fit_status", "on");
            } else {
                logMap.put("seat_fit_status", "off");
            }
        }
    }

    @JvmStatic
    public static final void LJIIJJI(int i, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (i != 1 && i != 4) {
            if (i == 8) {
                logMap.put("live_type", "video_live");
                return;
            }
            return;
        }
        logMap.put("live_type", "video_live");
    }

    @JvmStatic
    public static final void LJIILIIL(Integer num, Map logMap) {
        String strLJFF;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null && num.intValue() == 1) {
            strLJFF = LJFF();
        } else {
            strLJFF = "";
        }
        logMap.put("pk_id", strLJFF);
        if (num != null && num.intValue() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_in_pk", str);
    }

    @JvmStatic
    public static final void LJIIIZ(Integer num, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null && num.intValue() != 0) {
            num.intValue();
            if (num.intValue() == 1) {
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    str = "new_audience";
                } else {
                    str = "audience";
                }
            } else {
                str = "radio";
            }
            logMap.put("function_type", str);
            logMap.put("function_type2", str);
            return;
        }
        logMap.put("function_type", "");
        logMap.put("function_type2", "");
    }

    public static void LJIILLIIL(List songList, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(songList, "songList");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (Object obj : songList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            KtvMusic ktvMusic = (KtvMusic) obj;
            if (i > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(ktvMusic.LJIILIIL());
            sb2.append(ktvMusic.LJIJJ());
            i = i2;
        }
        logMap.put("song_id", sb.toString());
        logMap.put("song_name", sb2.toString());
    }

    @JvmStatic
    public static final void LJI(String requestPage, String str) {
        String str2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJIIJJI(currentScene, linkedHashMap);
        LJIIIZ(Integer.valueOf(currentScene), linkedHashMap);
        LJIILJJIL(linkedHashMap);
        LJIILL(linkedHashMap);
        linkedHashMap.put("guest_connection_type", "live_chat");
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("user_type", LJ());
        if (str != null) {
            String idStr = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
                idStr = owner.getIdStr();
            }
            if (Intrinsics.areEqual(str, idStr)) {
                str2 = "anchor";
            } else {
                str2 = "guest";
            }
            linkedHashMap.put("mute_user_type", str2);
        }
        LJIILIIL(Integer.valueOf(currentScene), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_mute_cancel", linkedHashMap, C274780Aj3.class, Room.class);
    }

    @JvmStatic
    public static final void LJII(Integer num, String requestPage, String str) {
        String str2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJIIJJI(currentScene, linkedHashMap);
        LJIIIZ(Integer.valueOf(currentScene), linkedHashMap);
        LJIILL(linkedHashMap);
        linkedHashMap.put("guest_connection_type", "live_chat");
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("user_type", LJ());
        if (num != null) {
            linkedHashMap.put("link_cnt", String.valueOf(num.intValue()));
        }
        if (str != null) {
            String idStr = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
                idStr = owner.getIdStr();
            }
            if (Intrinsics.areEqual(str, idStr)) {
                str2 = "anchor";
            } else {
                str2 = "guest";
            }
            linkedHashMap.put("mute_user_type", str2);
        }
        LJIILJJIL(linkedHashMap);
        LJIILIIL(Integer.valueOf(currentScene), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_mute", linkedHashMap, C274780Aj3.class, Room.class);
    }

    public static void LIZIZ(TalkRoomDynamicEmoji emoji, String requestPage, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        if (emoji.isRandomEmoji()) {
            str2 = "random";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_id", String.valueOf(emoji.getEmojiId()));
        linkedHashMap.put("emoji_name", emoji.getEmojiName());
        linkedHashMap.put("emoji_status", String.valueOf(emoji.emojiStatus));
        if (z2) {
            str3 = "self";
        } else {
            str3 = "others";
        }
        linkedHashMap.put("interact_type", str3);
        if (emoji.isDigitAvatarEmoji()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("is_avatar_emoji", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_chat_emoji_click", linkedHashMap, C274780Aj3.class, Room.class);
    }

    public static void LIZJ(TalkRoomDynamicEmoji emoji, String requestPage, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        LJIILJJIL(linkedHashMap);
        if (emoji.isRandomEmoji()) {
            str2 = "random";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_id", String.valueOf(emoji.getEmojiId()));
        linkedHashMap.put("emoji_name", emoji.getEmojiName());
        linkedHashMap.put("emoji_status", String.valueOf(emoji.emojiStatus));
        if (z2) {
            str3 = "self";
        } else {
            str3 = "others";
        }
        linkedHashMap.put("interact_type", str3);
        if (emoji.isDigitAvatarEmoji()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("is_avatar_emoji", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_chat_emoji_show", linkedHashMap, C274780Aj3.class, Room.class);
    }

    @JvmStatic
    public static final void LIZLLL(boolean z, String requestPage, int i, TalkRoomDynamicEmoji emoji, String str, Boolean bool) {
        Object obj;
        String str2;
        String str3;
        Object obj2;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str4 = "anchor";
        if (z) {
            obj = "anchor";
        } else {
            obj = "guest";
        }
        linkedHashMap.put("user_type", obj);
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        LJIIJJI(i, linkedHashMap);
        LJIIIZ(Integer.valueOf(i), linkedHashMap);
        LJIILJJIL(linkedHashMap);
        if (emoji.isRandomEmoji()) {
            str2 = "random";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_id", String.valueOf(emoji.getEmojiId()));
        String emojiName = emoji.getEmojiName();
        if (emojiName != null) {
            linkedHashMap.put("emoji_name", emojiName);
        }
        if (emoji.isInteractEmoji()) {
            str3 = "others";
        } else {
            str3 = "self";
        }
        linkedHashMap.put("interact_type", str3);
        String str5 = "0";
        if (!emoji.isSoundEmoji()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_voice", obj2);
        if (str != null) {
            linkedHashMap.put("to_user_id", str);
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str4 = "guest";
            }
            linkedHashMap.put("to_user_type", str4);
        }
        if (emoji.isDigitAvatarEmoji()) {
            str5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_avatar_emoji", str5);
        linkedHashMap.put("channel_id", String.valueOf(C294070BXu.LIZ().getChannelId()));
        linkedHashMap.put("pk_id", LJFF());
        linkedHashMap.put("is_in_pk", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_chat_emoji_send", linkedHashMap, C274780Aj3.class, Room.class);
    }
}
