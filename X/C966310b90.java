package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.ActionBarServiceGroupTypeWhiteList;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.ActionBarServiceNewGroupTypeWhiteList;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashSet;

/* renamed from: X.0b90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966310b90 {
    public static boolean LIZ(Conversation conversation) {
        if (conversation != null) {
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
            if (strLJJLIIIJLLLLLLLZ != null) {
                ActionBarServiceNewGroupTypeWhiteList.LIZ.getClass();
                return ((HashSet) ActionBarServiceNewGroupTypeWhiteList.LIZJ.getValue()).contains(strLJJLIIIJLLLLLLLZ);
            }
            if (conversation != null) {
                String strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                ActionBarServiceGroupTypeWhiteList.LIZ.getClass();
                if (((HashSet) ActionBarServiceGroupTypeWhiteList.LIZJ.getValue()).contains(strLJJJJ)) {
                    return true;
                }
                String strLJJLIIIJLLLLLLLZ2 = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
                if (strLJJLIIIJLLLLLLLZ2 != null) {
                    ActionBarServiceGroupTypeWhiteList.LIZ.getClass();
                    if (((HashSet) ActionBarServiceGroupTypeWhiteList.LIZJ.getValue()).contains(strLJJLIIIJLLLLLLLZ2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
