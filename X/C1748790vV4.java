package X;

import com.bd.im.model.group.tag.TagItem;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748790vV4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String conversationId, Map map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
        C1866710yZG.LJFF("add_more_tag_panel", map);
    }

    public static void LIZLLL(String conversationId, Map map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
        C1866710yZG.LJFF("click_group_level_banner", map);
    }

    public static void LJFF(String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C561120Lsp.LIZIZ(interfaceC559030LpSLIZLLL, str);
        C561100Lsn.LIZ(interfaceC559030LpSLIZLLL.LJIIZILJ(map), "im_group_monitor_api");
    }

    public static void LJ(int i, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("awe_type", String.valueOf(i));
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(conversationLJII));
        C1866710yZG.LJFF("group_tag_notice_show", linkedHashMap);
    }

    public static Map LIZIZ(Conversation conversation, String str, String str2, TagItem tagItem) {
        String tagCategory;
        Integer customizedType;
        String customizedId;
        if (conversation == null) {
            return new HashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(conversation));
        String str3 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("tag_type", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("tag_level", str2);
        if (tagItem == null || (tagCategory = tagItem.getTagCategory()) == null) {
            tagCategory = "";
        }
        linkedHashMap.put("tag_category", tagCategory);
        if (tagItem != null) {
            customizedType = tagItem.getCustomizedType();
        } else {
            customizedType = null;
        }
        linkedHashMap.put("customized_type", String.valueOf(customizedType));
        if (tagItem != null && (customizedId = tagItem.getCustomizedId()) != null) {
            str3 = customizedId;
        }
        linkedHashMap.put("customized_id", str3);
        return linkedHashMap;
    }

    public static void LJII(String conversationId, String actionType, TagItem tagItem, String enterFrom) {
        String tagKey;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", actionType);
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(conversationLJII));
        if (tagItem != null) {
            tagKey = tagItem.getTagKey();
        } else {
            tagKey = null;
        }
        linkedHashMap.putAll(LIZIZ(conversationLJII, tagKey, null, tagItem));
        linkedHashMap.put("enter_from", enterFrom);
        C1866710yZG.LJFF("tag_authorize_panel", linkedHashMap);
    }

    public static void LIZJ(String conversationId, String str, String str2, TagItem tagItem, Map map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(LIZIZ(C1723450uqC.LIZ().LJII(conversationId), str, str2, tagItem));
        C1866710yZG.LJFF("click_group_activeness_level", map);
    }

    public static void LJI(String conversationId, String str, String str2, TagItem tagItem, Map map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(LIZIZ(C1723450uqC.LIZ().LJII(conversationId), str, str2, tagItem));
        C1866710yZG.LJFF("show_group_activeness_level", map);
    }
}
