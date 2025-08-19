package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQA {
    public static Map LIZ(String conversationId, String featureId) {
        String strLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null || (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII)) == null) {
            return null;
        }
        return C1833720xi3.LIZLLL(strLJJLIIIJLLLLLLLZ, featureId);
    }
}
