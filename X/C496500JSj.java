package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496500JSj extends C496510JSk {
    public static int LIZJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-708414693);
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

    public final synchronized void LIZLLL() {
        try {
            LIZ();
            this.LIZIZ.execSQL(String.format("delete from %s where lastTime<=?", "TB_REENTER"), new Object[]{Long.valueOf(System.currentTimeMillis() - 15552000000L)});
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.ree1.ree2", "delexp1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.i("ReenterDao", e.getMessage());
        }
    }

    public C496500JSj(C1C8I c1c8i) {
        super(c1c8i);
    }

    public final synchronized void LJFF(C0JMQ c0jmq) {
        if (c0jmq == null) {
            return;
        }
        try {
            LIZ();
            SQLiteStatement sQLiteStatementCompileStatement = this.LIZIZ.compileStatement("insert or replace into TB_REENTER(appID,isShow,lastTime,weekUsage)values(?,?,?,?)");
            sQLiteStatementCompileStatement.bindString(1, c0jmq.LIZIZ);
            sQLiteStatementCompileStatement.bindLong(2, c0jmq.LIZ);
            sQLiteStatementCompileStatement.bindLong(3, c0jmq.LIZJ);
            sQLiteStatementCompileStatement.bindLong(4, c0jmq.LIZLLL);
            sQLiteStatementCompileStatement.executeInsert();
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.ree1.ree2", "insree1ent4", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ReenterDao", e);
        }
    }

    public final synchronized C0JMQ LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C0JMQ c0jmq = new C0JMQ();
        try {
            LIZ();
            Cursor cursorQuery = this.LIZIZ.query("TB_REENTER", null, "appId = ?", new String[]{str}, null, null, null);
            this.LIZJ = cursorQuery;
            if (cursorQuery.moveToNext()) {
                c0jmq.LIZIZ = str;
                Cursor cursor = this.LIZJ;
                c0jmq.LIZ = cursor.getShort(LIZJ(cursor, "isShow"));
                Cursor cursor2 = this.LIZJ;
                c0jmq.LIZJ = cursor2.getLong(LIZJ(cursor2, "lastTime"));
                Cursor cursor3 = this.LIZJ;
                c0jmq.LIZLLL = cursor3.getShort(LIZJ(cursor3, "weekUsage"));
            }
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.ree1.ree2", "gree1ent4", "java/lang/Exception", ProfileManager.VERSION);
            Cursor cursor4 = this.LIZJ;
            if (cursor4 != null) {
                cursor4.close();
                this.LIZJ = null;
            }
            this.LIZIZ.close();
            AppBrandLogger.e("ReenterDao", e);
        }
        return c0jmq;
    }
}
