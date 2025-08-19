package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0H3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438970H3c {
    public static SQLiteDatabase LIZ = null;
    public static C438970H3c LIZIZ = null;
    public static int LIZJ = 200;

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
        extraInfo.setHashTokenValue(-559833236);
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

    public static void LIZIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C438970H3c.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C438970H3c(context.getApplicationContext());
                }
            }
        }
    }

    public C438970H3c(Context context) {
        if (context == null) {
            return;
        }
        if (C438980H3d.a == null) {
            synchronized (C438980H3d.class) {
                if (C438980H3d.a == null) {
                    C438980H3d.a = new C438980H3d(context.getApplicationContext());
                }
            }
        }
        C438980H3d c438980H3d = C438980H3d.a;
        if (c438980H3d != null) {
            try {
                SQLiteDatabase writableDatabase = c438980H3d.getWritableDatabase();
                LIZ = writableDatabase;
                if (writableDatabase != null) {
                    LIZ.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s(vid TEXT PRIMARY KEY,videomodel TEXT,time INTEGER)", "videomodel"));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.dat1.vid17", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
            }
        }
    }

    public static void LIZJ(String str, String str2) {
        SQLiteDatabase sQLiteDatabase;
        if (LIZ != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert vid:");
                sb.append(str);
                sb.append(" videomodel:");
                sb.append(str2);
                TTVideoEngineLog.i("VideoModelDBManager", StringBuilderCache.release(sb));
            }
            int i = 0;
            try {
                LIZ.beginTransaction();
                try {
                    try {
                        LIZ.execSQL(String.format("REPLACE INTO %s VALUES ('%s','%s',%d)", "videomodel", str, str2, Long.valueOf(System.currentTimeMillis())));
                        LIZ.execSQL(String.format("DELETE FROM %s WHERE vid IN (SELECT vid FROM %s ORDER BY time DESC LIMIT -1 OFFSET %d)", "videomodel", "videomodel", Integer.valueOf(LIZJ)));
                        LIZ.setTransactionSuccessful();
                        sQLiteDatabase = LIZ;
                    } catch (Throwable th) {
                        LIZ.endTransaction();
                        throw th;
                    }
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat1.vid17", "ins", "android/database/SQLException", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    LIZ.endTransaction();
                    if (LIZ == null) {
                        i = -1;
                    } else {
                        try {
                            Cursor cursorRawQuery = LIZ.rawQuery(String.format("SELECT COUNT(*) FROM %s", "videomodel"), null);
                            if (cursorRawQuery.moveToFirst()) {
                                i = (int) cursorRawQuery.getLong(0);
                            }
                            cursorRawQuery.close();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.tt.dat1.vid17", "cou", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.d(e2);
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("count:");
                            sb2.append(i);
                            TTVideoEngineLog.d("VideoModelDBManager", StringBuilderCache.release(sb2));
                        }
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sqlExcHappen count ");
                        sb3.append(i);
                        TTVideoEngineLog.d("VideoModelDBManager", StringBuilderCache.release(sb3));
                    }
                    if (i > 0) {
                        int i2 = i - 10;
                        LIZJ = i2;
                        if (i2 < 20) {
                            LIZJ = 20;
                            return;
                        }
                        return;
                    }
                    return;
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.tt.dat1.vid17", "ins", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e3);
                    sQLiteDatabase = LIZ;
                }
                sQLiteDatabase.endTransaction();
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.tt.dat1.vid17", "ins", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e4);
            }
        }
    }
}
