package X;

import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577110r2A extends C1577000r1z {
    public static final C1577110r2A LIZ = new C1577110r2A();

    @JvmStatic
    public static final void LJ() {
        int level;
        HashMap map = new HashMap();
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        if (currentUser.getUserHonor() != null) {
            IBaseUseHonor userHonor = currentUser.getUserHonor();
            if (userHonor != null) {
                level = userHonor.getLevel();
            } else {
                level = 0;
            }
        } else {
            level = -1;
        }
        map.put("user_id", currentUser.getIdString());
        map.put("privilege_level", String.valueOf(level));
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_button_show", map, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LIZLLL(IActivityEmoji emoji, String showArea) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(showArea, "showArea");
        HashMap map = new HashMap();
        map.put("show_place", showArea);
        String idStr = emoji.getIdStr();
        if (idStr == null) {
            idStr = "0";
        }
        map.put("emoji_id", idStr);
        MiddlewareLiveLogger.inst().sendLog("livesdk_activity_emoji_show", map, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LJFF(String pattern, boolean z) {
        InterfaceC1702406ep<InterfaceC1576960r1v> interfaceC1702406epLD0;
        InterfaceC1576960r1v value;
        ActivityEmojiGroup emojiGroup;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        HashMap map = new HashMap();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("tab_emoji");
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroupLIZJ = C1578090r3k.LIZJ();
        List<FusionEmoji> listLJ = null;
        if (effectiveActivityEmojiGroupLIZJ != null && (emojiGroup = effectiveActivityEmojiGroupLIZJ.getEmojiGroup()) != null && z) {
            listMutableListOf.add("tab_activity");
            LIZ.getClass();
            List<IActivityEmoji> activityEmojiList = emojiGroup.getActivityEmojiList();
            if (activityEmojiList != null) {
                Iterator<T> it = activityEmojiList.iterator();
                while (it.hasNext()) {
                    LIZLLL((IActivityEmoji) it.next(), "tab");
                }
            }
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epLD0 = interfaceC1583400rCJLJ.LD0()) != null && (value = interfaceC1702406epLD0.getValue()) != null) {
            listLJ = value.LJ();
        }
        if (listLJ != null && (!listLJ.isEmpty())) {
            listMutableListOf.add("fusion");
        }
        map.put("emoji_type", CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "|", null, null, 0, null, null, 62, null));
        map.put("emoji_send_entrance_pattern", pattern);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.appendCastSDKLogCommonParams(map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_emoji_show", map, IRoom.class, new C274780Aj3());
    }

    @JvmStatic
    public static final void LIZJ(IActivityEmoji emoji, String pattern, String clickArea) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        HashMap map = new HashMap();
        map.put("emoji_send_entrance_pattern", pattern);
        String name = emoji.getName();
        String str = "";
        if (name == null) {
            name = "";
        }
        map.put("emoji_name", name);
        String name2 = emoji.getName();
        if (name2 != null) {
            str = name2;
        }
        map.put("emoji_content", str);
        if (!Intrinsics.areEqual(clickArea, "quick")) {
            map.put("tab", "activity");
            map.put("emoji_type", "tab_activity");
        } else {
            map.put("tab", "quick");
            map.put("emoji_type", "quick_activity");
        }
        map.put("event_page", "emoji_panel");
        map.put("emoticons_id", String.valueOf(emoji.getActivityEmojiGroupId()));
        String idStr = emoji.getIdStr();
        if (idStr == null) {
            idStr = "0";
        }
        map.put("emoji_id", idStr);
        MiddlewareLiveLogger.inst().sendLog("livesdk_emoji_click", map, C274780Aj3.class, IRoom.class);
    }
}
