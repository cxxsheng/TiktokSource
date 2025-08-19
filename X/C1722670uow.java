package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722670uow {
    public static C1722680uox LIZ(SessionInfo sessionInfo, boolean z, Conversation conversation) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String str = "";
        if (!z && (sessionInfo instanceof SingleSessionInfo) && C1754270vdu.LJI().LJIIIIZZ()) {
            if (conversation != null) {
                String strLIZ2 = C563670Lww.LIZ(conversation);
                boolean z2 = !Intrinsics.areEqual(strLIZ2, "6-无效消息");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1 visible=");
                sb.append(z2);
                sb.append(" btclabel=");
                sb.append(strLIZ2);
                IMLog.e("ghosthigh", StringBuilderCache.release(sb));
                return new C1722680uox(z2, strLIZ2);
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII != null) {
                strLIZ = C563670Lww.LIZ(conversationLJII);
            } else {
                strLIZ = null;
            }
            boolean z3 = !Intrinsics.areEqual(strLIZ, "6-无效消息");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("2 visible=");
            sb2.append(z3);
            sb2.append(" btclabel=");
            sb2.append(strLIZ);
            IMLog.e("ghosthigh", StringBuilderCache.release(sb2));
            if (strLIZ != null) {
                str = strLIZ;
            }
            return new C1722680uox(z3, str);
        }
        IMLog.e("ghosthigh", "3 btclabel=");
        return new C1722680uox(false, "");
    }
}
