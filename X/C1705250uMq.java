package X;

import com.bytedance.im.core.model.Message;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705250uMq {
    public static final Map<String, C1705260uMr> LIZ = new LinkedHashMap();
    public static C1705260uMr LIZIZ;

    static {
        new LinkedHashSet();
    }

    public static C1705260uMr LIZ(String str) {
        Map<String, C1705260uMr> map = LIZ;
        C1705260uMr c1705260uMr = (C1705260uMr) ((LinkedHashMap) map).get(str);
        if (c1705260uMr == null) {
            C1705260uMr c1705260uMr2 = new C1705260uMr();
            map.put(str, c1705260uMr2);
            return c1705260uMr2;
        }
        return c1705260uMr;
    }

    public static void LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationId() == null) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1705260uMr c1705260uMrLIZ = LIZ(conversationId);
        if (!c1705260uMrLIZ.LJI.contains(Long.valueOf(message.getMsgId()))) {
            c1705260uMrLIZ.LJI.add(Long.valueOf(message.getMsgId()));
            c1705260uMrLIZ.LJII.add(message);
        }
    }

    @JvmStatic
    public static final void LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationId() == null) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1705260uMr c1705260uMrLIZ = LIZ(conversationId);
        if (!c1705260uMrLIZ.LIZJ.contains(Long.valueOf(message.getMsgId()))) {
            if (message.getMsgId() != 0) {
                c1705260uMrLIZ.LIZJ.add(Long.valueOf(message.getMsgId()));
            }
            c1705260uMrLIZ.LJFF.add(message);
        }
    }
}
