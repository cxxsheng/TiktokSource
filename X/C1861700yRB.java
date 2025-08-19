package X;

/* renamed from: X.0yRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861700yRB {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(java.util.List r13, kotlin.jvm.functions.Function1 r14, kotlin.jvm.functions.Function2 r15, kotlin.jvm.functions.Function1 r16, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi r17) {
        /*
            java.lang.String r0 = "conversations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "acceptBlock"
            r6 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "updateBlock"
            r5 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "deleteBlock"
            r4 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "listLogicApi"
            r3 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r11 = r13.iterator()
        L28:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Ldb
            java.lang.Object r1 = r11.next()
            com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel r1 = (com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel) r1
            java.lang.Object r0 = r6.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L28
            java.lang.String r13 = r1.getConversationId()
            if (r13 == 0) goto L28
            java.lang.Integer r0 = r1.getCardType()
            r14 = 0
            if (r0 == 0) goto Lce
            int r0 = r0.intValue()
            if (r0 == 0) goto Lce
            java.lang.String r0 = r1.getUid()
            if (r0 == 0) goto Lc8
            int r0 = r0.length()
            if (r0 <= 0) goto Lc8
            java.lang.String r0 = r1.getConversationId()
            if (r0 == 0) goto Lc2
            int r0 = r0.length()
            if (r0 <= 0) goto Lc2
            java.lang.Long r0 = r1.getTimestamp()
            r9 = 0
            if (r0 == 0) goto Ld4
            long r7 = r0.longValue()
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 <= 0) goto Ld4
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract r7 = new com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract
            r7.<init>(r1, r3)
            r2.put(r13, r7)
        L83:
            boolean r0 = com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt.LJI
            if (r0 != 0) goto L8c
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            return r0
        L8c:
            if (r7 == 0) goto Lb8
            com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel r0 = r7.h
            java.lang.Boolean r8 = r0.isDelete()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 != 0) goto Lb8
            com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter r12 = com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter.a
            java.lang.Long r0 = r1.getUnreadCnt()
            if (r0 == 0) goto La9
            long r0 = r0.longValue()
            int r14 = (int) r0
        La9:
            int r0 = r7.b
            r15 = 0
            r17 = 0
            r16 = r0
            r12.LJIIIZ(r13, r14, r15, r16, r17)
            r5.invoke(r13, r7)
            goto L28
        Lb8:
            com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter r0 = com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter.a
            r0.LIZLLL(r13)
            r4.invoke(r13)
            goto L28
        Lc2:
            java.lang.String r0 = "error conversationId"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            goto Ld9
        Lc8:
            java.lang.String r0 = "error uid"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            goto Ld9
        Lce:
            java.lang.String r0 = "error cardType"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            goto Ld9
        Ld4:
            java.lang.String r0 = "error timestamp"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        Ld9:
            r7 = 0
            goto L83
        Ldb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1861700yRB.LIZ(java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi):java.util.Map");
    }
}
