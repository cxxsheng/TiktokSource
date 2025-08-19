package X;

import Y.AComparatorS87S0000000_36;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMShareGetConvSyncExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839710xri {
    public static final C1839710xri LIZ = new C1839710xri();

    public static List LJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS87S0000000_36(7));
    }

    public static boolean LJFF(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            IMUser iMUser = (IMUser) iMContact;
            int userNotSee = iMUser.getUserNotSee();
            PlatformAbility.LIZIZ.getProfile().LJIIL();
            if (userNotSee == 1 || iMUser.getFollowStatus() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LJI(IMContact iMContact, String source) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (iMContact instanceof IMUser) {
            return ((IMUser) iMContact).getUid();
        }
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getConversationId();
        }
        return null;
    }

    public final IMConversation LIZ(String str, boolean z) {
        Conversation conversationLJII;
        if (str == null) {
            return null;
        }
        if (!z) {
            conversationLJII = C1723450uqC.LIZ().LJIILL(str, false);
        } else {
            conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (((C1364400lV5) IMShareGetConvSyncExp.LIZIZ.getValue()).LIZ() && conversationLJII == null) {
                conversationLJII = C1723450uqC.LIZ().LJIILL(str, false);
            }
        }
        if (conversationLJII == null) {
            return null;
        }
        getClass();
        return LIZIZ(conversationLJII, true, false);
    }

    public static IMConversation LIZIZ(Conversation conversation, boolean z, boolean z2) {
        ConversationCoreInfo coreInfo;
        String name;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if ((z && C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) || (coreInfo = conversation.getCoreInfo()) == null || (name = coreInfo.getName()) == null || name.length() == 0) {
            return null;
        }
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(conversation.getConversationId());
        iMConversation.setConversationShortId(conversation.getConversationShortId());
        iMConversation.setConversationAvatar(C1754270vdu.LIZLLL().LJJII(conversation));
        iMConversation.setConversationType(conversation.getConversationType());
        iMConversation.setConversationMemberCount(conversation.getMemberCount());
        iMConversation.setStickTop(conversation.isStickTop());
        iMConversation.setMember(conversation.isMember());
        iMConversation.setGroupStatusValid(ConversationExtKt.LLIIII(conversation));
        iMConversation.setConversationName(conversation.getCoreInfo().getName());
        iMConversation.setType(1);
        iMConversation.setFansGroup(ConversationExtKt.LLD(conversation));
        iMConversation.setGroupType(Integer.parseInt(ConversationExtKt.LJJJJ(conversation)));
        iMConversation.setNewGroupType(ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
        iMConversation.setGroupTypeMob(ConversationExtKt.LJJJLZIJ(conversation));
        iMConversation.setNormalGroup(ConversationExtKt.LLIL(conversation));
        iMConversation.setStatus(conversation.getStatus());
        if (z2) {
            iMConversation.setCoreInfo(conversation.getCoreInfo());
        }
        return iMConversation;
    }

    public final IMContact LIZLLL(String str, int i, boolean z, List uidFilterList, String str2) {
        IMContact iMContactLJJ;
        Intrinsics.checkNotNullParameter(uidFilterList, "uidFilterList");
        if (CollectionsKt___CollectionsKt.contains(uidFilterList, str) || CollectionsKt___CollectionsKt.contains(uidFilterList, str2)) {
            return null;
        }
        if (i == 1) {
            return PlatformAbility.LIZIZ.getShare().getSharePanelFlowContact();
        }
        if (str != null) {
            if (IMShareGetConvSyncExp.LIZ()) {
                C0FF8 c0ff8 = new C0FF8();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = str;
                userRequestParam.LIZIZ = null;
                c0ff8.LIZ.LJ = "share_panel";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                iMContactLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            } else {
                C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
                c194974119tLJIILLIIL.getClass();
                List listLJII = C194974119t.LJII("LoaderExt", listListOf, null);
                Intrinsics.checkNotNullExpressionValue(listLJII, "findWithUidsOrSecUids(...)");
                iMContactLJJ = (IMContact) CollectionsKt___CollectionsKt.firstOrNull(listLJII);
            }
            if (iMContactLJJ != null) {
                return iMContactLJJ;
            }
        }
        return LIZ(str2, z);
    }
}
