package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* renamed from: X.0H5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439650H5s {
    public static final String[] LIZIZ = {"_id", "event", "params"};
    public static final Object LIZJ = new Object();
    public static C439650H5s LIZLLL;
    public final SQLiteDatabase LIZ;

    public static C439650H5s LIZIZ(Context context) {
        if (LIZLLL == null) {
            synchronized (LIZJ) {
                if (LIZLLL == null) {
                    LIZLLL = new C439650H5s(context.getApplicationContext());
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZLLL(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.all.h.DatabaseHelper", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C439650H5s(final Context context) {
        try {
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(context);
            final String strRelease = "sm_event.db";
            if (!TextUtils.isEmpty(strLJIIIIZZ) && strLJIIIIZZ.contains(Constants.COLON_SEPARATOR)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJIIIIZZ.substring(strLJIIIIZZ.indexOf(Constants.COLON_SEPARATOR) + 1));
                sb.append("_");
                sb.append("sm_event.db");
                strRelease = StringBuilderCache.release(sb);
            }
            this.LIZ = new SQLiteOpenHelper(context, strRelease) { // from class: X.0H5t
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                    try {
                        sQLiteDatabase.execSQL("CREATE TABLE event ( _id INTEGER PRIMARY KEY AUTOINCREMENT, event TEXT, params TEXT )");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.h.DatabaseHelper$OpenHelper", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }.getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.h.DatabaseHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C441590HDe.LIZ(th, "error when init com.bytedance.alliance.helper.DatabaseHelper.DatabaseHelper");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized org.json.JSONArray LIZ(int r19) {
        /*
            r18 = this;
            r5 = r18
            monitor-enter(r5)
            java.lang.String r16 = "_id ASC"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = ""
            r1.append(r0)     // Catch: java.lang.Throwable -> Laa
            r0 = r19
            r1.append(r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r17 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Laa
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Laa
            r7.<init>()     // Catch: java.lang.Throwable -> Laa
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Laa
            r2.<init>()     // Catch: java.lang.Throwable -> Laa
            r12 = 0
            r6 = 0
            android.database.sqlite.SQLiteDatabase r9 = r5.LIZ     // Catch: java.lang.Throwable -> L8b
            java.lang.String r10 = "event"
            java.lang.String[] r11 = X.C439650H5s.LIZIZ     // Catch: java.lang.Throwable -> L8b
            r13 = r12
            r14 = r12
            r15 = r12
            android.database.Cursor r8 = r9.query(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L8b
            r11 = 0
        L31:
            boolean r0 = r8.moveToNext()     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L84
            long r0 = r8.getLong(r6)     // Catch: java.lang.Throwable -> L88
            r3 = 1
            java.lang.String r10 = r8.getString(r3)     // Catch: java.lang.Throwable -> L88
            r3 = 2
            java.lang.String r9 = r8.getString(r3)     // Catch: java.lang.Throwable -> L88
            boolean r3 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L88
            if (r3 != 0) goto L31
            boolean r3 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> L88
            if (r3 != 0) goto L31
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = ""
            r4.append(r3)     // Catch: java.lang.Throwable -> L88
            r4.append(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r4)     // Catch: java.lang.Throwable -> L88
            r2.add(r3)     // Catch: java.lang.Throwable -> L88
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L88
            r4.<init>()     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = "_id"
            r4.put(r3, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = "event"
            r4.put(r0, r10)     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "params"
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L88
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L88
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> L88
            r7.put(r4)     // Catch: java.lang.Throwable -> L88
            int r11 = r11 + 1
            goto L31
        L84:
            LIZLLL(r8)     // Catch: java.lang.Throwable -> Laa
            goto L9f
        L88:
            r4 = move-exception
            r6 = r11
            goto L8d
        L8b:
            r4 = move-exception
            r8 = r12
        L8d:
            java.lang.String r3 = "c.b.all.h.DatabaseHelper"
            java.lang.String r2 = "getEventsWithId"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> La5
            LIZLLL(r8)     // Catch: java.lang.Throwable -> Laa
            r11 = r6
        L9f:
            if (r11 <= 0) goto La3
            monitor-exit(r5)
            return r7
        La3:
            monitor-exit(r5)
            return r12
        La5:
            r0 = move-exception
            LIZLLL(r8)     // Catch: java.lang.Throwable -> Laa
            throw r0     // Catch: java.lang.Throwable -> Laa
        Laa:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C439650H5s.LIZ(int):org.json.JSONArray");
    }

    public final synchronized void LIZJ(String str, JSONObject jSONObject) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !TextUtils.isEmpty(str)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("event", str);
            contentValues.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            this.LIZ.insert("event", null, contentValues);
        }
    }
}
