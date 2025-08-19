package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397250Fb6 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(int i) {
        if (i == GroupRole.OWNER.getValue()) {
            return 10;
        }
        if (i == GroupRole.MANAGER.getValue()) {
            return 9;
        }
        GroupRole.ORDINARY.getValue();
        return 8;
    }

    public static boolean LIZLLL(Conversation conversation) {
        String string;
        ConversationCoreInfo coreInfo;
        ConversationCoreInfo coreInfo2;
        ConversationCoreInfo coreInfo3;
        String string2 = null;
        if (conversation != null && (coreInfo3 = conversation.getCoreInfo()) != null) {
            string = Long.valueOf(coreInfo3.getOwner()).toString();
        } else {
            string = null;
            if (conversation != null) {
            }
            return Intrinsics.areEqual(string, string2);
        }
        ConversationCoreInfo coreInfo4 = conversation.getCoreInfo();
        if (coreInfo4 != null) {
            string2 = Long.valueOf(coreInfo4.getCreatorUid()).toString();
        }
        if (conversation != null && (((coreInfo = conversation.getCoreInfo()) != null && coreInfo.getCreatorUid() == -1) || ((coreInfo2 = conversation.getCoreInfo()) != null && coreInfo2.getOwner() == -1))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need imSDK to update ");
            sb.append(conversation.getConversationId());
            IMLog.i("CreatorInfo", StringBuilderCache.release(sb));
            return true;
        }
        return Intrinsics.areEqual(string, string2);
    }

    public static boolean LJ(Conversation conversation, String str) {
        String string;
        ConversationCoreInfo coreInfo;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            string = Long.valueOf(coreInfo.getOwner()).toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, str);
    }

    @JvmStatic
    public static final int LIZIZ(String conversationId, String uid) {
        IMMember iMMember;
        Member member;
        Integer numValueOf;
        String string;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        List listLJIIJ = GroupMemberManager.LJIIJ(conversationId);
        if (listLJIIJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIJ) {
                Member member2 = ((IMMember) obj).getMember();
                if (member2 != null) {
                    string = Long.valueOf(member2.getUid()).toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(uid, string)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1 && (iMMember = (IMMember) arrayList.get(0)) != null && (member = iMMember.getMember()) != null && (numValueOf = Integer.valueOf(member.getRole())) != null) {
                return numValueOf.intValue();
            }
        }
        return GroupRole.ORDINARY.getValue();
    }

    public static void LJFF(String str, long j, int i, IRequestListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str == null) {
            return;
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
        String uid = String.valueOf(j);
        Intrinsics.checkNotNullParameter(uid, "uid");
        long jLJFF = C1748690vUu.LJFF(uid, listener);
        if (jLJFF > 0) {
            conversationModelImplLIZ.LJIJJ().K(jLJFF, i, listener);
        }
    }

    public static void LIZ(String str, List memberList, int i, IRequestListener iRequestListener) {
        ArrayList arrayList;
        String uidS;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        if (str == null) {
            return;
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
        if (memberList.isEmpty()) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) memberList).iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                if (iMContact != null && (uidS = iMContact.getUidS()) != null) {
                    arrayList.add(uidS);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            str2.toString();
            arrayList2.add(str2);
        }
        conversationModelImplLIZ.LJIJJ().e3(C1748690vUu.LJI(arrayList2), i, iRequestListener);
    }
}
