package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Usf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790340Usf extends SQLiteOpenHelper {
    public static final C790350Usg a = new Object() { // from class: X.0Usg
    };
    public static volatile C790340Usf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C790340Usf(Context context) {
        super(context, "scene_recognition.db", (SQLiteDatabase.CursorFactory) null, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int LIZ(String sceneId) throws Throwable {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        int i = 0;
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT count FROM scenes WHERE scene_id = ?", new String[]{sceneId});
        try {
            if (cursorRawQuery.moveToFirst()) {
                i = cursorRawQuery.getInt(0);
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return i;
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.sce.dat.SceneDbHelper", "querySceneCount", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        try {
            db.execSQL("CREATE TABLE scenes (\n    scene_id TEXT PRIMARY KEY,\n    timestamp INTEGER,\n    origin TEXT,\n    attach_scene TEXT,\n    count INTEGER DEFAULT 1,\n    view_count INTEGER DEFAULT 0,\n    client_component TEXT\n)");
            db.execSQL("CREATE TABLE transitions (\n    from_scene_id TEXT,\n    to_scene_id TEXT,\n    count INTEGER DEFAULT 1,\n    avg_duration INTEGER,\n    last_update INTEGER,\n    PRIMARY KEY (from_scene_id, to_scene_id)\n)");
            db.execSQL("CREATE INDEX idx_from_id ON transitions(from_scene_id)");
            db.execSQL("    CREATE TABLE IF NOT EXISTS url_records (\n    host TEXT NOT NULL,\n    path TEXT NOT NULL,\n    count REAL NOT NULL,\n    template_size INTEGER,\n    last_visit_ts INTEGER NOT NULL,\n    decayed_score REAL NOT NULL,\n    PRIMARY KEY (host, path)\n)");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_url_records_score ON url_records(decayed_score DESC)");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_url_records_last_visit ON url_records(last_visit_ts DESC)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.dat.SceneDbHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate sqlite error: ");
            sb.append(e.getMessage());
            hybridLogger.e("AnnieXSceneManager", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void LIZIZ(C790040UsB scene) throws SQLException {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (LIZ(scene.LIZ) > 0) {
            z = true;
        } else {
            z = false;
        }
        long jIntValue = 0;
        String str = "";
        if (z) {
            SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement("UPDATE scenes SET\n    count = count + 1,\n    timestamp = ?,\n    attach_scene = ?,\n    origin = ?,\n    view_count = ?,\n    client_component = ?\nWHERE scene_id = ?");
            sQLiteStatementCompileStatement.bindLong(1, scene.LIZJ);
            String str2 = scene.LJ;
            if (str2 == null) {
                str2 = "";
            }
            sQLiteStatementCompileStatement.bindString(2, str2);
            sQLiteStatementCompileStatement.bindString(3, scene.LIZLLL.name());
            Integer num = scene.LJII;
            if (num != null) {
                jIntValue = num.intValue();
            }
            sQLiteStatementCompileStatement.bindLong(4, jIntValue);
            String str3 = scene.LJI;
            if (str3 != null) {
                str = str3;
            }
            sQLiteStatementCompileStatement.bindString(5, str);
            sQLiteStatementCompileStatement.bindString(6, scene.LIZ);
            sQLiteStatementCompileStatement.executeUpdateDelete();
            sQLiteStatementCompileStatement.close();
            return;
        }
        SQLiteStatement sQLiteStatementCompileStatement2 = writableDatabase.compileStatement("INSERT INTO scenes\n(scene_id, attach_scene, \n timestamp, origin, \n count, view_count,\n client_component)\nVALUES (?, ?, ?, ?, 1, ?, ?)");
        sQLiteStatementCompileStatement2.bindString(1, scene.LIZ);
        String str4 = scene.LJ;
        if (str4 == null) {
            str4 = "";
        }
        sQLiteStatementCompileStatement2.bindString(2, str4);
        sQLiteStatementCompileStatement2.bindLong(3, scene.LIZJ);
        sQLiteStatementCompileStatement2.bindString(4, scene.LIZLLL.name());
        Integer num2 = scene.LJII;
        if (num2 != null) {
            jIntValue = num2.intValue();
        }
        sQLiteStatementCompileStatement2.bindLong(5, jIntValue);
        String str5 = scene.LJI;
        if (str5 != null) {
            str = str5;
        }
        sQLiteStatementCompileStatement2.bindString(6, str);
        sQLiteStatementCompileStatement2.executeInsert();
        sQLiteStatementCompileStatement2.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i < 4) {
            try {
                db.execSQL("    CREATE TABLE IF NOT EXISTS url_records (\n    host TEXT NOT NULL,\n    path TEXT NOT NULL,\n    count REAL NOT NULL,\n    template_size INTEGER,\n    last_visit_ts INTEGER NOT NULL,\n    decayed_score REAL NOT NULL,\n    PRIMARY KEY (host, path)\n)");
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_url_records_score ON url_records(decayed_score DESC)");
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_url_records_last_visit ON url_records(last_visit_ts DESC)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.dat.SceneDbHelper", "oupg", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpgrade sqlite error: ");
                sb.append(e.getMessage());
                hybridLogger.e("AnnieXSceneManager", StringBuilderCache.release(sb), null, null);
            }
        }
    }
}
