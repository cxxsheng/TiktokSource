package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFlameNotShowInBAccount;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0v0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730140v0z {
    public static int LIZ;

    static {
        int i = C1754050vdY.LJ().LIZ.getInt("key_chat_milestone_switch", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChatMilestoneSwitch:");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        LIZ = i;
    }

    public static boolean LIZIZ(String str) {
        if (!((Boolean) ImFlameNotShowInBAccount.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return LIZ(str);
    }

    public static boolean LIZ(String str) {
        IMUser iMUserLJIJJ;
        if (C0FQE.LIZIZ().isNewBusinessAccount()) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curLogin user is B account conversationId is ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return true;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "ImContinuingChatMilestoneExperiment-enableShow-1");
        } else {
            iMUserLJIJJ = null;
        }
        if (iMUserLJIJJ == null || !iMUserLJIJJ.isNewBusinessAccount()) {
            return false;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("curSingle conversation other  is B account conversationId is ");
        sb2.append(str);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return true;
    }
}
