package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229461C7p extends C1C81 {
    public static int LJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-660008870);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2229461C7p(C1C8E c1c8e) {
        super(c1c8e);
        Intrinsics.checkNotNull(c1c8e);
    }

    public final synchronized void LIZJ(List<? extends AppLaunchInfo> list) {
        if (list != null) {
            if (list.size() != 0) {
                try {
                    try {
                        LIZ();
                        SQLiteDatabase sQLiteDatabase = this.LIZIZ;
                        Intrinsics.checkNotNull(sQLiteDatabase);
                        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("replace into TB_RECENT_APPS(appID,appName,ttid,icon,type,orientation,mark,minJssdk,schema,state,summary,timestamp)values(?,?,?,?,?,?,?,?,?,?,?,?)");
                        for (AppLaunchInfo appLaunchInfo : list) {
                            sQLiteStatementCompileStatement.bindString(1, appLaunchInfo.appId);
                            sQLiteStatementCompileStatement.bindString(2, appLaunchInfo.appName);
                            sQLiteStatementCompileStatement.bindString(3, appLaunchInfo.ttid);
                            sQLiteStatementCompileStatement.bindString(4, appLaunchInfo.icon);
                            sQLiteStatementCompileStatement.bindLong(5, appLaunchInfo.type);
                            sQLiteStatementCompileStatement.bindLong(6, appLaunchInfo.orientation);
                            sQLiteStatementCompileStatement.bindLong(7, appLaunchInfo.mark);
                            sQLiteStatementCompileStatement.bindString(8, appLaunchInfo.minJssdk);
                            sQLiteStatementCompileStatement.bindString(9, appLaunchInfo.schema);
                            sQLiteStatementCompileStatement.bindLong(10, appLaunchInfo.state);
                            sQLiteStatementCompileStatement.bindString(11, appLaunchInfo.summary);
                            sQLiteStatementCompileStatement.bindLong(12, appLaunchInfo.timestamp);
                            sQLiteStatementCompileStatement.executeInsert();
                        }
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("data size is ");
                            sb.append(list.size());
                            BdpLogger.d("RecentAppsDao", StringBuilderCache.release(sb));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.hi.dat1.rec14.rec20", "aald", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RecentAppsDao", e);
                    }
                    return;
                } finally {
                    LIZIZ();
                }
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("RecentAppsDao", "no data to add");
        }
    }

    public final synchronized void LIZLLL(AppLaunchInfo appLaunchInfo) {
        LIZ();
        ContentValues contentValues = new ContentValues();
        contentValues.put("appID", appLaunchInfo.appId);
        contentValues.put("appName", appLaunchInfo.appName);
        contentValues.put("ttid", appLaunchInfo.ttid);
        contentValues.put("icon", appLaunchInfo.icon);
        contentValues.put("type", Integer.valueOf(appLaunchInfo.type));
        contentValues.put("orientation", Integer.valueOf(appLaunchInfo.orientation));
        contentValues.put("mark", Integer.valueOf(appLaunchInfo.mark));
        contentValues.put("minJssdk", appLaunchInfo.minJssdk);
        contentValues.put("schema", appLaunchInfo.schema);
        contentValues.put("state", Integer.valueOf(appLaunchInfo.state));
        contentValues.put("summary", appLaunchInfo.summary);
        contentValues.put("timestamp", Long.valueOf(appLaunchInfo.timestamp));
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("RecentAppsDao", "appId:", appLaunchInfo.appId, "appName:", appLaunchInfo.appName);
        }
        SQLiteDatabase sQLiteDatabase = this.LIZIZ;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.replace("TB_RECENT_APPS", null, contentValues);
        LIZIZ();
    }
}
