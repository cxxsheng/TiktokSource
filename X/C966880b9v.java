package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.Map;

/* renamed from: X.0b9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966880b9v {
    public static final int LIZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_member_limit")) != null && str.length() != 0) {
            return Integer.parseInt(str);
        }
        return 100;
    }
}
