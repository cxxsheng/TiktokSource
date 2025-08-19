package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;

/* renamed from: X.0MaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575160MaN {
    public static final boolean LIZ(String str) {
        Conversation conversationLJII;
        if (str == null || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null || !conversationLJII.isGroupChat()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(String str) {
        Integer numValueOf;
        Member member;
        if (str == null) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.MANAGER.getValue();
        if (numValueOf == null || numValueOf.intValue() != value) {
            int value2 = GroupRole.OWNER.getValue();
            if (numValueOf == null || numValueOf.intValue() != value2) {
                return false;
            }
        }
        return true;
    }
}
