package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0uWU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711230uWU {
    public static final boolean LIZIZ(Member member) {
        if (member == null || member.getRole() != GroupRole.MANAGER.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Member member) {
        if (member == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Member member) {
        if (member == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + C1745330vPU.LIZ().LIZ();
        if ((member.getSilent() != BlockStatus.BLOCK.getValue() && member.getSilent() != BlockStatus.SERVER_BLOCK.getValue()) || member.getSilentUtilTime() <= jCurrentTimeMillis) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Member member) {
        Conversation conversationLJII;
        int i;
        if (member == null || (conversationLJII = C1723450uqC.LIZ().LJII(member.getConversationId())) == null) {
            return false;
        }
        if (LIZ(member)) {
            return true;
        }
        SpeakPermissionMode speakPermissionModeLJLIIL = ConversationExtKt.LJLIIL(conversationLJII);
        if (speakPermissionModeLJLIIL != null && (i = C1711220uWT.LIZ[speakPermissionModeLJLIIL.ordinal()]) != -1 && i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (member.getRole() == GroupRole.OWNER.getValue() || member.getSilent() == BlockStatus.SPEAKABLE.getValue()) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (member.getRole() == GroupRole.OWNER.getValue() || member.getRole() == GroupRole.MANAGER.getValue()) {
                return false;
            }
        } else {
            if (!ConversationExtKt.LLFFF(conversationLJII)) {
                return false;
            }
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if ((coreInfo == null || coreInfo.getSilentNormalOnly() != 0) && (member.getRole() == GroupRole.OWNER.getValue() || member.getRole() == GroupRole.MANAGER.getValue())) {
                return false;
            }
        }
        return true;
    }
}
