package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716630ufC {
    public static final Map<String, C1716640ufD> LIZ = new LinkedHashMap();

    public static C1716640ufD LIZ(String str) {
        Map<String, C1716640ufD> map = LIZ;
        C1716640ufD c1716640ufD = (C1716640ufD) ((LinkedHashMap) map).get(str);
        if (c1716640ufD == null) {
            C1716640ufD c1716640ufD2 = new C1716640ufD();
            map.put(str, c1716640ufD2);
            return c1716640ufD2;
        }
        return c1716640ufD;
    }

    public static boolean LIZIZ(Message message, String str) {
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1716640ufD c1716640ufDLIZ = LIZ(conversationId);
        if (c1716640ufDLIZ.LIZIZ && (Intrinsics.areEqual(str, "onSendMessage") || Intrinsics.areEqual(str, "newMessageArrive"))) {
            IMLog.i("refresh when had last msg");
            c1716640ufDLIZ.LIZIZ = false;
            return true;
        }
        if (message.isSelf() && C1729600v07.LJIJJLI(message)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            if (list.size() > ImStoryChangeSetting.LIZ()) {
                list = list.subList(0, ImStoryChangeSetting.LIZ());
            }
            Iterator it = list.iterator();
            while (it.hasNext() && !LIZLLL((Message) it.next(), str)) {
            }
        }
    }

    public static boolean LIZLLL(Message message, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPostRefreshActionbarEvent ");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (message == null || message.getConversationId() == null || !LIZIZ(message, str)) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryPostRefreshActionbarEvent:from=");
        sb2.append(str);
        IMLog.i(StringBuilderCache.release(sb2));
        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_all_msg_change", "", true, false, null, false, 48));
        return true;
    }
}
