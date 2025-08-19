package X;

import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722940upN {
    public static final List<String> LIZ = new ArrayList();

    public static void LIZ(Conversation conversation, Map map) {
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        String conversationId = null;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("enter_from", (String) ((HashMap) map).get("enter_from"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) ((HashMap) map).get("enter_method"));
        c1849320y7DLJI.LJJIFFI("ai_name", (String) ((HashMap) map).get("ai_name"));
        c1849320y7DLJI.LJJIFFI("ai_user_id", (String) ((HashMap) map).get("ai_user_id"));
        c1849320y7DLJI.LJJIFFI("format_owner_id", (String) ((HashMap) map).get("format_owner_id"));
        c1849320y7DLJI.LJJIFFI("click_type", (String) ((HashMap) map).get("click_type"));
        c1849320y7DLJI.LJJIFFI("user_role", C1854550yFe.LJJIJIL(conversation));
        if (((HashMap) map).get("if_allow_msg_first") != null) {
            c1849320y7DLJI.LJJIFFI("if_allow_msg_first", (String) ((HashMap) map).get("if_allow_msg_first"));
        }
        if (((HashMap) map).get("params_for_activity") != null) {
            c1849320y7DLJI.LJJIFFI("params_for_activity", (String) ((HashMap) map).get("params_for_activity"));
        }
        platformAbility.getMobEvent().onEventV3("group_ai_role_manage", c1849320y7DLJI.builder());
    }

    public static void LIZIZ(Conversation conversation, String eventName, Map map) {
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String conversationId = null;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("enter_from", (String) ((HashMap) map).get("enter_from"));
        c1849320y7DLJI.LJJIFFI("user_role", C1854550yFe.LJJIJIL(conversation));
        if (((HashMap) map).get("ai_role_cnt") != null) {
            c1849320y7DLJI.LJJIFFI("ai_role_cnt", (String) ((HashMap) map).get("ai_role_cnt"));
        }
        if (((HashMap) map).get("ai_name") != null) {
            c1849320y7DLJI.LJJIFFI("ai_name", (String) ((HashMap) map).get("ai_name"));
        }
        if (((HashMap) map).get("ai_user_id") != null) {
            c1849320y7DLJI.LJJIFFI("ai_user_id", (String) ((HashMap) map).get("ai_user_id"));
        }
        if (((HashMap) map).get("format_owner_id") != null) {
            c1849320y7DLJI.LJJIFFI("format_owner_id", (String) ((HashMap) map).get("format_owner_id"));
        }
        if (((HashMap) map).get("click_type") != null) {
            c1849320y7DLJI.LJJIFFI("click_type", (String) ((HashMap) map).get("click_type"));
        }
        platformAbility.getMobEvent().onEventV3(eventName, c1849320y7DLJI.builder());
    }

    public static void LIZJ(Conversation conversation, String eventName, Map map) {
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String conversationId = null;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("enter_from", (String) ((HashMap) map).get("enter_from"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) ((HashMap) map).get("enter_method"));
        c1849320y7DLJI.LJJIFFI("user_role", C1854550yFe.LJJIJIL(conversation));
        if (((HashMap) map).get("ai_name") != null) {
            c1849320y7DLJI.LJJIFFI("ai_name", (String) ((HashMap) map).get("ai_name"));
        }
        if (((HashMap) map).get("ai_user_id") != null) {
            c1849320y7DLJI.LJJIFFI("ai_user_id", (String) ((HashMap) map).get("ai_user_id"));
        }
        if (((HashMap) map).get("format_owner_id") != null) {
            c1849320y7DLJI.LJJIFFI("format_owner_id", (String) ((HashMap) map).get("format_owner_id"));
        }
        platformAbility.getMobEvent().onEventV3(eventName, c1849320y7DLJI.builder());
    }

    public static void LIZLLL(String eventName, Conversation conversation, String itemName, String str) {
        String strLJJJI;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        String conversationId = null;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
            strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
        } else {
            strLJJJI = null;
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
        c1849320y7DLJI.LJJIFFI("group_category", strLJJJI);
        c1849320y7DLJI.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7DLJI.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7DLJI.LJJIFFI("user_role", C1854550yFe.LJJIJIL(conversation));
        c1849320y7DLJI.LJJIFFI("item_name", itemName);
        c1849320y7DLJI.LJJIFFI("status", str);
        platformAbility.getMobEvent().onEventV3(eventName, c1849320y7DLJI.builder());
    }
}
