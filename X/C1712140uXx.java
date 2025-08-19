package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712140uXx extends AbstractC1727340uwT {
    public final Message LIZ;

    public C1712140uXx(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJI = C1724700usD.LJI(C576640Mcl.LIZ(this.LIZ));
        Intrinsics.checkNotNullExpressionValue(strLJI, "getMomentEnterFrom(...)");
        if (strLJI.length() > 0) {
            linkedHashMap.put("moment_enter_from", strLJI);
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId = this.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        long sender = this.LIZ.getSender();
        this.LIZ.getSecSender();
        linkedHashMap.put("fans_tag", C1854550yFe.LJJI(GroupMemberManager.LJI(sender, conversationId, "long_press_message")));
        return MapsKt__MapsKt.emptyMap();
    }
}
