package X;

/* renamed from: X.18JQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JQ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C18JX LIZ(android.content.ContentResolver r11) {
        /*
            android.net.Uri r7 = android.provider.CalendarContract.Calendars.CONTENT_URI
            java.lang.String r0 = "CONTENT_URI"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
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
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r6, r7, r8, r9, r10, r11)
            r5 = 0
            if (r6 == 0) goto L4c
            com.bytedance.ies.xbridge.calendar.bridge.reducer.CalendarUpdateReducer$getCalendars$1$1 r0 = new com.bytedance.ies.xbridge.calendar.bridge.reducer.CalendarUpdateReducer$getCalendars$1$1     // Catch: java.lang.Throwable -> L32
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L32
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequence(r0)     // Catch: java.lang.Throwable -> L32
            java.util.List r4 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Throwable -> L32
            goto L47
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.xb.cal.br.reducer.cal13"
            java.lang.String r2 = "gcal9"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
            r5 = r4
            goto L43
        L42:
            r0 = move-exception
        L43:
            kotlin.io.CloseableKt.closeFinally(r6, r5)
            throw r0
        L47:
            kotlin.io.CloseableKt.closeFinally(r6, r5)
            if (r4 != 0) goto L50
        L4c:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L50:
            java.util.Iterator r3 = r4.iterator()
        L54:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb2
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.18JX r0 = (X.C18JX) r0
            java.lang.String[] r1 = X.C21306818Jr.LIZ
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L54
        L6b:
            X.18JX r2 = (X.C18JX) r2
            if (r2 != 0) goto L98
            java.util.Iterator r6 = r4.iterator()
        L73:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r4 = r6.next()
            r3 = r4
            X.18JX r3 = (X.C18JX) r3
            java.lang.String r2 = r3.LIZLLL
            java.lang.String r0 = "com.smartisan.localcalendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L99
            java.lang.String r1 = r3.LJI
            java.lang.String r0 = "Local"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L73
        L94:
            r5 = r4
        L95:
            r2 = r5
            X.18JX r2 = (X.C18JX) r2
        L98:
            return r2
        L99:
            java.lang.String r1 = "My calendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L73
            java.lang.String r0 = r3.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L73
            java.lang.String r0 = r3.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L73
            goto L94
        Lb2:
            r2 = r5
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18JQ.LIZ(android.content.ContentResolver):X.18JX");
    }
}
