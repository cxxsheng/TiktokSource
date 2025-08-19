package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693119oM extends SQLiteOpenHelper {
    public static final Boolean a = Boolean.FALSE;
    public static final C21693119oM b = new C21693119oM(C442650HHg.LIZ());

    public static int LIZIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-632595129);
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

    public C21693119oM(Context context) {
        super(context, "VSCacheSQLHelper.db", (SQLiteDatabase.CursorFactory) null, 6);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS VSVideoCache (_id integer primary key autoincrement, title varchar(256),video_id varchar(256) NOT NULL,download_size long,total_size long,time long,state integer,error_code integer,season_name varchar(256),season_id varchar(256),definition varchar(256),episode_id long,video_key varchar(256),video_duration long,current_period varchar(256),cover_url varchar(256),item_id varchar(256),style integer,position long,vertical_url varchar(256),vertical_width long,vertical_margin_l long,vertical_margin_p long,horizontal_url varchar(256),horizontal_width long,horizontal_margin_l long,horizontal_margin_p long,episode_stage_type integer,download_uid varchar(256))");
    }

    public static void LIZJ(ContentValues contentValues, String str, String[] strArr) {
        if (a.booleanValue()) {
            ALogger.e("VSCacheSQLHelper", new RuntimeException("update"));
        }
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = b.getWritableDatabase();
            writableDatabase.beginTransaction();
            writableDatabase.update("VSVideoCache", contentValues, str, strArr);
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.vsc1", "u", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                if (writableDatabase != null) {
                    writableDatabase.endTransaction();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r5.isClosed() == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.database.sqlite.SQLiteDatabase r7, java.lang.String r8, java.lang.String r9) throws android.database.SQLException {
        /*
            java.lang.Boolean r0 = X.C21693119oM.a
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L14
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "checkAndAddColumn"
            r1.<init>(r0)
            java.lang.String r0 = "VSCacheSQLHelper"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        L14:
            r5 = 0
            r6 = 0
            java.lang.String r0 = "SELECT * FROM VSVideoCache LIMIT 0"
            android.database.Cursor r5 = r7.rawQuery(r0, r5)     // Catch: java.lang.Throwable -> L26
            if (r5 == 0) goto L47
            int r1 = LIZIZ(r5, r8)     // Catch: java.lang.Throwable -> L26
            r0 = -1
            if (r1 == r0) goto L3c
            goto L3b
        L26:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.vs.ca.mo.vsc1"
            java.lang.String r2 = "chandacol4"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L47
            boolean r0 = r5.isClosed()
            if (r0 != 0) goto L47
            goto L42
        L3b:
            r6 = 1
        L3c:
            boolean r0 = r5.isClosed()
            if (r0 != 0) goto L45
        L42:
            r5.close()
        L45:
            if (r6 != 0) goto L4a
        L47:
            r7.execSQL(r9)
        L4a:
            return
        L4b:
            r1 = move-exception
            if (r5 == 0) goto L57
            boolean r0 = r5.isClosed()
            if (r0 != 0) goto L57
            r5.close()
        L57:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21693119oM.LIZ(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:4)(9:9|(8:11|(7:13|(2:15|(1:30))|8|28|18|24|25)|7|8|28|18|24|25)|6|7|8|28|18|24|25)|5|6|7|8|28|18|24|25|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        throw r0;
     */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r6, int r7, int r8) throws android.database.SQLException {
        /*
            r5 = this;
            r0 = 2
            if (r7 >= r0) goto L5f
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN item_id varchar(256)"
            r6.execSQL(r0)
        L8:
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN style integer"
            r6.execSQL(r0)
        Ld:
            java.lang.String r1 = "position"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN position long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "vertical_url"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN vertical_url varchar(256)"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "vertical_width"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN vertical_width long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "vertical_margin_l"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN vertical_margin_l long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "vertical_margin_p"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN vertical_margin_p long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "horizontal_url"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN horizontal_url varchar(256)"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "horizontal_width"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN horizontal_width long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "horizontal_margin_l"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN horizontal_margin_l long"
            LIZ(r6, r1, r0)
            java.lang.String r1 = "horizontal_margin_p"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN horizontal_margin_p long"
            LIZ(r6, r1, r0)
        L4c:
            java.lang.String r1 = "episode_stage_type"
            java.lang.String r0 = "ALTER TABLE VSVideoCache ADD COLUMN episode_stage_type integer"
            LIZ(r6, r1, r0)
        L53:
            java.lang.String r3 = "create table VSVideoCache_dg_tmp( _id integer primary key autoincrement, title varchar(256), video_id varchar(256) not null, download_size long, total_size long, time long, state integer, error_code integer, season_name varchar(256), season_id varchar(256), definition varchar(256), episode_id long, video_key varchar(256), video_duration long, current_period varchar(256), cover_url varchar(256), item_id varchar(256), style integer, position long, vertical_url varchar(256), vertical_width long, vertical_margin_l long, vertical_margin_p long, horizontal_url varchar(256), horizontal_width long, horizontal_margin_l long, horizontal_margin_p long, episode_stage_type integer, download_uid varchar(256))"
            java.lang.String r2 = "insert into VSVideoCache_dg_tmp( title, video_id, download_size, total_size, time, state, error_code, season_name, season_id, definition, episode_id, video_key, video_duration, current_period, cover_url, item_id, style, position, vertical_url, vertical_width, vertical_margin_l, vertical_margin_p, horizontal_url, horizontal_width, horizontal_margin_l, horizontal_margin_p, episode_stage_type)select  title, video_id, download_size, total_size, time, state, error_code, season_name, season_id, definition, episode_id, video_key, video_duration, current_period, cover_url, item_id, style, position, vertical_url, vertical_width, vertical_margin_l, vertical_margin_p, horizontal_url, horizontal_width, horizontal_margin_l, horizontal_margin_p, episode_stage_type from VSVideoCache"
            java.lang.String r1 = "drop table VSVideoCache"
            java.lang.String r0 = "alter table VSVideoCache_dg_tmp rename to VSVideoCache"
            r6.beginTransaction()
            goto L6c
        L5f:
            r0 = 3
            if (r7 < r0) goto L8
            r0 = 4
            if (r7 < r0) goto Ld
            r0 = 5
            if (r7 < r0) goto L4c
            r0 = 6
            if (r7 >= r0) goto L94
            goto L53
        L6c:
            r6.execSQL(r3)     // Catch: java.lang.Throwable -> L7c
            r6.execSQL(r2)     // Catch: java.lang.Throwable -> L7c
            r6.execSQL(r1)     // Catch: java.lang.Throwable -> L7c
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> L7c
            r6.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L7c
            goto L91
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.vs.ca.mo.vsc1"
            java.lang.String r2 = "utvesix"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L8c
            goto L91
        L8c:
            r0 = move-exception
            r6.endTransaction()
            throw r0
        L91:
            r6.endTransaction()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21693119oM.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
    }
}
