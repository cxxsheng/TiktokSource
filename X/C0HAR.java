package X;

import O.O;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HAR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAR {
    public static final String[] LIZIZ = {"_id", "category", "tag", "label", "value", "ext_value", "ext_json"};
    public static final Object LIZJ = new Object();
    public static C0HAR LIZLLL;
    public final SQLiteDatabase LIZ;

    public static C0HAR LIZJ(Context context) {
        synchronized (LIZJ) {
            if (LIZLLL == null) {
                LIZLLL = new C0HAR(context.getApplicationContext());
            }
        }
        return LIZLLL;
    }

    public static void LJ(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.log.dbh", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C0HAR(final Context context) {
        try {
            this.LIZ = new SQLiteOpenHelper(context) { // from class: X.0HAO
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                    try {
                        sQLiteDatabase.execSQL("CREATE TABLE event ( _id INTEGER PRIMARY KEY AUTOINCREMENT, category VARCHAR, tag VARCHAR, label VARCHAR, value INTEGER, ext_value INTEGER, ext_json TEXT )");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.mes.log.DBHelper$OpenHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
                        C0HZA.LJ("PushLog", "create db exception " + e);
                    }
                }
            }.getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.dbh", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LIZLLL(O.C("error when init DatabaseHelper:", th.getLocalizedMessage()));
            C441590HDe.LIZ(th, "error when init com.ss.android.message.log.DBHelper.DBHelper");
        }
    }

    public final synchronized void LIZ(long j) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.LIZ.delete("event", "_id = ?", new String[]{String.valueOf(j)});
        } else {
            C0HZA.LIZIZ("PushLog", "db not establish and open");
        }
    }

    public final synchronized void LIZLLL(C0HAT c0hat) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("category", c0hat.LIZ);
            contentValues.put("tag", c0hat.LIZIZ);
            if (!StringUtils.isEmpty(c0hat.LIZJ)) {
                contentValues.put("label", c0hat.LIZJ);
            }
            contentValues.put("value", Long.valueOf(c0hat.LIZLLL));
            contentValues.put("ext_value", Long.valueOf(c0hat.LJ));
            if (!StringUtils.isEmpty(c0hat.LJFF)) {
                contentValues.put("ext_json", c0hat.LJFF);
            }
            this.LIZ.insert("event", null, contentValues);
            return;
        }
        C0HZA.LIZIZ("PushLog", "db not establish and open");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized org.json.JSONArray LIZIZ(long r19) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HAR.LIZIZ(long):org.json.JSONArray");
    }
}
