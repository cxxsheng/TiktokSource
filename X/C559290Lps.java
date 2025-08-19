package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559290Lps {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1729700v0H.LJII(msg.getConversationId(), msg.getSender(), msg.getSecSender(), msg);
    }

    public static boolean LIZIZ(FragmentActivity context, Message message) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (message != null) {
            if (C1729600v07.LJJJIL(message) || C1729600v07.LJJJJ(message)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
