package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ul0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720230ul0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message message, SessionInfo sessionInfo) {
        int iIntValue;
        Integer intOrNull;
        String localExtValue = message.getLocalExtValue("a:big_card_show_count");
        if (localExtValue != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(localExtValue)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (sessionInfo != null) {
            int iHashCode = sessionInfo.hashCode();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (iHashCode == C1719980ukb.LIZLLL(conversationId).LJFF) {
                iIntValue--;
            }
        }
        if (iIntValue >= 5) {
            return false;
        }
        return true;
    }
}
