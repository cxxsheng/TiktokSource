package X;

/* renamed from: X.18KC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KC {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C567430M7e LIZ(android.content.ContentResolver r11) throws java.lang.Throwable {
        /*
            android.net.Uri r7 = android.provider.CalendarContract.Calendars.CONTENT_URI
            java.lang.String r0 = "CalendarContract.Calendars.CONTENT_URI"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
            java.lang.String r0 = "_id"
            java.lang.String r1 = "name"
            java.lang.String r2 = "calendar_displayName"
            java.lang.String r3 = "account_name"
            java.lang.String r4 = "account_type"
            java.lang.String r5 = "visible"
            java.lang.String r6 = "ownerAccount"
            java.lang.String[] r8 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            r9 = 0
            r6 = r11
            r10 = r9
            r11 = r9
            android.database.Cursor r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r6, r7, r8, r9, r10, r11)
            r5 = 0
            if (r7 == 0) goto L4c
            com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.reducer.CalendarCreateReducer$getCalendars$1$1 r0 = new com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.reducer.CalendarCreateReducer$getCalendars$1$1     // Catch: java.lang.Throwable -> L37
            r0.<init>(r7, r5)     // Catch: java.lang.Throwable -> L37
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequence(r0)     // Catch: java.lang.Throwable -> L37
            java.util.List r6 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Throwable -> L37
            kotlin.io.CloseableKt.closeFinally(r7, r5)
            if (r6 == 0) goto L4c
            goto L50
        L37:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.lu.con.js.xb.cal.reducer.cal4"
            java.lang.String r2 = "gcal9"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L47
            throw r4     // Catch: java.lang.Throwable -> L44
        L44:
            r0 = move-exception
            r5 = r4
            goto L48
        L47:
            r0 = move-exception
        L48:
            kotlin.io.CloseableKt.closeFinally(r7, r5)
            throw r0
        L4c:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L50:
            java.util.Iterator r4 = r6.iterator()
        L54:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.0M7e r2 = (X.C567430M7e) r2
            java.lang.String[] r1 = X.C18KB.LIZ
            java.lang.String r0 = r2.LIZLLL
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 != 0) goto L7c
            java.lang.String r2 = r2.LIZLLL
            X.18Lh r1 = X.C818880Vxb.LIZ
            java.lang.String r0 = "CalendarReminderManager.getInstance()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r0 = r1.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L54
        L7c:
            X.0M7e r3 = (X.C567430M7e) r3
            if (r3 != 0) goto La9
            java.util.Iterator r6 = r6.iterator()
        L84:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r4 = r6.next()
            r3 = r4
            X.0M7e r3 = (X.C567430M7e) r3
            java.lang.String r2 = r3.LIZLLL
            java.lang.String r0 = "com.smartisan.localcalendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Laa
            java.lang.String r1 = r3.LJI
            java.lang.String r0 = "Local"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L84
        La5:
            r5 = r4
        La6:
            r3 = r5
            X.0M7e r3 = (X.C567430M7e) r3
        La9:
            return r3
        Laa:
            java.lang.String r1 = "My calendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L84
            java.lang.String r0 = r3.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L84
            java.lang.String r0 = r3.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L84
            goto La5
        Lc3:
            r3 = r5
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18KC.LIZ(android.content.ContentResolver):X.0M7e");
    }
}
