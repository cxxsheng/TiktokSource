package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391090FEy {
    public static final HashMap<String, LinkedHashSet<String>> LIZ = new HashMap<>();

    public static boolean LIZ(Message message, String eventName) {
        String conversationId;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String uuid = null;
        if (message != null) {
            conversationId = message.getConversationId();
            uuid = message.getUuid();
        } else {
            conversationId = null;
        }
        if (conversationId != null && conversationId.length() != 0 && uuid != null && uuid.length() != 0) {
            HashMap<String, LinkedHashSet<String>> map = LIZ;
            if (map.containsKey(conversationId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uuid);
                sb.append(eventName);
                String strRelease = StringBuilderCache.release(sb);
                LinkedHashSet<String> linkedHashSet = map.get(conversationId);
                if (linkedHashSet != null) {
                    if (linkedHashSet.contains(strRelease)) {
                        return true;
                    }
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                    map.put(conversationId, linkedHashSet);
                }
                linkedHashSet.add(strRelease);
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uuid);
            sb2.append(eventName);
            String strRelease2 = StringBuilderCache.release(sb2);
            LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<>();
            linkedHashSet2.add(strRelease2);
            map.put(conversationId, linkedHashSet2);
        }
        return false;
    }
}
