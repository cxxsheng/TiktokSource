package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435750nMA extends SQLiteOpenHelper {
    public final List<C1435800nMF> a;
    public final TransmitHandler b;
    public boolean c;
    public final RunnableC1435740nM9 d;
    public long e;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-698187777);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LIZIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("id");
        }
        Object[] objArr = {"id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-85853033);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LIZJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("id");
        }
        Object[] objArr = {"id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(151314997);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final void LJFF() {
        if (!this.c) {
            this.b.postDelayed(this.d, 2000L);
            this.c = true;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        LJI("", true);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS live_composer_node (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,panel TEXT,effect_id TEXT,resource_id TEXT,path TEXT,update_time INTEGER,use INTEGER,is_high_cost INTEGER)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS live_composer_tag_node(id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,tag TEXT,value REAL,node_id INTEGER)");
        }
        LJI("onCreate", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nM9] */
    public C1435750nMA(Context context, String dbName) {
        super(context, dbName, (SQLiteDatabase.CursorFactory) null, 3);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.a = new ArrayList();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ComposerSQLiteHelperThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "LiveComposerSQLiteHelperB_initHandler");
        this.b = transmitHandler;
        this.d = new Runnable() { // from class: X.0nM9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1435750nMA c1435750nMA = this.a;
                if (((ArrayList) c1435750nMA.a).size() != 0) {
                    List<C1435800nMF> list = CollectionsKt___CollectionsKt.toList(c1435750nMA.a);
                    SQLiteDatabase writableDatabase = c1435750nMA.getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        try {
                            for (C1435800nMF c1435800nMF : list) {
                                switch (c1435800nMF.LIZIZ) {
                                    case 10001:
                                        C1435700nM5 c1435700nM5 = c1435800nMF.LIZ;
                                        Intrinsics.checkNotNull(writableDatabase);
                                        c1435750nMA.LJ(c1435700nM5, writableDatabase);
                                        break;
                                    case BuildConfig.VERSION_CODE /* 10002 */:
                                        C1435700nM5 c1435700nM52 = c1435800nMF.LIZ;
                                        Intrinsics.checkNotNull(writableDatabase);
                                        c1435750nMA.LIZLLL(c1435700nM52, writableDatabase);
                                        break;
                                    case 10003:
                                        C1435700nM5 c1435700nM53 = c1435800nMF.LIZ;
                                        Intrinsics.checkNotNull(writableDatabase);
                                        c1435750nMA.LJIIJ(c1435700nM53, writableDatabase);
                                        break;
                                }
                            }
                            writableDatabase.setTransactionSuccessful();
                        } catch (SQLiteException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com13.liv47", "ass4odeacha", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                            ALogger.e("LiveComposerSQLiteHelper", e);
                        }
                        writableDatabase.endTransaction();
                        writableDatabase.close();
                        ((ArrayList) c1435750nMA.a).clear();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        writableDatabase.close();
                        throw th;
                    }
                }
                c1435750nMA.c = false;
            }
        };
    }

    public final void LJI(String str, boolean z) {
        if (z) {
            this.e = System.currentTimeMillis();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compose sql, duration of ");
        sb.append(str);
        sb.append(": ");
        sb.append(System.currentTimeMillis() - this.e);
        sb.append(", thread: ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(C1435700nM5 c1435700nM5, SQLiteDatabase sQLiteDatabase) {
        int i;
        LJI("", true);
        try {
            Cursor cursorQuery = sQLiteDatabase.query("live_composer_node", new String[]{"id"}, "effect_id = ?", new String[]{c1435700nM5.LIZIZ}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                i = cursorQuery.getInt(LIZIZ(cursorQuery));
            } else {
                i = -1;
            }
            cursorQuery.close();
            sQLiteDatabase.delete("live_composer_node", "effect_id = ?", new String[]{c1435700nM5.LIZIZ});
            if (i != -1) {
                sQLiteDatabase.delete("live_composer_tag_node", "node_id = ?", new String[]{String.valueOf(i)});
            }
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com13.liv47", "delsqlitnod", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            ALogger.e("LiveComposerSQLiteHelper", e);
        }
        LJI("deleteComposerNode", false);
    }

    public final void LJ(C1435700nM5 c1435700nM5, SQLiteDatabase sQLiteDatabase) {
        int i;
        int i2 = 1;
        LJI("", true);
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("panel", c1435700nM5.LIZ);
            contentValues.put("effect_id", c1435700nM5.LIZIZ);
            contentValues.put("resource_id", c1435700nM5.LIZJ);
            contentValues.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1435700nM5.LIZLLL);
            contentValues.put("update_time", Long.valueOf(c1435700nM5.LJI));
            if (c1435700nM5.LJIIIZ) {
                i = 1;
            } else {
                i = 0;
            }
            contentValues.put("use", Integer.valueOf(i));
            if (!c1435700nM5.LJFF) {
                i2 = 0;
            }
            contentValues.put("is_high_cost", Integer.valueOf(i2));
            long jInsert = sQLiteDatabase.insert("live_composer_node", null, contentValues);
            for (C1435850nMK c1435850nMK : c1435700nM5.LJIIIIZZ) {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("tag", c1435850nMK.LIZ);
                contentValues2.put("value", c1435850nMK.LIZIZ);
                contentValues2.put("node_id", Long.valueOf(jInsert));
                sQLiteDatabase.insert("live_composer_tag_node", null, contentValues2);
            }
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com13.liv47", "sasqlitnod", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            ALogger.e("LiveComposerSQLiteHelper", e);
        }
        LJI("saveComposerNode", false);
    }

    public final void LJIIJ(C1435700nM5 c1435700nM5, SQLiteDatabase sQLiteDatabase) {
        int i;
        LJI("", true);
        try {
            Cursor cursorQuery = sQLiteDatabase.query("live_composer_node", new String[]{"id"}, "effect_id = ?", new String[]{c1435700nM5.LIZIZ}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                i = cursorQuery.getInt(LIZJ(cursorQuery));
            } else {
                i = -1;
            }
            cursorQuery.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("update_time", Long.valueOf(c1435700nM5.LJI));
            sQLiteDatabase.update("live_composer_node", contentValues, "effect_id = ?", new String[]{c1435700nM5.LIZIZ});
            if (i != -1) {
                Iterator it = new ArrayList(c1435700nM5.LJIIIIZZ).iterator();
                while (it.hasNext()) {
                    C1435850nMK c1435850nMK = (C1435850nMK) it.next();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("value", c1435850nMK.LIZIZ);
                    sQLiteDatabase.update("live_composer_tag_node", contentValues2, "node_id = ? and tag = ?", new String[]{String.valueOf(i), c1435850nMK.LIZ});
                }
            }
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com13.liv47", "usqlitnod", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            ALogger.e("LiveComposerSQLiteHelper", e);
        }
        LJI("updateComposerNode", false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.execSQL("Drop Table if exists live_composer_node");
        sQLiteDatabase.execSQL("Drop Table if exists live_composer_tag_node");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 2) {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("ALTER TABLE live_composer_node ADD COLUMN resource_id TEXT DEFAULT \"\" NOT NULL;");
            } else {
                return;
            }
        } else if (i >= 3 || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.execSQL("ALTER TABLE live_composer_node ADD COLUMN is_high_cost INTEGER DEFAULT 0 NOT NULL;");
    }
}
