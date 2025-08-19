package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750130vXE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            return;
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setImprovedContinuesChatClickCount(conversationId, C1750190vXK.LIZ().getImprovedContinuesChatClickCount(conversationId) + 1);
    }

    public static boolean LIZIZ(String str) {
        long jLIZJ = C1737530vCu.LIZJ();
        IMKevaConfig.Companion.getClass();
        if (C20568815Tv.LIZIZ(jLIZJ) == C20568815Tv.LIZIZ(C1750190vXK.LIZ().getMyLastReceiveMessageTimeS(str))) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        long jLIZJ = C1737530vCu.LIZJ();
        IMKevaConfig.Companion.getClass();
        if (C20568815Tv.LIZIZ(jLIZJ) == C20568815Tv.LIZIZ(C1750190vXK.LIZ().getMyLastSendMessageTimeS(str))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (X.C1750190vXK.LIZ().getImprovedContinuesChatExposureCount(r1) < ((X.C1750180vXJ) com.ss.android.ugc.aweme.im.service.experiment.ImConsecutiveChatDaysRemindSetting.LIZIZ.getValue()).LIZ()) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.im.core.model.Conversation r10) {
        /*
            java.lang.String r0 = "conversation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r4 = r10.getConversationId()
            r3 = 1
            if (r4 != 0) goto Ld
            return r3
        Ld:
            int r0 = com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp.LIZ()
            r1 = 2
            r0 = r0 & 2
            r9 = 0
            if (r0 != r1) goto L4e
            r0 = 1
        L18:
            r2 = 4
            if (r0 != 0) goto L3c
            java.lang.String r1 = r10.getConversationId()
            if (r1 == 0) goto L7c
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            int r1 = r0.getImprovedContinuesChatExposureCount(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.service.experiment.ImConsecutiveChatDaysRemindSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0vXJ r0 = (X.C1750180vXJ) r0
            int r0 = r0.LIZ()
            if (r1 >= r0) goto L7c
        L3c:
            long r7 = r10.getUnreadCount()
            r5 = 0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L50
            X.0vUl r1 = X.C1748600vUl.LIZ
            java.lang.String r0 = "StreakRemindManagerunread count is over 0"
            X.C1748600vUl.LJFF(r1, r0, r4, r2)
            return r3
        L4e:
            r0 = 0
            goto L18
        L50:
            java.lang.String r1 = r10.getConversationId()
            if (r1 == 0) goto L6d
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            int r0 = r0.getImprovedContinuesChatClickCount(r1)
            if (r0 < r3) goto L6d
            X.0vUl r1 = X.C1748600vUl.LIZ
            java.lang.String r0 = "StreakRemindManageris already clicked"
            X.C1748600vUl.LJFF(r1, r0, r4, r2)
            return r3
        L6d:
            boolean r0 = LIZIZ(r4)
            if (r0 == 0) goto L7b
            X.0vUl r1 = X.C1748600vUl.LIZ
            java.lang.String r0 = "StreakRemindManageris receive msg"
            X.C1748600vUl.LJFF(r1, r0, r4, r2)
            return r3
        L7b:
            return r9
        L7c:
            X.0vUl r1 = X.C1748600vUl.LIZ
            java.lang.String r0 = "StreakRemindManageris over exposure count"
            X.C1748600vUl.LJFF(r1, r0, r4, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750130vXE.LIZLLL(com.bytedance.im.core.model.Conversation):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (X.C1750190vXK.LIZ().getGroupImprovedContinuesChatShowCount() >= ((X.C1750180vXJ) com.ss.android.ugc.aweme.im.service.experiment.ImConsecutiveChatDaysRemindSetting.LIZIZ.getValue()).LIZIZ()) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        if (X.C1750190vXK.LIZ().getSingleImprovedContinuesChatShowCount() >= ((X.C1750180vXJ) com.ss.android.ugc.aweme.im.service.experiment.ImConsecutiveChatDaysRemindSetting.LIZIZ.getValue()).LIZLLL()) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.im.core.model.Conversation r13, int r14) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750130vXE.LJ(com.bytedance.im.core.model.Conversation, int):boolean");
    }
}
