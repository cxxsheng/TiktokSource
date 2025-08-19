package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyConditionSettings;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710350uV4 {
    public static final void LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        message.addLocalExt("key:local_edit_count", String.valueOf(message.getEditCount()));
        IMInternalProxy.get().getMessageService().LJIIJ(message);
    }

    public static final boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String strValueOf = String.valueOf(message.getEditCount());
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        String str = localExt.get("key:local_edit_count");
        if (str == null) {
            str = "0";
        }
        return !Intrinsics.areEqual(strValueOf, str);
    }

    public static final boolean LIZ(Message message) {
        long jCurrentTimeMillis;
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!LIZLLL(message)) {
            return false;
        }
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jCurrentTimeMillis = System.currentTimeMillis() + lLIZIZ.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (jCurrentTimeMillis - message.getCreatedAt() >= ImAbMessageModifyConditionSettings.LIZ().LIZLLL() || message.getEditCount() >= ImAbMessageModifyConditionSettings.LIZ().LIZ() || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null || conversationLJII.isDissolved() || !conversationLJII.isMember() || C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(com.bytedance.im.core.model.Message r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isSelf()
            r7 = 0
            if (r0 != 0) goto Ld
            return r7
        Ld:
            X.0b9C r0 = com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyConditionSettings.LIZ
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r8.getConversationId()
            com.bytedance.im.core.model.Conversation r6 = r1.LJII(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyConditionSettings.LIZIZ(r6)
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L61
            if (r6 == 0) goto La4
            boolean r0 = r6.isSingleChat()
            if (r0 != r2) goto La4
            r0 = 1
        L2c:
            r5 = 0
            r4 = 32
            if (r0 == 0) goto L62
            java.lang.String r0 = "edit"
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJJLI(r6, r0)
            if (r0 == 0) goto La6
            int r0 = r0.getFollowStatus()
            if (r0 != r3) goto La6
            boolean r0 = X.C1709040uSx.LJIIJJI(r8)
            if (r0 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            if (r6 == 0) goto L52
            java.lang.String r5 = r6.getConversationId()
        L52:
            r1.append(r5)
            java.lang.String r0 = " bot send msg, edit not support"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
        L61:
            return r7
        L62:
            boolean r0 = X.C1717240ugB.LIZLLL(r8)
            if (r0 == 0) goto L85
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            if (r6 == 0) goto L75
            java.lang.String r5 = r6.getConversationId()
        L75:
            r1.append(r5)
            java.lang.String r0 = " group assistant msg, edit not support"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r7
        L85:
            X.0b9C r0 = com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyConditionSettings.LIZ()
            java.util.List r1 = r0.LIZIZ()
            if (r1 == 0) goto L61
            int r0 = r8.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L61
            boolean r0 = X.C1731290v2q.LJIIL(r8)
            if (r0 == 0) goto Lc3
            return r7
        La4:
            r0 = 0
            goto L2c
        La6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            if (r6 == 0) goto Lb3
            java.lang.String r5 = r6.getConversationId()
        Lb3:
            r1.append(r5)
            java.lang.String r0 = " user not follow each other, edit not support"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r7
        Lc3:
            boolean r0 = r8.isRecalled()
            if (r0 != 0) goto Lf7
            boolean r0 = r8.isDeleted()
            if (r0 != 0) goto Lf7
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJIJIIJI(r8)
            if (r0 == 0) goto Lf7
            java.util.Map r1 = r8.getLocalExt()
            java.lang.String r0 = "key:local_disable_edit"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le8
            return r7
        Le8:
            int r0 = r8.getMsgStatus()
            if (r0 == r3) goto Lf6
            int r1 = r8.getMsgStatus()
            r0 = 5
            if (r1 == r0) goto Lf6
            return r7
        Lf6:
            return r2
        Lf7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1710350uV4.LIZLLL(com.bytedance.im.core.model.Message):boolean");
    }
}
