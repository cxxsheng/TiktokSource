package X;

import android.app.Application;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0J7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491160J7v {
    public final C0H3S LIZ;
    public final C496500JSj LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1C8H] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1C8I] */
    public C491160J7v() throws SQLException {
        final Application hostApplication = HostAppInfoUtil.getHostApplication();
        C0H3S c0h3s = new C0H3S(new SQLiteOpenHelper(hostApplication) { // from class: X.1C8H
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                LIZ(sQLiteDatabase);
            }

            public static void LIZ(SQLiteDatabase sQLiteDatabase) throws SQLException {
                try {
                    sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", "TB_USAGE_RECODR"));
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.usa.usa1", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
                    AppBrandLogger.e("UsageRecordDbOpenHelper", e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                if (i > i2) {
                    sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_USAGE_RECODR"));
                    LIZ(sQLiteDatabase);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                if (i < i2 && 2 == i2 && i == 1) {
                    try {
                        sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", "TB_TEMP_USAGE_RECODR"));
                        sQLiteDatabase.execSQL(String.format("insert into %s select * from %s;", "TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"));
                        sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_USAGE_RECODR"));
                        sQLiteDatabase.execSQL(String.format("alter table %s rename to %s;", "TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"));
                    } catch (SQLException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.usa.usa1", "usce", "android/database/SQLException", ProfileManager.VERSION);
                        AppBrandLogger.e("UsageRecordDbOpenHelper", e);
                    }
                }
            }
        });
        this.LIZ = c0h3s;
        c0h3s.LIZ();
        c0h3s.LIZIZ.execSQL(String.format("delete from %s where startTime<=?", "TB_USAGE_RECODR"), new Object[]{Long.valueOf(System.currentTimeMillis() - 172800000)});
        c0h3s.LIZIZ();
        new SQLiteOpenHelper(hostApplication) { // from class: X.1C8F
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                try {
                    sQLiteDatabase.execSQL(String.format("create table %s(appID text,appName text, ttid text,icon text,type integer,orientation integer,mark integer,minJssdk text,schema text,state integer,summary text,timestamp Long,UNIQUE(appID));", "TB_RECENT_APPS"));
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.rec14.rec161", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
                    AppBrandLogger.e("RecentAppsDbOpenHelper", e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                if (i > i2) {
                    sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_RECENT_APPS"));
                }
            }
        };
        this.LIZIZ = new C496500JSj(new SQLiteOpenHelper(hostApplication) { // from class: X.1C8I
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                try {
                    sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,isShow short,lastTime long,weekUsage int,UNIQUE(appID));", "TB_REENTER"));
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.ree1.ree4", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
                    AppBrandLogger.e("ReenterDbOpenHelper", e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                if (i < i2 && 1 == i2) {
                    AppBrandLogger.i("ReenterDbOpenHelper", "upgrade");
                }
            }
        });
    }
}
