package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747200vSV {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LJ = "";
    public String LJIIL = "";

    public final boolean LIZIZ() {
        if (!this.LJFF && !this.LIZ && !this.LIZIZ && !this.LIZLLL && !this.LIZJ && !this.LJII && !this.LJI && !this.LJIIIZ && !this.LJIIJ && !this.LJIIIIZZ && !this.LJIIJJI) {
            return false;
        }
        return true;
    }

    public final void LIZ(Conversation conversation, boolean z) {
        String str;
        String str2;
        String string;
        if (LIZIZ()) {
            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversation);
            HashMap map = new HashMap();
            String str3 = "";
            if (this.LJIIJ) {
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo == null || (string = Long.valueOf(coreInfo.getOwner()).toString()) == null) {
                    string = "";
                }
                map.put("anchor_id", string);
                str = this.LJIIL;
            } else if (this.LJII) {
                str = "host_birthday";
            } else if (this.LJIIIZ) {
                str = "anchor_day";
            } else if (this.LJI) {
                str = "fans_cnt";
            } else if (this.LJIIIIZZ) {
                str = "group_owner_certified";
            } else if (this.LJFF) {
                str = "at_by_others";
            } else if (this.LIZIZ) {
                str = "unread_coupon";
            } else if (this.LIZ) {
                str = "unread_group_owner_msg";
            } else if (this.LIZLLL) {
                str = "ask_for_update";
            } else if (this.LIZJ) {
                str = "poll";
            } else if (!this.LJIIJJI) {
                str = "";
            } else {
                str = "top_message";
            }
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            boolean z2 = false;
            if (coreInfo2 != null && coreInfo2.getOwner() == C568800MCl.LIZLLL()) {
                z2 = true;
            }
            if (z) {
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1848800y6N.LJJJJLL(conversationId, strLJJJLZIJ, str, map, z2);
                return;
            }
            map.put("group_create_type", ConversationExtKt.LJJJJ(conversation));
            if (ConversationExtKt.LLJJ(conversation)) {
                str3 = "social_group";
            } else if (ConversationExtKt.LLILZ(conversation)) {
                str3 = "public_group";
            }
            map.put("group_type_new", str3);
            if (!conversation.isMute()) {
                str2 = "recieve_all_msg";
            } else if (ConversationExtKt.LLILIL(conversation)) {
                str2 = "recieve_important_msg_only";
            } else {
                str2 = "mute_all_msg";
            }
            map.put("mute_status", str2);
            map.put("unread_msg_cnt", String.valueOf(conversation.getUnreadCount()));
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1848800y6N.LJJJJZ(conversationId2, strLJJJLZIJ, str, map, z2);
        }
    }
}
