package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLM {
    public static void LIZ(Message message, Context context) {
        C0IUZ c0iuz;
        String str;
        if (message == null || context == null || !(context instanceof FragmentActivity) || (c0iuz = (C0IUZ) ViewModelProviders.of((FragmentActivity) context).get(C0IUZ.class)) == null || c0iuz.a.contains(message.getUuid())) {
            return;
        }
        String conversationId = message.getConversationId();
        if (conversationId != null) {
            int conversationType = message.getConversationType();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", C0IF4.LJ(conversationId));
            if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            C1866710yZG.LJFF("chat_emoji_feedback_show", c1849320y7D.builder());
        }
        Set<String> set = c0iuz.a;
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        set.add(uuid);
    }
}
