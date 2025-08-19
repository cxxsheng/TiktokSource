package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakSwitchChangePosition;

/* renamed from: X.0v19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730240v19 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (LIZIZ(str) || C1730140v0z.LIZIZ(str) || ((Boolean) IMStreakSwitchChangePosition.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        IMUser iMUserLJIJJ;
        Integer numValueOf;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            if (conversationLJII != null) {
                iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "ImContinuingChatMilestoneExperiment-enableShow-1");
            } else {
                iMUserLJIJJ = null;
            }
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMMigrateConsecutiveChatSwitchExperiment ");
            if (iMUserLJIJJ != null) {
                numValueOf = Integer.valueOf(iMUserLJIJJ.getFollowStatus());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iMUserLJIJJ == null || iMUserLJIJJ.getFollowStatus() != 2) {
                return true;
            }
        }
        return false;
    }
}
