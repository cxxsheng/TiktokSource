package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Luy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562450Luy {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();

    public static String LIZ(Message message) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message.getMsgId());
        sb.append('-');
        sb.append(C1731290v2q.LIZ(C1740710vI2.LIZJ(), message, null));
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(Message message, SessionInfo sessionInfo, BaseContent baseContent) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        String strLIZ = LIZ(message);
        Map<String, Boolean> map = LIZ;
        if (map.containsKey(strLIZ)) {
            return;
        }
        EffectInfo effectInfoLIZJ = C0MZZ.LIZJ(baseContent);
        if (effectInfoLIZJ != null && effectInfoLIZJ.isSocialEffect()) {
            if (effectInfoLIZJ.canDuetTogether()) {
                str = "prop_video_co_shoot_btn";
            } else {
                str = "prop_video_play_btn";
            }
        } else {
            str = "prop_video_shoot_btn";
        }
        LIZLLL(message, baseContent, sessionInfo, str, null);
        map.put(strLIZ, Boolean.TRUE);
    }

    public static void LIZJ(Message message, SessionInfo sessionInfo, BaseContent baseContent) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        String strLIZ = LIZ(message);
        Map<String, Boolean> map = LIZIZ;
        if (map.containsKey(strLIZ)) {
            return;
        }
        EffectInfo effectInfoLIZJ = C0MZZ.LIZJ(baseContent);
        if (effectInfoLIZJ != null && effectInfoLIZJ.isSocialEffect()) {
            if (effectInfoLIZJ.canDuetTogether()) {
                str = "prop_detail_co_shoot_btn";
            } else {
                str = "prop_detail_play_btn";
            }
        } else {
            str = "prop_detail_shoot_btn";
        }
        LIZLLL(message, baseContent, sessionInfo, str, "im_item_play_page");
        map.put(strLIZ, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042 A[PHI: r12
      0x0042: PHI (r12v1 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) = 
      (r12v0 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
      (r12v5 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
     binds: [B:15:0x0029, B:23:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[PHI: r6
      0x0063: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:34:0x0061, B:32:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.im.core.model.Message r11, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r12, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r13, java.lang.String r14, java.lang.String r15) {
        /*
            r3 = 1
            r10 = 0
            if (r15 != 0) goto Le
            if (r13 == 0) goto Lc7
            boolean r0 = r13.getFromHalfScreen()
            if (r0 != r3) goto Lc7
            java.lang.String r15 = "chat_half"
        Le:
            java.lang.String r4 = r11.getConversationId()
            int r1 = r11.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r1 != r0) goto Lc4
            r2 = 1
        L1b:
            java.lang.String r8 = ""
            if (r2 == 0) goto Lba
            r5 = r8
        L20:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            r1 = 0
            java.lang.String r9 = X.C1731290v2q.LIZ(r0, r11, r1)
            if (r12 != 0) goto L42
            java.lang.Object r12 = r11.getContentObj()
            if (r12 != 0) goto L39
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r12 = r0.LJLIL(r11, r3)
        L39:
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 != 0) goto L3e
            r12 = r1
        L3e:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r12 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r12
            if (r12 == 0) goto L46
        L42:
            com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo r1 = X.C0MZZ.LIZJ(r12)
        L46:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r4)
            if (r2 == 0) goto Lb7
            java.lang.String r7 = "group"
        L52:
            if (r1 == 0) goto Lb5
            boolean r1 = r1.isDuetType()
        L58:
            if (r0 == 0) goto L60
            java.lang.String r6 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJI(r0)
            if (r6 != 0) goto L63
        L60:
            r6 = r8
            if (r0 == 0) goto L67
        L63:
            int r10 = r0.getMemberCount()
        L67:
            java.lang.String r3 = java.lang.String.valueOf(r10)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "prop_name"
            r2.put(r0, r8)
            java.lang.String r0 = "prop_id"
            r2.put(r0, r9)
            if (r1 == 0) goto Lb2
            java.lang.String r1 = "1"
        L7e:
            java.lang.String r0 = "is_im_co_shoot"
            r2.put(r0, r1)
            java.lang.String r0 = "enter_from"
            r2.put(r0, r15)
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r14)
            if (r0 == 0) goto L93
            java.lang.String r0 = "enter_method"
            r2.put(r0, r14)
        L93:
            java.lang.String r0 = "chat_type"
            r2.put(r0, r7)
            java.lang.String r0 = "conversation_id"
            r2.put(r0, r4)
            java.lang.String r0 = "to_user_id"
            r2.put(r0, r5)
            java.lang.String r0 = "group_category"
            r2.put(r0, r6)
            java.lang.String r0 = "group_user_cnt"
            r2.put(r0, r3)
            java.lang.String r0 = "im_prop_shoot_entrance_show"
            X.C1866710yZG.LJFF(r0, r2)
            return
        Lb2:
            java.lang.String r1 = "0"
            goto L7e
        Lb5:
            r1 = 0
            goto L58
        Lb7:
            java.lang.String r7 = "private"
            goto L52
        Lba:
            long r0 = r11.getSender()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            goto L20
        Lc4:
            r2 = 0
            goto L1b
        Lc7:
            java.lang.String r15 = "chat"
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C562450Luy.LIZLLL(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.lang.String, java.lang.String):void");
    }
}
