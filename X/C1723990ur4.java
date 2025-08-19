package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ur4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723990ur4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String convId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(convId, "convId");
        if (z) {
            str = "click_group_chain_entrance";
        } else {
            str = "show_group_chain_entrance";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII == null) {
            return;
        }
        C1866710yZG.LJFF(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance", "plus_panel"), TuplesKt.to("conversation_id", convId), TuplesKt.to("group_category", ConversationExtKt.LJJJI(conversationLJII)), TuplesKt.to("group_create_type", ConversationExtKt.LJJJJ(conversationLJII)), TuplesKt.to("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII)), TuplesKt.to("group_user_num", String.valueOf(conversationLJII.getMemberCount()))));
    }

    public static void LIZJ(boolean z, String str, GroupChainsContent groupChainsContent) {
        String str2;
        String startChainsUid;
        String str3;
        if (z) {
            str2 = "click_join_group_chain_entrance";
        } else {
            str2 = "show_join_group_chain_entrance";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("conversation_id", str);
        pairArr[1] = TuplesKt.to("group_category", ConversationExtKt.LJJJI(conversationLJII));
        pairArr[2] = TuplesKt.to("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        pairArr[3] = TuplesKt.to("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        pairArr[4] = TuplesKt.to("group_user_num", String.valueOf(conversationLJII.getMemberCount()));
        pairArr[5] = TuplesKt.to("user_role", ChatProfileLogger.LIZLLL(conversationLJII));
        if (groupChainsContent != null) {
            startChainsUid = groupChainsContent.getStartChainsUid();
        } else {
            startChainsUid = null;
        }
        if (Intrinsics.areEqual(startChainsUid, PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[6] = TuplesKt.to("is_own", str3);
        C1866710yZG.LJFF(str2, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public static void LIZ(String str, String type, String from, String str2, long j, boolean z, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("conversation_id", str);
        pairArr[1] = TuplesKt.to("type", type);
        pairArr[2] = TuplesKt.to("enter_from", from);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        pairArr[3] = TuplesKt.to("is_success", str5);
        pairArr[4] = TuplesKt.to("duration", String.valueOf(j));
        pairArr[5] = TuplesKt.to("chains_id", str2);
        pairArr[6] = TuplesKt.to("error_code", str3);
        pairArr[7] = TuplesKt.to("error_msg", str4);
        C1866710yZG.LJFF("group_chains_monitor", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
