package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;

/* renamed from: X.0vd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1753740vd3 extends C1753680vcx {
    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public final boolean LJIJJ(Conversation conversation) {
        return false;
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public boolean LJJI() {
        return !(this instanceof C1753750vd4);
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public String LJJJ() {
        return "other";
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public boolean LJJJJ() {
        return !(this instanceof C1753750vd4);
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public boolean LJJLJLI() {
        return !(this instanceof C1753750vd4);
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public final boolean LJFF(Conversation conversation) {
        int role;
        Member member;
        if (conversation != null && (member = conversation.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public final boolean LJIJJLI(Conversation conversation) {
        int role;
        Member member;
        if (conversation != null && (member = conversation.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
            return true;
        }
        return false;
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public final boolean LJJJLIIL(Conversation conversation) {
        if (conversation != null) {
            Member member = conversation.getMember();
            if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                return true;
            }
            Member member2 = conversation.getMember();
            if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1753680vcx, X.InterfaceC2249731Cum
    public boolean LJJLIIIJJI(Conversation conversation) {
        int role;
        Member member;
        if (conversation != null && (member = conversation.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
            return false;
        }
        return true;
    }
}
