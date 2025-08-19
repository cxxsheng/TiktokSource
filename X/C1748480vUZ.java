package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748480vUZ {
    public static final C1748480vUZ LIZ = new C1748480vUZ();

    public static void LIZIZ(Conversation conversation, int i) {
        GroupNoticeContent groupNoticeContent = new GroupNoticeContent();
        groupNoticeContent.setType(i);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.content(GsonUtil.LJIIJJI(groupNoticeContent));
        builderLIZ.msgType(1001);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        CommonExtKt.addMessage(messageBuild, null);
    }

    public static void LIZJ(Conversation conversation, CreateGroupParams params) {
        Member member;
        Intrinsics.checkNotNullParameter(params, "params");
        if (conversation != null && params.getShowGroupPasswordCard()) {
            if (conversation.isMember() && (member = conversation.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
                String conversationId = conversation.getConversationId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addGroupInvitePasswordForOwner:");
                sb.append(conversationId);
                IMLog.i(StringBuilderCache.release(sb));
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                builderLIZ.conversation(conversation);
                builderLIZ.msgType(1008);
                Intrinsics.checkNotNull(conversationId);
                builderLIZ.content(GsonUtil.LJIIJJI(new SetUpGroupInvitePasswordContent(conversationId, 2)));
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(2);
                CommonExtKt.addMessage(messageBuild, null);
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
                C1845650y1I.LIZLLL(c1754050vdYLJ, conversationId, true);
                return;
            }
            IMLog.i("addGroupInvitePasswordForOwner not work,cause not owner!");
        }
    }

    public static void LIZ(Conversation conversation, int i) {
        SystemContent systemContent;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (i != 1) {
            if (i != 3) {
                if (!conversation.isMute()) {
                    return;
                }
                systemContent = new SystemContent();
                systemContent.setType(9994);
                systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f114730));
                SystemContent.Key key = new SystemContent.Key();
                key.setAction(4);
                key.setLink("GroupMsgReminderSettingDialog");
                key.setKey(ProfileManager.VERSION);
                key.setName(C0FEA.LIZ(R.string.__res_0x7f114732));
                key.setExtra(MapsKt__MapsKt.mapOf(new Pair("conversation_id", conversation.getConversationId()), new Pair("_reminder", ProfileManager.VERSION)));
                systemContent.setTemplate(new SystemContent.Key[]{key});
            } else {
                systemContent = new SystemContent();
                systemContent.setType(9994);
                systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f114731));
                SystemContent.Key key2 = new SystemContent.Key();
                key2.setAction(4);
                key2.setLink("GroupMsgReminderSettingDialog");
                key2.setKey(ProfileManager.VERSION);
                key2.setName(C0FEA.LIZ(R.string.__res_0x7f114733));
                key2.setExtra(MapsKt__MapsJVMKt.mapOf(new Pair("conversation_id", conversation.getConversationId())));
                systemContent.setTemplate(new SystemContent.Key[]{key2});
            }
        } else {
            systemContent = new SystemContent();
            systemContent.setType(9994);
            systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f1144d9));
            SystemContent.Key key3 = new SystemContent.Key();
            key3.setAction(4);
            key3.setLink("GroupChatDetailActivity");
            key3.setKey(ProfileManager.VERSION);
            key3.setName(C0FEA.LIZ(R.string.__res_0x7f114604));
            key3.setExtra(MapsKt__MapsJVMKt.mapOf(new Pair("conversation_id", conversation.getConversationId())));
            systemContent.setTemplate(new SystemContent.Key[]{key3});
        }
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        CommonExtKt.addMessage(messageBuild, null);
    }
}
