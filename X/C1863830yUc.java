package X;

import com.bytedance.im.core.internal.IMConstants;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863830yUc {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(long j, Conversation conversation) {
        if (conversation == null) {
            return -1;
        }
        long legalUid = conversation.getLegalUid();
        Long l = IMConstants.LIZ;
        if ((l == null || legalUid != l.longValue()) && conversation.getLegalUid() != j) {
            return -2;
        }
        if (conversation.getCoreInfo() == null) {
            return -3;
        }
        if (conversation.isSingleChat()) {
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!StringsKt__StringsKt.contains((CharSequence) conversationId, (CharSequence) String.valueOf(j), false)) {
                return -4;
            }
            return 1;
        }
        return 1;
    }
}
