package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749290vVs {
    public final GroupMemberTagRequestParams LIZ = new GroupMemberTagRequestParams();

    public final void LIZIZ(GroupMemberTagRequestParams.ResultType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LJIIIIZZ = type;
    }

    public final void LIZJ(GroupMemberTagRequestParams.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LIZ = type;
    }

    public final void LIZ(String id) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(id, "id");
        GroupMemberTagRequestParams groupMemberTagRequestParams = this.LIZ;
        groupMemberTagRequestParams.LIZIZ = id;
        groupMemberTagRequestParams.LIZLLL = C1723450uqC.LIZ().LJII(id);
        GroupMemberTagRequestParams groupMemberTagRequestParams2 = this.LIZ;
        Conversation conversation = groupMemberTagRequestParams2.LIZLLL;
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = groupMemberTagRequestParams2.LIZJ;
        }
        groupMemberTagRequestParams2.LIZJ = lValueOf;
    }
}
