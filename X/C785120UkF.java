package X;

import com.bytedance.im.core.model.Conversation;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0UkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785120UkF {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String str) throws NumberFormatException {
        long j;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        long j2 = 0;
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            String str2 = localExt.get("a:key_special_emoji_check_message_index");
            if (str2 != null) {
                j = Long.parseLong(str2);
            } else {
                j = 0;
            }
            String str3 = localExt.get("a:key_special_emoji_check_suc_message_index");
            if (str3 != null) {
                j2 = Long.parseLong(str3);
            }
            return new Pair(Long.valueOf(j), Long.valueOf(j2));
        }
        return new Pair(0L, 0L);
    }
}
