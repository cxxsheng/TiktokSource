package X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import com.GlobalProxyLancet;
import java.util.TimeZone;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18JP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JP {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C18JX LIZJ(android.content.ContentResolver r12) {
        /*
            android.net.Uri r8 = android.provider.CalendarContract.Calendars.CONTENT_URI
            java.lang.String r0 = "CONTENT_URI"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.lang.String r0 = "_id"
            java.lang.String r1 = "name"
            java.lang.String r2 = "calendar_displayName"
            java.lang.String r3 = "account_name"
            java.lang.String r4 = "account_type"
            java.lang.String r5 = "visible"
            java.lang.String r6 = "ownerAccount"
            java.lang.String r7 = "calendar_access_level"
            java.lang.String[] r9 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7}
            r10 = 0
            r7 = r12
            r11 = r10
            r12 = r10
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r7, r8, r9, r10, r11, r12)
            r5 = 0
            if (r6 == 0) goto L4e
            com.bytedance.ies.xbridge.calendar.bridge.reducer.CalendarCreateReducer$getCalendars$1$1 r0 = new com.bytedance.ies.xbridge.calendar.bridge.reducer.CalendarCreateReducer$getCalendars$1$1     // Catch: java.lang.Throwable -> L34
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L34
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequence(r0)     // Catch: java.lang.Throwable -> L34
            java.util.List r4 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Throwable -> L34
            goto L49
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.xb.cal.br.reducer.cal4"
            java.lang.String r2 = "gcal9"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L44
            throw r4     // Catch: java.lang.Throwable -> L41
        L41:
            r0 = move-exception
            r5 = r4
            goto L45
        L44:
            r0 = move-exception
        L45:
            kotlin.io.CloseableKt.closeFinally(r6, r5)
            throw r0
        L49:
            kotlin.io.CloseableKt.closeFinally(r6, r5)
            if (r4 != 0) goto L52
        L4e:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L52:
            java.util.Iterator r3 = r4.iterator()
        L56:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.18JX r0 = (X.C18JX) r0
            java.lang.String[] r1 = X.C21306818Jr.LIZ
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L56
        L6d:
            X.18JX r2 = (X.C18JX) r2
            if (r2 != 0) goto L9a
            java.util.Iterator r6 = r4.iterator()
        L75:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r4 = r6.next()
            r3 = r4
            X.18JX r3 = (X.C18JX) r3
            java.lang.String r2 = r3.LIZLLL
            java.lang.String r0 = "com.smartisan.localcalendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L9b
            java.lang.String r1 = r3.LJI
            java.lang.String r0 = "Local"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
        L96:
            r5 = r4
        L97:
            r2 = r5
            X.18JX r2 = (X.C18JX) r2
        L9a:
            return r2
        L9b:
            java.lang.String r1 = "My calendar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L75
            java.lang.String r0 = r3.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L75
            java.lang.String r0 = r3.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L75
            goto L96
        Lb4:
            r2 = r5
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18JP.LIZJ(android.content.ContentResolver):X.18JX");
    }

    public static long LIZ(ContentResolver contentResolver, String str) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "name"}, null, null, null);
        Throwable th = null;
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
            return -1L;
        }
        while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            try {
                if (Intrinsics.areEqual(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1), str)) {
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0);
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return j;
                }
            } finally {
            }
        }
        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
        return -1L;
    }

    public static long LIZIZ(ContentResolver contentResolver, String str) {
        TimeZone timeZone = TimeZone.getDefault();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        contentValues.put("account_name", str);
        contentValues.put("account_type", "LOCAL");
        contentValues.put("calendar_displayName", str);
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_color", (Integer) (-16776961));
        contentValues.put("calendar_access_level", (Integer) 700);
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("calendar_timezone", timeZone.getID());
        contentValues.put("ownerAccount", str);
        contentValues.put("canOrganizerRespond", (Integer) 0);
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", str).appendQueryParameter("account_type", "LOCAL").build(), contentValues);
        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert == null) {
            return -1L;
        }
        return ContentUris.parseId(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
    }
}
