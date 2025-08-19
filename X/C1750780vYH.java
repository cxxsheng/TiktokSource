package X;

import com.bytedance.im.core.model.Message;

/* renamed from: X.0vYH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750780vYH {
    public static long LIZ(Message message) {
        if (message == null) {
            return 0L;
        }
        if (message.getMsgType() == 5 && message.getLocalExt() != null && message.getLocalExt().containsKey("awe:create_time")) {
            String str = message.getLocalExt().get("awe:create_time");
            if (str != null) {
                return Long.valueOf(str).longValue();
            }
            return message.getCreatedAt();
        }
        return message.getCreatedAt();
    }
}
