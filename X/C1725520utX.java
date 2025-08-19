package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveSensitiveMobExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725520utX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1724660us9 c1724660us9, Message message, BaseContent baseContent) {
        Conversation conversationLJII;
        Object obj;
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1716830ufW.LIZ && ((Boolean) IMIncentiveSensitiveMobExp.LIZ.getValue()).booleanValue()) {
            if ((!(baseContent instanceof TextContent) && !(baseContent instanceof RefContent)) || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null) {
                return;
            }
            Pair[] pairArr = new Pair[9];
            Object obj2 = null;
            if (c1724660us9 != null) {
                obj = ((LinkedHashMap) c1724660us9.LJIILIIL).get("typing_time");
            } else {
                obj = null;
            }
            pairArr[0] = TuplesKt.to("typing_time", C1749990vX0.LJ(obj));
            if (c1724660us9 != null) {
                obj2 = ((LinkedHashMap) c1724660us9.LJIILIIL).get("speed");
            }
            pairArr[1] = TuplesKt.to("speed", C1749990vX0.LJ(obj2));
            InterfaceC1854770yG0 interfaceC1854770yG0LIZJ = C1855070yGU.LIZIZ.LIZJ();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            pairArr[2] = TuplesKt.to("is_in_incentive_chat", String.valueOf(interfaceC1854770yG0LIZJ.LIZLLL(conversationId) ? 1 : 0));
            pairArr[3] = TuplesKt.to("conversation_id", C1749990vX0.LJ(message.getConversationId()));
            pairArr[4] = TuplesKt.to("conv_short_id", C1749990vX0.LJ(Long.valueOf(conversationLJII.getConversationShortId())));
            pairArr[5] = TuplesKt.to("chat_type", ConversationExtKt.LJJLIIIJJIZ(conversationLJII));
            pairArr[6] = TuplesKt.to("con_session_id", ReportMsgUtil.LIZ(c1724660us9));
            pairArr[7] = TuplesKt.to("message_id", C1749990vX0.LJ(Long.valueOf(message.getMsgId())));
            pairArr[8] = TuplesKt.to("to_user_id", C1749990vX0.LJ(C11A6.LJII(conversationLJII)));
            C1866710yZG.LJFF("typing_speed", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r15, java.lang.String r16, java.lang.String r17, com.bytedance.im.core.model.Message r18, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r19) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1725520utX.LIZ(java.lang.String, java.lang.String, java.lang.String, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }
}
