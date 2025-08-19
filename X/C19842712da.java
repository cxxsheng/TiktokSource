package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.util.SparseArray;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19842712da {
    public static volatile C19842712da LJ;
    public final SparseArray<Map<String, C19843112de>> LIZ;
    public final C19842912dc LIZIZ;
    public final TransmitThreadPoolExecutor LIZJ;
    public volatile SQLiteStatement LIZLLL;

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
        extraInfo.setHashTokenValue(-805308446);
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

    /* JADX WARN: Type inference failed for: r1v0, types: [X.12dc] */
    public C19842712da(Context context) {
        SparseArray<Map<String, C19843112de>> sparseArray = new SparseArray<>(2);
        this.LIZ = sparseArray;
        this.LIZJ = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        final Context applicationContext = context.getApplicationContext();
        this.LIZIZ = new SQLiteOpenHelper(applicationContext) { // from class: X.12dc
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS video_http_header_t(_id INTEGER PRIMARY KEY AUTOINCREMENT,key TEXT,mime TEXT,contentLength INTEGER,flag INTEGER,extra TEXT)");
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                if (i == 1) {
                    sQLiteDatabase.execSQL("ALTER TABLE video_http_header_t ADD COLUMN flag INTEGER DEFAULT 0");
                    sQLiteDatabase.execSQL("ALTER TABLE video_http_header_t ADD COLUMN extra TEXT DEFAULT ''");
                } else if (i == 2) {
                    sQLiteDatabase.execSQL("ALTER TABLE video_http_header_t ADD COLUMN extra TEXT DEFAULT ''");
                } else {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS video_http_header_t");
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS video_http_header_t(_id INTEGER PRIMARY KEY AUTOINCREMENT,key TEXT,mime TEXT,contentLength INTEGER,flag INTEGER,extra TEXT)");
                }
            }
        };
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087 A[PHI: r14
      0x0087: PHI (r14v3 X.12de) = (r14v2 X.12de), (r14v2 X.12de), (r14v4 X.12de) binds: [B:14:0x0049, B:16:0x004f, B:20:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19843112de LIZIZ(int r21, java.lang.String r22) {
        /*
            r20 = this;
            r2 = r22
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r7 = 0
            if (r0 == 0) goto La
            return r7
        La:
            r4 = r20
            android.util.SparseArray<java.util.Map<java.lang.String, X.12de>> r0 = r4.LIZ
            r3 = r21
            java.lang.Object r1 = r0.get(r3)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L1a
            r14 = r7
            goto L23
        L1a:
            java.lang.Object r14 = r1.get(r2)
            X.12de r14 = (X.C19843112de) r14
            if (r14 == 0) goto L23
            return r14
        L23:
            X.12dc r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L90
            android.database.sqlite.SQLiteDatabase r5 = r0.getReadableDatabase()     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = "video_http_header_t"
            java.lang.String r8 = "key=? AND flag=?"
            r0 = 2
            java.lang.String[] r9 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L90
            r0 = 0
            r9[r0] = r2     // Catch: java.lang.Throwable -> L90
            java.lang.String r4 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L90
            r0 = 1
            r9[r0] = r4     // Catch: java.lang.Throwable -> L90
            java.lang.String r13 = "1"
            r10 = r7
            r11 = r7
            r12 = r7
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L90
            if (r4 == 0) goto L8a
            int r0 = r4.getCount()     // Catch: java.lang.Throwable -> L8b
            if (r0 <= 0) goto L87
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L87
            java.lang.String r0 = "key"
            int r0 = LIZ(r4, r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r15 = r4.getString(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "mime"
            int r0 = LIZ(r4, r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r16 = r4.getString(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "contentLength"
            int r0 = LIZ(r4, r0)     // Catch: java.lang.Throwable -> L8b
            int r17 = r4.getInt(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "extra"
            int r0 = LIZ(r4, r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r19 = r4.getString(r0)     // Catch: java.lang.Throwable -> L8b
            X.12de r14 = new X.12de     // Catch: java.lang.Throwable -> L8b
            r18 = r3
            r14.<init>(r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L8b
            if (r1 == 0) goto L85
            r1.put(r2, r14)     // Catch: java.lang.Throwable -> L8b
        L85:
            if (r4 == 0) goto L8a
        L87:
            r4.close()
        L8a:
            return r14
        L8b:
            if (r4 == 0) goto L90
            r4.close()
        L90:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19842712da.LIZIZ(int, java.lang.String):X.12de");
    }
}
