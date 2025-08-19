package X;

/* renamed from: X.0FXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396010FXw {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (r2.contains(java.lang.Integer.valueOf(r0)) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.im.core.model.Message r6) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJIL(r0)
            r3 = 1
            if (r0 == 0) goto L9a
            X.07rD r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMAICannotShowMsgSetting.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMAICannotShowMsgSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.07rD r0 = (X.C2034007rD) r0
            java.util.Map r1 = r0.LIZ()
            int r0 = r6.getMsgType()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r2 = r1.get(r0)
            java.util.List r2 = (java.util.List) r2
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L66
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L63
            java.lang.Object r1 = r6.getContentObj()
            if (r1 != 0) goto L4c
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r6, r3)
        L4c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 != 0) goto L51
            r1 = r4
        L51:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r1
            if (r1 == 0) goto L64
            int r0 = r1.getType()
        L59:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L66
        L63:
            return r5
        L64:
            r0 = 0
            goto L59
        L66:
            int r0 = r6.getMsgType()
            if (r0 != r3) goto L9a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMAICanShowNoticeSetting.LIZIZ
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r6.getContentObj()
            if (r1 != 0) goto L82
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r6, r3)
        L82:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 != 0) goto L87
            r1 = r4
        L87:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r1
            if (r1 == 0) goto L93
            int r0 = r1.getType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L93:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r2, r4)
            if (r0 != 0) goto L9a
            return r5
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C396010FXw.LIZ(com.bytedance.im.core.model.Message):boolean");
    }
}
