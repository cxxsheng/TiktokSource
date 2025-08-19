package X;

import com.bytedance.im.core.model.Message;

/* renamed from: X.0Mj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580600Mj9 {
    public static boolean LIZ(Message message) {
        if (message == null || message.getSvrStatus() != 0 || message.getReadStatus() != 0 || message.getDeleted() != 0) {
            return false;
        }
        return true;
    }
}
