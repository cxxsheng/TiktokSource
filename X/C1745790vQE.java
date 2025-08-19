package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745790vQE {
    public final Conversation LIZ;
    public final SessionInfo LIZIZ;

    public C1745790vQE(Conversation conversation, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = conversation;
        this.LIZIZ = sessionInfo;
    }

    public static Map LIZ(SessionInfo sessionInfo, ImBulletViewContent imBulletViewContent) {
        String enterFromForMob;
        String enterMethodForMob;
        String previousPage;
        Map<String, String> logExtras;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (sessionInfo == null || (enterFromForMob = sessionInfo.getEnterFromForMob()) == null) {
            enterFromForMob = "";
        }
        linkedHashMap.put("enter_from", enterFromForMob);
        if (sessionInfo == null || (enterMethodForMob = sessionInfo.getEnterMethodForMob()) == null) {
            enterMethodForMob = "";
        }
        linkedHashMap.put("enter_method", enterMethodForMob);
        if (sessionInfo == null || (previousPage = sessionInfo.getPreviousPage()) == null) {
            previousPage = "";
        }
        linkedHashMap.put("previous_page", previousPage);
        if (sessionInfo != null && (logExtras = sessionInfo.getLogExtras()) != null) {
            for (Map.Entry<String, String> entry : logExtras.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String conversationId = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        linkedHashMap.put("group_category", strLJJJI);
        linkedHashMap.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        if (strLJJLIIIJLLLLLLLZ != null) {
            str = strLJJLIIIJLLLLLLLZ;
        }
        linkedHashMap.put("group_create_type_new", str);
        if (imBulletViewContent != null && imBulletViewContent.getLiveInfo() != null) {
            linkedHashMap.put("enter_method", "group_live_cover");
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3 A[PHI: r7
      0x00d3: PHI (r7v27 java.lang.String) = (r7v0 java.lang.String), (r7v28 java.lang.String) binds: [B:35:0x00d1, B:33:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[PHI: r7
      0x00d7: PHI (r7v26 java.lang.String) = (r7v0 java.lang.String), (r7v27 java.lang.String) binds: [B:35:0x00d1, B:37:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db A[PHI: r6 r7
      0x00db: PHI (r6v1 java.lang.String) = (r6v64 java.lang.String), (r6v65 java.lang.String) binds: [B:39:0x00d9, B:37:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r7v1 java.lang.String) = (r7v26 java.lang.String), (r7v27 java.lang.String) binds: [B:39:0x00d9, B:37:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df A[PHI: r6 r7
      0x00df: PHI (r6v63 java.lang.String) = (r6v1 java.lang.String), (r6v64 java.lang.String) binds: [B:41:0x00dd, B:39:0x00d9] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r7v25 java.lang.String) = (r7v1 java.lang.String), (r7v26 java.lang.String) binds: [B:41:0x00dd, B:39:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1745870vQM LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r40, com.bytedance.im.core.model.Message r41, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r42, android.content.Context r43, java.util.Map<java.lang.String, java.lang.String> r44, java.lang.String r45) {
        /*
            Method dump skipped, instructions count: 1109
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745790vQE.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, android.content.Context, java.util.Map, java.lang.String):X.0vQM");
    }
}
