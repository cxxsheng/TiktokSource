package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314971Fci {
    public static final Object LIZIZ = new Object();
    public static C2314971Fci LIZJ;
    public SQLiteDatabase LIZ;

    public final SQLiteDatabase LIZIZ() {
        try {
            SQLiteDatabase sQLiteDatabase = this.LIZ;
            if (sQLiteDatabase == null) {
                return null;
            }
            return sQLiteDatabase;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "createDBObject", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZJ() {
        SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
        if (sQLiteDatabaseLIZIZ != null) {
            sQLiteDatabaseLIZIZ.beginTransaction();
            if (Unit.INSTANCE != null) {
                try {
                    if (sQLiteDatabaseLIZIZ != null) {
                        try {
                            sQLiteDatabaseLIZIZ.delete("preload_table", null, null);
                            sQLiteDatabaseLIZIZ.setTransactionSuccessful();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "delal", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZIZ("JKL", "[预加载][数据库][删除表-失败]", e);
                        }
                    }
                } finally {
                    sQLiteDatabaseLIZIZ.endTransaction();
                }
            }
        }
    }

    public final List<C2315061Fcr> LJFF() {
        SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        if (sQLiteDatabaseLIZIZ != null) {
            try {
                cursorRawQuery = sQLiteDatabaseLIZIZ.rawQuery("select * from preload_table", null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "queryPreloadDBList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return arrayList;
            }
        }
        if (cursorRawQuery == null) {
            return arrayList;
        }
        if (cursorRawQuery.moveToFirst()) {
            while (!cursorRawQuery.isAfterLast()) {
                String string = cursorRawQuery.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "result.getString(0)");
                String string2 = cursorRawQuery.getString(1);
                Intrinsics.checkNotNullExpressionValue(string2, "result.getString(1)");
                String string3 = cursorRawQuery.getString(2);
                Intrinsics.checkNotNullExpressionValue(string3, "result.getString(2)");
                String string4 = cursorRawQuery.getString(3);
                Intrinsics.checkNotNullExpressionValue(string4, "result.getString(3)");
                long j = cursorRawQuery.getLong(4);
                String string5 = cursorRawQuery.getString(5);
                Intrinsics.checkNotNullExpressionValue(string5, "result.getString(5)");
                arrayList.add(new C2315061Fcr(string, string2, string3, string4, j, string5));
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public C2314971Fci(Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Context applicationContext = ((Context) context).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context as Context).applicationContext");
        try {
            this.LIZ = new SQLiteOpenHelper(applicationContext) { // from class: X.0HQH
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.execSQL("create table if not exists preload_table(file_name TEXT primary key,resource_key TEXT,uri TEXT,res_name TEXT,last_access_time INTEGER,busi_key_list TEXT)");
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("onUpgrade，newVersion is ", Integer.valueOf(i2));
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZ("JKL", strStringPlus);
                    if (sQLiteDatabase == null) {
                        return;
                    }
                    sQLiteDatabase.beginTransaction();
                    try {
                        try {
                            sQLiteDatabase.setTransactionSuccessful();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.DataBaseHelper", "oupg", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } finally {
                        sQLiteDatabase.endTransaction();
                    }
                }
            }.getWritableDatabase();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "createDb", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final boolean LIZ(String str) {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
        boolean z = true;
        if (sQLiteDatabaseLIZIZ == null || (cursorRawQuery = sQLiteDatabaseLIZIZ.rawQuery("select * from preload_table where file_name=?", new String[]{str})) == null) {
            return false;
        }
        cursorRawQuery.moveToFirst();
        while (true) {
            if (!cursorRawQuery.isAfterLast()) {
                String string = cursorRawQuery.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "result.getString(0)");
                if (Intrinsics.areEqual(string, str)) {
                    break;
                }
                cursorRawQuery.moveToNext();
            } else {
                z = false;
                break;
            }
        }
        cursorRawQuery.close();
        return z;
    }

    public final void LIZLLL(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
        if (sQLiteDatabaseLIZIZ != null) {
            sQLiteDatabaseLIZIZ.beginTransaction();
            try {
                if (Unit.INSTANCE != null) {
                    try {
                        if (LIZ(fileName)) {
                            if (sQLiteDatabaseLIZIZ == null) {
                                return;
                            } else {
                                sQLiteDatabaseLIZIZ.delete("preload_table", "file_name=?", new String[]{fileName});
                            }
                        } else if (sQLiteDatabaseLIZIZ == null) {
                            return;
                        }
                        sQLiteDatabaseLIZIZ.setTransactionSuccessful();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "deleteByFileName", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[预加载][数据库][删除-失败][");
                        sb.append(fileName);
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease, e);
                        if (sQLiteDatabaseLIZIZ == null) {
                            return;
                        }
                    }
                    sQLiteDatabaseLIZIZ.endTransaction();
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseLIZIZ != null) {
                    sQLiteDatabaseLIZIZ.endTransaction();
                }
                throw th;
            }
        }
    }

    public final C2315061Fcr LJ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
        C2315061Fcr c2315061Fcr = null;
        if (sQLiteDatabaseLIZIZ != null) {
            try {
                Cursor cursorRawQuery = sQLiteDatabaseLIZIZ.rawQuery("select * from preload_table where file_name=?", new String[]{fileName});
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst() && !cursorRawQuery.isAfterLast()) {
                        String string = cursorRawQuery.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string, "result.getString(0)");
                        String string2 = cursorRawQuery.getString(1);
                        Intrinsics.checkNotNullExpressionValue(string2, "result.getString(1)");
                        String string3 = cursorRawQuery.getString(2);
                        Intrinsics.checkNotNullExpressionValue(string3, "result.getString(2)");
                        String string4 = cursorRawQuery.getString(3);
                        Intrinsics.checkNotNullExpressionValue(string4, "result.getString(3)");
                        long j = cursorRawQuery.getLong(4);
                        String string5 = cursorRawQuery.getString(5);
                        Intrinsics.checkNotNullExpressionValue(string5, "result.getString(5)");
                        c2315061Fcr = new C2315061Fcr(string, string2, string3, string4, j, string5);
                    }
                    cursorRawQuery.close();
                    return c2315061Fcr;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "queryByFileName", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c2315061Fcr;
            }
        }
        return null;
    }
}
