package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0H3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438960H3b implements InterfaceC469960IOh {
    public final SQLiteDatabase LIZ;
    public final String LIZIZ;
    public final C438690H2a LIZJ;
    public final boolean LIZLLL;

    public static int LIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("value");
        }
        Object[] objArr = {"value"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("value");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1834520486);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("value");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // X.InterfaceC469960IOh
    public final boolean clear() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = this.LIZ;
        if (sQLiteDatabase2 == null) {
            return false;
        }
        try {
            sQLiteDatabase2.beginTransaction();
            try {
                try {
                    this.LIZ.execSQL(String.format("DELETE FROM %s ", this.LIZIZ));
                    this.LIZ.setTransactionSuccessful();
                    TTVideoEngineLog.d("KVDBManager", "all cleared");
                    sQLiteDatabase = this.LIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat1.kv", "cle", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    sQLiteDatabase = this.LIZ;
                }
                sQLiteDatabase.endTransaction();
                return true;
            } catch (Throwable th) {
                this.LIZ.endTransaction();
                throw th;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.dat1.kv", "cle", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e2);
            return false;
        }
    }

    @Override // X.InterfaceC469960IOh
    public final String getString(String str) {
        return LIZIZ(str);
    }

    @Override // X.InterfaceC469960IOh
    public final boolean removeString(String str) {
        return LIZJ(str);
    }

    public final String LIZIZ(String str) {
        String string;
        if (!TextUtils.isEmpty(str) && this.LIZ != null) {
            try {
                Cursor cursorRawQuery = this.LIZ.rawQuery(String.format("SELECT * FROM %s WHERE key='%s'", this.LIZIZ, str), null);
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(LIZ(cursorRawQuery));
                } else {
                    string = null;
                }
                try {
                    try {
                        cursorRawQuery.close();
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get key: ");
                            sb.append(str);
                            sb.append(" value: ");
                            sb.append(string);
                            TTVideoEngineLog.d("KVDBManager", StringBuilderCache.release(sb));
                        }
                        return string;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.tt.dat1.kv", "g", "java/lang/Exception", ProfileManager.VERSION);
                        TTVideoEngineLog.d(e);
                        return null;
                    }
                } catch (Throwable unused) {
                    return string;
                }
            } catch (Exception e2) {
                e = e2;
                string = null;
            } catch (Throwable unused2) {
                return null;
            }
        } else {
            TTVideoEngineLog.e("KVDBManager", "open db fail");
            return null;
        }
    }

    public final boolean LIZJ(String str) {
        boolean z = false;
        if (this.LIZ != null && !TextUtils.isEmpty(str)) {
            try {
                this.LIZ.beginTransaction();
                try {
                    try {
                        this.LIZ.execSQL(String.format("DELETE FROM %s WHERE key='%s'", this.LIZIZ, str));
                        this.LIZ.setTransactionSuccessful();
                        this.LIZ.endTransaction();
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove key ");
                            sb.append(str);
                            TTVideoEngineLog.d("KVDBManager", StringBuilderCache.release(sb));
                        }
                        return true;
                    } catch (Throwable unused) {
                        this.LIZ.endTransaction();
                        if (!z) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("remove key ");
                            sb2.append(str);
                            TTVideoEngineLog.d("KVDBManager", StringBuilderCache.release(sb2));
                        }
                        return !z;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat1.kv", "rem", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        TTVideoEngineLog.d(e);
                        try {
                            this.LIZ.endTransaction();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.tt.dat1.kv", "rem", "java/lang/Throwable", ProfileManager.VERSION);
                                TTVideoEngineLog.d(th);
                                return !z;
                            } catch (Throwable unused2) {
                                return !z;
                            }
                        }
                    } catch (Throwable unused3) {
                        z = true;
                        this.LIZ.endTransaction();
                        if (!z && TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb22 = StringBuilderCache.get();
                            sb22.append("remove key ");
                            sb22.append(str);
                            TTVideoEngineLog.d("KVDBManager", StringBuilderCache.release(sb22));
                        }
                        return !z;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            TTVideoEngineLog.d("KVDBManager", "open db fail");
            return false;
        }
    }

    @Override // X.InterfaceC469960IOh
    public final boolean putString(String str, String str2) {
        return LIZLLL(str, str2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0H2a, android.database.sqlite.SQLiteOpenHelper] */
    public C438960H3b(final Context context, final String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            this.LIZIZ = str;
            ?? r0 = new SQLiteOpenHelper(context, str) { // from class: X.0H2a
                public static final Integer a = 1;

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                }

                {
                    int iIntValue = a.intValue();
                }
            };
            this.LIZJ = r0;
            try {
                SQLiteDatabase writableDatabase = r0.getWritableDatabase();
                this.LIZ = writableDatabase;
                if (writableDatabase != null) {
                    writableDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s(key TEXT PRIMARY KEY,value TEXT,time INTEGER)", str));
                }
                this.LIZLLL = true;
                return;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.tt.dat1.kv", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    TTVideoEngineLog.d(th);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("create db fail, table name ");
                        sb.append(this.LIZIZ);
                        TTVideoEngineLog.e("KVDBManager", StringBuilderCache.release(sb));
                    }
                    if (this.LIZJ == null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("create db fail, mHelper == null, table name ");
                        sb2.append(this.LIZIZ);
                        TTVideoEngineLog.e("KVDBManager", StringBuilderCache.release(sb2));
                    }
                    this.LIZLLL = false;
                    return;
                } catch (Throwable th2) {
                    if (this.LIZJ == null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("create db fail, mHelper == null, table name ");
                        sb3.append(this.LIZIZ);
                        TTVideoEngineLog.e("KVDBManager", StringBuilderCache.release(sb3));
                    }
                    this.LIZLLL = this.LIZJ != null;
                    throw th2;
                }
            }
        }
        TTVideoEngineLog.e("KVDBManager", "context or name is invalid");
    }

    public final boolean LIZLLL(String str, String str2) {
        boolean z = false;
        if (this.LIZ != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save key: ");
                sb.append(str);
                sb.append(" value: ");
                sb.append(str2);
                TTVideoEngineLog.i("KVDBManager", StringBuilderCache.release(sb));
            }
            try {
                this.LIZ.beginTransaction();
                try {
                    try {
                        try {
                            this.LIZ.execSQL(String.format("REPLACE INTO %s VALUES ('%s','%s',%d)", this.LIZIZ, str, str2, Long.valueOf(System.currentTimeMillis())));
                            this.LIZ.setTransactionSuccessful();
                            this.LIZ.endTransaction();
                            return true;
                        } catch (IllegalStateException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.dat1.kv", "sa", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            TTVideoEngineLog.d(e);
                            this.LIZ.endTransaction();
                            return true;
                        }
                    } catch (SQLException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.dat1.kv", "sa", "android/database/SQLException", ProfileManager.VERSION);
                        TTVideoEngineLog.d(e2);
                        try {
                            this.LIZ.endTransaction();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.tt.dat1.kv", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                                TTVideoEngineLog.d(th);
                                return !z;
                            } catch (Throwable unused) {
                                return !z;
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    this.LIZ.endTransaction();
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.s.tt.dat1.kv", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
                return !z;
            }
        }
        TTVideoEngineLog.e("KVDBManager", "open db fail");
        return false;
    }
}
