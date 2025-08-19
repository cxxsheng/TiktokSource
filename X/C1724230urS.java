package X;

import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0urS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724230urS {
    public static final LRUCache<String, String> LIZ = new LRUCache<>(100);

    public static Boolean LIZ(Message message, C1724660us9 c1724660us9) {
        boolean z;
        String conversationId;
        Intrinsics.checkNotNullParameter(message, "message");
        String strLIZ = ReportMsgUtil.LIZ(c1724660us9);
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (conversationId = message.getConversationId()) == null) {
            return null;
        }
        LRUCache<String, String> lRUCache = LIZ;
        boolean zAreEqual = true ^ Intrinsics.areEqual(lRUCache.LIZIZ(conversationId), strLIZ);
        lRUCache.LIZJ(conversationId, strLIZ);
        return Boolean.valueOf(zAreEqual);
    }
}
