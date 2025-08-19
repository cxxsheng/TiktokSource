package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443740HLl {
    public static final String[] LIZLLL = {"_id", "service_name", "category", "metric", MiPushMessage.KEY_EXTRA};
    public static final Object LJ = new Object();
    public static volatile C443740HLl LJFF;
    public SQLiteDatabase LIZ;
    public final Context LIZIZ;
    public final C0HAU LIZJ;

    public final synchronized void LIZ() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabase = this.LIZ;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    C0HZA.LIZIZ("MultiProcessMonitorDBHelper", "close db and  unlock file");
                    this.LIZ.close();
                    this.LIZ = null;
                    C443620HKz.LIZ("push_monitor_db.lock").LIZLLL();
                    C0HZA.LIZIZ("MultiProcessMonitorDBHelper", "success close db and unlock file");
                }
            } finally {
            }
        }
    }

    public final synchronized SQLiteDatabase LJ() {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    C0HZA.LIZIZ("MultiProcessMonitorDBHelper", "lock file for open db");
                    C443620HKz.LIZ("push_monitor_db.lock").LIZIZ(this.LIZIZ);
                    try {
                        this.LIZ = getWritableDatabase();
                        C0HZA.LIZIZ("MultiProcessMonitorDBHelper", "success lock file and open db");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.mon.multiprocess.MultiProcessMonitorDBHelper", "openDb", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJFF("MultiProcessMonitorDBHelper", "error when open db", th);
                    }
                }
            }
        }
        return this.LIZ;
    }

    public final synchronized List LIZIZ() {
        SQLiteDatabase sQLiteDatabaseLJ;
        ArrayList arrayList = new ArrayList();
        try {
            sQLiteDatabaseLJ = LJ();
        } finally {
            try {
            } finally {
            }
        }
        if (sQLiteDatabaseLJ != null && sQLiteDatabaseLJ.isOpen()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(10);
            Cursor cursorQuery = null;
            try {
                cursorQuery = sQLiteDatabaseLJ.query("event", LIZLLL, null, null, null, null, "_id ASC", StringBuilderCache.release(sb));
                while (cursorQuery.moveToNext()) {
                    arrayList.add(new C443790HLq(cursorQuery));
                }
            } finally {
                try {
                    LJFF(cursorQuery);
                } catch (Throwable th) {
                }
            }
            LJFF(cursorQuery);
            return arrayList;
        }
        C0HZA.LJIIIZ("MultiProcessMonitorDBHelper", "[deleteEvent] db not establish and open");
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HAU] */
    public C443740HLl(final Context context) {
        this.LIZIZ = context;
        this.LIZJ = new SQLiteOpenHelper(context) { // from class: X.0HAU
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                try {
                    sQLiteDatabase.execSQL("CREATE TABLE event ( _id INTEGER PRIMARY KEY AUTOINCREMENT, service_name VARCHAR, category VARCHAR, metric VARCHAR, extra VARCHAR )");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.mon.multiprocess.MultiProcessMonitorDBHelper$OpenHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    C0HZA.LJ("MultiProcessMonitorDBHelper", "create db exception " + e);
                }
            }
        };
    }

    public static C443740HLl LIZJ(Context context) {
        if (LJFF == null) {
            synchronized (LJ) {
                if (LJFF == null) {
                    LJFF = new C443740HLl(context.getApplicationContext());
                }
            }
        }
        return LJFF;
    }

    public static void LJFF(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.mon.multiprocess.MultiProcessMonitorDBHelper", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final synchronized long LIZLLL(C443790HLq c443790HLq) {
        try {
            SQLiteDatabase sQLiteDatabaseLJ = LJ();
            if (sQLiteDatabaseLJ != null && sQLiteDatabaseLJ.isOpen()) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("service_name", c443790HLq.b);
                contentValues.put("category", c443790HLq.c);
                contentValues.put("metric", c443790HLq.d);
                contentValues.put(MiPushMessage.KEY_EXTRA, c443790HLq.e);
                return sQLiteDatabaseLJ.insert("event", null, contentValues);
            }
            C0HZA.LJIIIZ("MultiProcessMonitorDBHelper", "[insertEvent] db not establish and open");
            return -1L;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.pus.mon.multiprocess.MultiProcessMonitorDBHelper", "insertEvent", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("MultiProcessMonitorDBHelper", "[insertEvent] error when insert monitor event to db ", th);
                return -1L;
            } finally {
                LIZ();
            }
        }
    }
}
