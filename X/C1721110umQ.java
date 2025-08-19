package X;

/* renamed from: X.0umQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721110umQ {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1721120umR LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6) {
        /*
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L1b
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r1 = r0.LIZJ()
            java.lang.String r0 = r6.getConversationId()
            boolean r0 = r1.LJIIL(r0)
            if (r0 != 0) goto Le0
        L1b:
            boolean r0 = r6.getNeedShowAdReportBtn()
            if (r0 != 0) goto Le0
            boolean r0 = r6.isThreadChat()
            if (r0 != 0) goto Le0
            r5 = 0
        L28:
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.getConversationId()
            com.bytedance.im.core.model.Conversation r3 = r1.LJII(r0)
            if (r5 != 0) goto L62
            if (r3 == 0) goto L62
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLIIIIL(r3)
            if (r0 != 0) goto L62
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r3.getCoreInfo()
            if (r0 == 0) goto L78
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJJJJIL(r3)
            if (r0 != 0) goto L78
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r3)
            java.lang.String r0 = "fans"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L62
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r3)
            java.lang.String r0 = "creator_fans"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
        L62:
            r3 = 0
        L63:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp.LIZ()
            if (r0 == 0) goto L70
            boolean r0 = com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager.LIZIZ()
            if (r0 == 0) goto L70
            r2 = 1
        L70:
            r1 = r5 ^ 1
            X.0umR r0 = new X.0umR
            r0.<init>(r3, r1, r2)
            return r0
        L78:
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJIILL(r3)
            if (r0 == 0) goto L62
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r0 = r0.LIZJ()
            boolean r0 = r0.LJII(r3)
            if (r0 != 0) goto L62
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "fans_group_silent_setting"
            int r0 = r1.getIntValue(r0, r4)
            if (r0 != r4) goto Lcd
            com.bytedance.im.core.model.Member r0 = r3.getMember()
            if (r0 == 0) goto Lba
            int r1 = r0.getRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r0 = r0.getValue()
            if (r1 != r0) goto Lba
        Laa:
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_group_silent_yellow_dot_showed"
            boolean r0 = r1.getBoolean(r0, r2)
            if (r0 != 0) goto L62
            r3 = 1
            goto L63
        Lba:
            com.bytedance.im.core.model.Member r0 = r3.getMember()
            if (r0 == 0) goto L62
            int r1 = r0.getRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.MANAGER
            int r0 = r0.getValue()
            if (r1 != r0) goto L62
            goto Laa
        Lcd:
            com.bytedance.im.core.model.Member r0 = r3.getMember()
            if (r0 == 0) goto L62
            int r1 = r0.getRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r0 = r0.getValue()
            if (r1 != r0) goto L62
            goto Laa
        Le0:
            r5 = 1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721110umQ.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):X.0umR");
    }
}
