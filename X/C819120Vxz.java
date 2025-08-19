package X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0Vxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819120Vxz extends SQLiteOpenHelper {
    public static volatile C819120Vxz c;
    public final SQLiteDatabase a;
    public final SQLiteDatabase b;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public C819120Vxz() {
        super(AppContextManager.INSTANCE.getApplicationContext(), "DOUYIN_SCORE.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.a = getWritableDatabase();
        this.b = getReadableDatabase();
    }

    public static C819120Vxz LIZ() {
        if (c == null) {
            synchronized (C819120Vxz.class) {
                if (c == null) {
                    c = new C819120Vxz();
                }
            }
        }
        return c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_open` (\n\t`open_time`\tINTEGER UNIQUE);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            super.onDowngrade(sQLiteDatabase, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.sco5.dou53", "odow2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b53f).show();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
        }
    }
}
