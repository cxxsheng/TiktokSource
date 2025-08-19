package X;

import android.os.Message;

/* renamed from: X.0cYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020720cYl {
    public static boolean LIZ(Message message) {
        if (message != null && message.getData() != null && message.getData().getBoolean("is_from_feed_cache")) {
            return true;
        }
        return false;
    }
}
