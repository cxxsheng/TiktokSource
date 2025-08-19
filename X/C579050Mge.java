package X;

import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bd.im.model.group.join.GroupInviteCardMsgSource;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579050Mge {
    public static final C579050Mge LIZ = new C579050Mge();

    public static void LIZIZ(Conversation conversation, GroupInviteCardInfo groupInviteCardInfo) {
        Integer numValueOf;
        String displayName;
        String strLJJJJZ = ConversationExtKt.LJJJJZ(conversation);
        String strLJJJJZI = ConversationExtKt.LJJJJZI(conversation);
        if (conversation != null) {
            numValueOf = Integer.valueOf(conversation.getMemberCount());
        } else {
            numValueOf = 1;
        }
        groupInviteCardInfo.setGroupMemberCount(numValueOf);
        groupInviteCardInfo.setGroupOwnerUid(strLJJJJZ);
        groupInviteCardInfo.setSecGroupOwnerUid(strLJJJJZI);
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJJJJZ;
        userRequestParam.LIZIZ = strLJJJJZI;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "GroupInviteMsgHelper-buildGroupInviteContent";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam2);
        if (iMUserLJJIFFI == null || (displayName = iMUserLJJIFFI.getDisplayName()) == null) {
            displayName = "";
        }
        groupInviteCardInfo.setGroupOwnerNickname(displayName);
        groupInviteCardInfo.setInGroup(1);
    }

    public static GroupInviteContent LIZ(int i, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            return null;
        }
        GroupInviteCardInfo groupInviteCardInfo = new GroupInviteCardInfo();
        groupInviteCardInfo.setFromUserId(String.valueOf(C568800MCl.LIZLLL()));
        groupInviteCardInfo.setFromUserSecId(C568800MCl.LIZJ());
        groupInviteCardInfo.setGroupCreateType(ConversationExtKt.LJJJJ(conversationLJII));
        groupInviteCardInfo.setConversationId(conversationLJII.getConversationId());
        groupInviteCardInfo.setConversationShortId(String.valueOf(conversationLJII.getConversationShortId()));
        groupInviteCardInfo.setSource(Integer.valueOf(GroupInviteCardMsgSource.DEFAULT_SEND.getValue()));
        C1838770xqC.LIZ.getClass();
        UrlModel urlModelLIZIZ = C1835430xko.LIZIZ(conversationLJII);
        if (urlModelLIZIZ != null) {
            groupInviteCardInfo.setGroupIcon(urlModelLIZIZ);
        }
        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
        if (coreInfo != null) {
            groupInviteCardInfo.setGroupName(coreInfo.getName());
        }
        groupInviteCardInfo.setScene(Integer.valueOf(i));
        groupInviteCardInfo.setVipGroup(Boolean.valueOf(ConversationExtKt.LLJJIJIIJIL(conversationLJII)));
        groupInviteCardInfo.setInterestGroup(Boolean.valueOf(ConversationExtKt.LLIIIZ(conversationLJII)));
        LIZ.getClass();
        LIZIZ(conversationLJII, groupInviteCardInfo);
        return GroupInviteContent.Companion.obtain(groupInviteCardInfo);
    }

    public static boolean LIZJ(String conversationId, List uidList, boolean z, int i, C1724660us9 c1724660us9, InterfaceC1709990uUU interfaceC1709990uUU) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        GroupInviteContent groupInviteContentLIZ = LIZ(i, conversationId);
        if (groupInviteContentLIZ == null) {
            return false;
        }
        if (z) {
            GroupInviteCardInfo groupInviteCardInfo = groupInviteContentLIZ.getGroupInviteCardInfo();
            if (groupInviteCardInfo != null && Intrinsics.areEqual(groupInviteCardInfo.isInterestGroup(), Boolean.TRUE)) {
                GroupInviteCardInfo groupInviteCardInfo2 = groupInviteContentLIZ.getGroupInviteCardInfo();
                if (groupInviteCardInfo2 != null) {
                    groupInviteCardInfo2.setCardType(2);
                }
            } else {
                GroupInviteCardInfo groupInviteCardInfo3 = groupInviteContentLIZ.getGroupInviteCardInfo();
                if (groupInviteCardInfo3 != null && Intrinsics.areEqual(groupInviteCardInfo3.isVipGroup(), Boolean.TRUE)) {
                    GroupInviteCardInfo groupInviteCardInfo4 = groupInviteContentLIZ.getGroupInviteCardInfo();
                    if (groupInviteCardInfo4 != null) {
                        groupInviteCardInfo4.setCardType(3);
                    }
                } else {
                    GroupInviteCardInfo groupInviteCardInfo5 = groupInviteContentLIZ.getGroupInviteCardInfo();
                    if (groupInviteCardInfo5 != null) {
                        groupInviteCardInfo5.setCardType(1);
                    }
                }
            }
        }
        Iterator it = uidList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZJ(str);
            c1743650vMmLIZIZ.LJIIJ(groupInviteContentLIZ);
            C1744080vNT.LIZ(groupInviteContentLIZ, C1754620veT.LIZJ(str), LinkScene.BATCH_OPERATOR);
            if (c1724660us9 != null) {
                c1743650vMmLIZIZ.LJI(c1724660us9);
            }
            if (interfaceC1709990uUU != null) {
                c1743650vMmLIZIZ.LJFF(interfaceC1709990uUU);
            } else {
                c1743650vMmLIZIZ.LJII();
            }
        }
        return true;
    }
}
