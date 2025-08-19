package X;

import android.app.Application;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229551C7y {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C2229461C7p LIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1C8G] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1C8E] */
    public C2229551C7y() throws SQLException {
        final Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        final ?? r0 = new SQLiteOpenHelper(application) { // from class: X.1C8G
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                LIZ(db);
            }

            public static void LIZ(SQLiteDatabase sQLiteDatabase) throws SQLException {
                String str = String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                try {
                    sQLiteDatabase.execSQL(str);
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.hi.dat1.usa.usa1", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
                    BdpLogger.e("UsageRecordDbOpenHelper", e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onDowngrade(SQLiteDatabase db, int i, int i2) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                if (i > i2) {
                    String str = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    db.execSQL(str);
                    LIZ(db);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                if (i < i2 && 2 == i2 && i == 1) {
                    try {
                        String str = String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR"}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        db.execSQL(str);
                        String str2 = String.format("insert into %s select * from %s;", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        db.execSQL(str2);
                        String str3 = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        db.execSQL(str3);
                        String str4 = String.format("alter table %s rename to %s;", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"}, 2));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                        db.execSQL(str4);
                    } catch (SQLException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.hi.dat1.usa.usa1", "usce", "android/database/SQLException", ProfileManager.VERSION);
                        BdpLogger.e("UsageRecordDbOpenHelper", e);
                    }
                }
            }
        };
        C1C81 c1c81 = new C1C81(r0) { // from class: X.1C85
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNull(r0);
            }
        };
        c1c81.LIZ();
        String str = String.format("delete from %s where startTime<=?", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SQLiteDatabase sQLiteDatabase = c1c81.LIZIZ;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.execSQL(str, new Object[]{Long.valueOf(System.currentTimeMillis() - 172800000)});
        c1c81.LIZIZ();
        this.LIZ = new C2229461C7p(new SQLiteOpenHelper(application) { // from class: X.1C8E
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase db, int i, int i2) {
                Intrinsics.checkNotNullParameter(db, "db");
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String str2 = String.format("create table %s(appID text,appName text, ttid text,icon text,type integer,orientation integer,mark integer,minJssdk text,schema text,state integer,summary text,timestamp Long,UNIQUE(appID));", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                try {
                    db.execSQL(str2);
                } catch (SQLException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.hi.dat1.rec14.rec161", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
                    BdpLogger.e("RecentAppsDbOpenHelper", e);
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onDowngrade(SQLiteDatabase db, int i, int i2) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                if (i > i2) {
                    String str2 = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    db.execSQL(str2);
                }
            }
        });
    }
}
