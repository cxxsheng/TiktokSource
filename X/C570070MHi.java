package X;

import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;

/* renamed from: X.0MHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570070MHi extends AbstractC570130MHo {
    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.CHECK_CONVERSATION;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    @Override // X.AbstractC570130MHo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0MHC r11, final java.lang.Object r12) {
        /*
            r10 = this;
            java.lang.String r0 = "flowContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r11 instanceof X.C0MHB
            r5 = 0
            if (r0 == 0) goto La2
            X.0MHB r11 = (X.C0MHB) r11
        Lc:
            boolean r0 = r12 instanceof java.lang.String
            if (r0 == 0) goto L9f
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
        L13:
            if (r11 == 0) goto L9c
            java.lang.String r0 = r11.LJ
            if (r0 == 0) goto L85
            java.lang.String r8 = r11.LJ
        L1b:
            if (r11 == 0) goto L7c
            java.lang.String r0 = r11.LJ
            if (r0 == 0) goto L6a
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r8)
        L29:
            if (r0 != 0) goto Lc7
            r3 = 0
            if (r8 == 0) goto La5
            java.lang.String r1 = ":"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.contains$default(r8, r1, r3, r0, r5)
            r0 = 1
            if (r1 != r0) goto La5
            long r0 = X.C1754620veT.LJ(r8)
            java.lang.String r4 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHOOT_TOGETHER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "single chat, conversationId = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", selectUid = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r5)
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0MHl r0 = new X.0MHl
            r0.<init>()
            r1.LIZJ(r4, r0)
            return
        L6a:
            if (r11 == 0) goto L7c
            java.util.HashMap<java.lang.String, X.0MHe> r0 = r11.LJIIIZ
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r0.get(r2)
            X.0MHe r0 = (X.C570030MHe) r0
            if (r0 == 0) goto L7c
            com.bytedance.im.core.model.Conversation r0 = r0.LIZLLL
            if (r0 != 0) goto Lc7
        L7c:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r8)
            goto L29
        L85:
            if (r11 == 0) goto L9c
            java.util.HashMap<java.lang.String, X.0MHe> r0 = r11.LJIIIZ
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r0.get(r2)
            X.0MHe r0 = (X.C570030MHe) r0
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r0.LIZ
            if (r0 == 0) goto L9c
            java.lang.String r8 = X.C1841960xvL.LIZIZ(r0)
            goto L1b
        L9c:
            r8 = r5
            goto L1b
        L9f:
            r2 = r5
            goto L13
        La2:
            r11 = r5
            goto Lc
        La5:
            X.14qf r3 = X.C1723450uqC.LIZ()
            if (r8 == 0) goto Lc4
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r8)
            if (r0 == 0) goto Lc4
            long r5 = r0.longValue()
        Lb5:
            int r4 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            boolean r9 = com.ss.android.ugc.aweme.im.abtest.ImThreadSetting.LIZ()
            X.0MHh r7 = new X.0MHh
            r7.<init>()
            r3.LJIIJ(r4, r5, r7, r8, r9)
            return
        Lc4:
            r5 = 0
            goto Lb5
        Lc7:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHOOT_TOGETHER
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "conversation exist, conversationId = "
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
            X.0MHr r0 = r10.LIZ
            if (r0 == 0) goto Le1
            r0.LIZ(r10, r12)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C570070MHi.LIZIZ(X.0MHC, java.lang.Object):void");
    }
}
