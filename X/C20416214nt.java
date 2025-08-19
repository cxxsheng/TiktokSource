package X;

/* renamed from: X.14nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20416214nt {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.im.core.mi.IMSdkContext r8, java.lang.Throwable r9) {
        /*
            java.lang.String r0 = "imSdkContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = com.bytedance.im.core.exp.ImSdkDbUpgradeOptSettings.LIZ(r8)
            if (r0 == 0) goto L90
            boolean r0 = r9 instanceof com.tencent.wcdb.base.WCDBException
            if (r0 == 0) goto L79
            r0 = r9
            com.tencent.wcdb.base.WCDBException r0 = (com.tencent.wcdb.base.WCDBException) r0
            java.lang.String r4 = r0.message()
            if (r4 != 0) goto L1a
        L18:
            java.lang.String r4 = ""
        L1a:
            java.lang.String r0 = "duplicate column name"
            r5 = 0
            r3 = 2
            r1 = 0
            boolean r7 = kotlin.text.StringsKt.startsWith$default(r4, r0, r5, r3, r1)
            java.lang.String r0 = "already exists (code 1, errno 0)"
            boolean r6 = kotlin.text.StringsKt.contains$default(r4, r0, r5, r3, r1)
            java.lang.String r0 = "no such table:"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r5, r3, r1)
            r2 = 1
            if (r0 != 0) goto L3a
            java.lang.String r0 = "no such column:"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r5, r3, r1)
            if (r0 == 0) goto L72
        L3a:
            r5 = 1
            java.lang.Class<com.bytedance.im.core.internal.db.schema.DbSchemaChecker> r0 = com.bytedance.im.core.internal.db.schema.DbSchemaChecker.class
            java.lang.Object r4 = r8.LJIILJJIL(r0)
            com.bytedance.im.core.internal.db.schema.DbSchemaChecker r4 = (com.bytedance.im.core.internal.db.schema.DbSchemaChecker) r4
            java.lang.String r1 = "DbSchemaChecker"
            java.lang.String r0 = "triggerCheck on db repair end"
            r4.logi(r1, r0)
            boolean r0 = r4.l3()
            if (r0 != 0) goto L72
            com.bytedance.im.core.utils.IImHandler r0 = r4.k3()
            r0.removeMessages(r2)
            android.os.Message r3 = android.os.Message.obtain()
            r3.what = r2
            java.lang.String r0 = "onDbRepaired"
            r3.obj = r0
            r4.b = r2
            com.bytedance.im.core.abtest.DbSchemaCheckAndFixConfig r0 = r4.i3()
            long r1 = r0.LIZ()
            com.bytedance.im.core.utils.IImHandler r0 = r4.k3()
            r0.sendMessageDelayed(r3, r1)
        L72:
            if (r7 != 0) goto L90
            if (r6 != 0) goto L90
            if (r5 != 0) goto L90
            throw r9
        L79:
            java.lang.String r2 = r9.getMessage()
            if (r2 == 0) goto L18
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r4 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L1a
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20416214nt.LIZ(com.bytedance.im.core.mi.IMSdkContext, java.lang.Throwable):void");
    }
}
