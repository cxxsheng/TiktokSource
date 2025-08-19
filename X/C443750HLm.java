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
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443750HLm {
    public static final String[] LIZLLL = {"message_id", "arrive_time", "client_intelligence_expire_time", "sender", "handle_by_sdk", "has_been_shown", "push_body"};
    public static C443750HLm LJ;
    public SQLiteDatabase LIZ;
    public final C440900HAn LIZIZ;
    public final Context LIZJ;

    public final void LIZ() {
        try {
            SQLiteDatabase sQLiteDatabase = this.LIZ;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "close db and  unlock file");
                this.LIZ.close();
                this.LIZ = null;
                C443620HKz.LIZ("push_message_db.lock").LIZLLL();
                C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "success close db and unlock file");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "closeDB", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("MultiProcessPushMessageDatabaseHelper", "error when close db: " + th);
        }
    }

    public final SQLiteDatabase LJFF() {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "lock file for open db");
                    C443620HKz.LIZ("push_message_db.lock").LIZIZ(this.LIZJ);
                    try {
                        this.LIZ = getWritableDatabase();
                        C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "success lock file and open db");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "openDb", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJFF("MultiProcessPushMessageDatabaseHelper", "error when open db", th);
                    }
                }
            }
        }
        return this.LIZ;
    }

    public final synchronized List<C443810HLs> LIZJ() {
        C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[getAllMessageNotShown]");
        if (!C0HZB.LIZIZ().LIZ()) {
            C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[getAllMessageNotShown] do nothing because allowCacheMessageToDb is false");
            return new ArrayList();
        }
        SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
        if (sQLiteDatabaseLJFF != null) {
            try {
                if (sQLiteDatabaseLJFF.isOpen()) {
                    ArrayList arrayList = new ArrayList();
                    Cursor cursorQuery = null;
                    try {
                        cursorQuery = sQLiteDatabaseLJFF.query("message", LIZLLL, "has_been_shown = 0", null, null, null, "arrive_time ASC", null);
                        while (cursorQuery.moveToNext()) {
                            C443810HLs c443810HLs = new C443810HLs(cursorQuery);
                            if (c443810HLs.LJJ() != null) {
                                arrayList.add(c443810HLs);
                            }
                        }
                    } finally {
                        try {
                            LJI(cursorQuery);
                            C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[getAllMessageNotShown] finish query,dbPushBodyArrayList size is " + arrayList.size());
                            return arrayList;
                        } catch (Throwable th) {
                        }
                    }
                    LJI(cursorQuery);
                    C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[getAllMessageNotShown] finish query,dbPushBodyArrayList size is " + arrayList.size());
                    return arrayList;
                }
            } finally {
                LIZ();
                C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[getAllMessageNotShown] finish query,close db");
            }
        }
        C0HZA.LJIIIZ("MultiProcessPushMessageDatabaseHelper", "[addMessageToDb] db not establish and open");
        return new ArrayList();
    }

    public static C443750HLm LIZLLL(Context context) {
        if (LJ == null) {
            synchronized (C443750HLm.class) {
                if (LJ == null) {
                    LJ = new C443750HLm(context.getApplicationContext());
                }
            }
        }
        return LJ;
    }

    public static void LJI(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0HAn] */
    public C443750HLm(final Context context) {
        try {
            this.LIZJ = context;
            this.LIZIZ = new SQLiteOpenHelper(context) { // from class: X.0HAn
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                    try {
                        sQLiteDatabase.execSQL("CREATE TABLE message ( message_id BIGINT PRIMARY KEY, arrive_time BIGINT, client_intelligence_expire_time BIGINT, sender INT,handle_by_sdk INT,has_been_shown INT,push_body TEXT )");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper$OpenHelper", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJ("MultiProcessPushMessageDatabaseHelper", "create db exception " + th);
                    }
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when init DatabaseHelper:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LIZLLL(StringBuilderCache.release(sb));
            C441590HDe.LIZ(th, "error when init com.bytedance.push.helper.MultiProcessPushMessageDatabaseHelper.MultiProcessPushMessageDatabaseHelper");
        }
    }

    public final synchronized boolean LIZIZ(long j) {
        boolean z = false;
        if (!C0HZB.LIZIZ().LIZ()) {
            C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[curMessageHasExists] do nothing because allowCacheMessageToDb is false");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[curMessageHasExists] messageId is ");
        sb.append(j);
        C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", StringBuilderCache.release(sb));
        SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
        C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[curMessageHasExists] success open db");
        if (sQLiteDatabaseLJFF != null) {
            try {
                if (sQLiteDatabaseLJFF.isOpen()) {
                    Cursor cursorQuery = null;
                    try {
                        cursorQuery = sQLiteDatabaseLJFF.query("message", LIZLLL, "message_id = ?", new String[]{String.valueOf(j)}, null, null, null, null);
                        if (cursorQuery.getCount() >= 1) {
                            z = true;
                        }
                    } finally {
                        try {
                            return z;
                        } finally {
                        }
                    }
                    return z;
                }
            } finally {
                C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[curMessageHasExists] finish query, close db");
                LIZ();
            }
        }
        C0HZA.LJIIIZ("MultiProcessPushMessageDatabaseHelper", "db not establish and open");
        return false;
    }

    public final synchronized long LJ(long j) {
        String str;
        if (!C0HZB.LIZIZ().LIZ()) {
            C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[markMessageAsShown] do nothing because allowCacheMessageToDb is false");
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[markMessageAsShown] messageId is ");
        sb.append(j);
        C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", StringBuilderCache.release(sb));
        SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
        if (sQLiteDatabaseLJFF != null) {
            try {
                if (sQLiteDatabaseLJFF.isOpen()) {
                    new ContentValues().put("has_been_shown", (Integer) 1);
                    String[] strArr = {String.valueOf(j)};
                    try {
                        return sQLiteDatabaseLJFF.update("message", r6, "message_id = ?", strArr);
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "markMessageAsShown", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        SQLiteDatabase sQLiteDatabaseLJFF2 = LJFF();
                        if (sQLiteDatabaseLJFF2 != null && sQLiteDatabaseLJFF2.isOpen()) {
                            return sQLiteDatabaseLJFF2.update("message", r6, "message_id = ?", strArr);
                        }
                        LIZ();
                        str = "MultiProcessPushMessageDatabaseHelper";
                        C0HZA.LIZIZ(str, "[markMessageAsShown] finish update,close db");
                        return -1L;
                    }
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.pus.h.MultiProcessPushMessageDatabaseHelper", "markMessageAsShown", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HZA.LJFF("MultiProcessPushMessageDatabaseHelper", "[markMessageAsShown] error to update ", th);
                    LIZ();
                    str = "MultiProcessPushMessageDatabaseHelper";
                    C0HZA.LIZIZ(str, "[markMessageAsShown] finish update,close db");
                    return -1L;
                } finally {
                    LIZ();
                    C0HZA.LIZIZ("MultiProcessPushMessageDatabaseHelper", "[markMessageAsShown] finish update,close db");
                }
            }
        }
        C0HZA.LJIIIZ("MultiProcessPushMessageDatabaseHelper", "db not establish and open");
        return -1L;
    }
}
