package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20456814uR {
    public static final C20440214rl LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        C20440214rl c20440214rl = new C20440214rl();
        c20440214rl.LIZ = user.getUid();
        c20440214rl.LIZIZ = user.getSecUid();
        return c20440214rl;
    }

    public static final boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            return true;
        }
        return false;
    }
}
