package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20449514tG {
    public static final boolean LIZ(Message eachMsg) {
        String uid;
        GroupRole groupRole;
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        String content = eachMsg.getContent();
        if (content == null) {
            return false;
        }
        try {
            GroupNoticeContent groupNoticeContent = (GroupNoticeContent) GsonUtil.LJ(GroupNoticeContent.class, content);
            if (groupNoticeContent == null || !groupNoticeContent.isFirstInvite()) {
                return false;
            }
            int type = groupNoticeContent.getType();
            if (type != 100100 && type != 100113 && type != 100118) {
                return false;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
            if (conversationLJII == null) {
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                conversationLJII = SDKManager.o.getBeanCreateService().createConversation();
                conversationLJII.setIsMember(true);
                Member member = new Member();
                List<IMUser> activeUsers = groupNoticeContent.getActiveUsers();
                if (activeUsers != null && (iMUser = activeUsers.get(0)) != null) {
                    uid = iMUser.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, C0FQE.LIZ())) {
                    groupRole = GroupRole.OWNER;
                } else {
                    groupRole = GroupRole.VISITOR;
                }
                member.setRole(groupRole.getValue());
                conversationLJII.setMember(member);
                ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
                InterfaceC1848890y6W interfaceC1848890y6WLIZJ = C1838840xqJ.LIZIZ.LIZJ();
                String groupCreateType = groupNoticeContent.getGroupCreateType();
                if (groupCreateType == null) {
                    groupCreateType = "";
                }
                conversationCoreInfo.setExt(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("a:s_group_create_type", interfaceC1848890y6WLIZJ.LIZLLL(groupCreateType))));
                conversationLJII.setCoreInfo(conversationCoreInfo);
            }
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            return GroupConfigsManager.LLIIJLIL(conversationLJII);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.gro58", "isfiranorgr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
