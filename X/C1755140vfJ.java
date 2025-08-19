package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755140vfJ {
    public static void LIZ(InterfaceC1755150vfK interfaceC1755150vfK, Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        HashSet<IMEnum.ConversationChangeReason> hashSet;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (updateConversationInfo != null && (hashSet = updateConversationInfo.LJFF) != null && !hashSet.isEmpty()) {
            Iterator<IMEnum.ConversationChangeReason> it = hashSet.iterator();
            while (it.hasNext()) {
                IMEnum.ConversationChangeReason next = it.next();
                if (next == IMEnum.ConversationChangeReason.CORE_INFO_CHANGE || next == IMEnum.ConversationChangeReason.REFRESH_ALL) {
                    interfaceC1755150vfK.LJII(conversation);
                    return;
                }
            }
        }
    }
}
