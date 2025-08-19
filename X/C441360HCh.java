package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441360HCh {
    public static C441360HCh LIZJ;
    public final SQLiteDatabase LIZ;
    public static final String[] LIZIZ = {"_id", "data_json", "end_time"};
    public static final Object LIZLLL = new Object();

    public final synchronized C441370HCi LIZJ() {
        Cursor cursorQuery;
        try {
            cursorQuery = this.LIZ.query("process_start_info", LIZIZ, null, null, null, null, "_id DESC", ProfileManager.VERSION);
            try {
                if (cursorQuery.moveToNext()) {
                    C441370HCi c441370HCi = new C441370HCi();
                    c441370HCi.LIZ = cursorQuery.getLong(0);
                    c441370HCi.LIZIZ = cursorQuery.getString(1);
                    c441370HCi.LIZJ = cursorQuery.getLong(2);
                    return c441370HCi;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.db.MonitorLiveDBHelperDBHelper", "getLastProcessStartDbInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                } finally {
                    LJ(cursorQuery);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        return null;
    }

    public static C441360HCh LIZIZ(Context context) {
        synchronized (LIZLLL) {
            if (LIZJ == null) {
                LIZJ = new C441360HCh(context);
            }
        }
        return LIZJ;
    }

    public static void LJ(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ali19.mon.db.MonitorLiveDBHelperDBHelper", "safeCloseCursor", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public C441360HCh(final Context context) {
        try {
            this.LIZ = new SQLiteOpenHelper(context) { // from class: X.0HAm
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                    try {
                        sQLiteDatabase.execSQL("CREATE TABLE process_start_info ( _id INTEGER PRIMARY KEY AUTOINCREMENT, data_json TEXT, end_time INTEGER )");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.ali19.mon.db.MonitorLiveDBHelperDBHelper$OpenHelper", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJ("MonitorLiveDBHelper", "create db exception " + th);
                    }
                }
            }.getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.db.MonitorLiveDBHelperDBHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("MonitorLiveDBHelper", "error when init com.bytedance.alliance.helper.DatabaseHelper.DatabaseHelper ", th);
            C441590HDe.LIZ(th, "error when init com.bytedance.alliance.helper.DatabaseHelper.DatabaseHelper");
        }
    }

    public final synchronized void LIZ(long j) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.LIZ.delete("process_start_info", "_id = ?", new String[]{String.valueOf(j)});
        } else {
            C0HZA.LIZIZ("MonitorLiveDBHelper", "db not establish and open");
        }
    }

    public final synchronized void LIZLLL(C441370HCi c441370HCi) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert = ");
            sb.append(c441370HCi);
            C0HZA.LIZIZ("MonitorLiveDBHelper", StringBuilderCache.release(sb));
            ContentValues contentValues = new ContentValues();
            contentValues.put("data_json", c441370HCi.LIZIZ);
            contentValues.put("end_time", Long.valueOf(c441370HCi.LIZJ));
            this.LIZ.insert("process_start_info", null, contentValues);
            return;
        }
        C0HZA.LIZIZ("MonitorLiveDBHelper", "db not establish and open");
    }

    public final synchronized boolean LJFF(C441370HCi c441370HCi) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        boolean z = false;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (C0HZA.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateProcessStartDbInfo processStartDbInfo = ");
                    sb.append(c441370HCi);
                    C0HZA.LIZIZ("MonitorLiveDBHelper", StringBuilderCache.release(sb));
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("data_json", c441370HCi.LIZIZ);
                contentValues.put("end_time", Long.valueOf(c441370HCi.LIZJ));
                if (this.LIZ.update("process_start_info", contentValues, "_id = ?", new String[]{String.valueOf(c441370HCi.LIZ)}) > 0) {
                    z = true;
                }
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ali19.mon.db.MonitorLiveDBHelperDBHelper", "updateProcessStartDbInfo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        C0HZA.LIZIZ("MonitorLiveDBHelper", "db not establish and open");
        return false;
    }
}
