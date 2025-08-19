package X;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;

/* renamed from: X.0HwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461290HwC {
    public final C440060H7h LIZ;
    public SQLiteDatabase LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0H7h] */
    public C461290HwC() {
        final Context applicationContext = TTAccountInit.getConfig().getApplicationContext();
        this.LIZ = new SQLiteOpenHelper(applicationContext) { // from class: X.0H7h
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                try {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS login_info (time integer primary key , type integer , info text , uid integer , avatar_url text , screen_name text , platform_avatar_url text, platform_screen_name text,sec_uid text,ext text);");
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.sav8.dat1.dbh", "oc", "android/database/SQLException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                if (i < 2) {
                    sQLiteDatabase.execSQL("alter TABLE login_info add COLUMN sec_uid text ");
                    sQLiteDatabase.execSQL("alter TABLE login_info add COLUMN ext text ");
                    C0VYC.LIZ("DBHelper", "update db ");
                }
            }
        };
        this.LIZIZ = null;
    }

    public final boolean LIZ() {
        try {
            SQLiteDatabase sQLiteDatabase = this.LIZIZ;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                return true;
            }
            C440060H7h c440060H7h = this.LIZ;
            if (c440060H7h != null) {
                this.LIZIZ = c440060H7h.getWritableDatabase();
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.sav8.dat1.DBService", "checkOpenDB", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
