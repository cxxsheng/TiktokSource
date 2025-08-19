package X;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.database.BaseDaoHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228531C4a extends BaseDaoHelper {
    public final void LIZ(List cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        BdpLogger.i("MiniAppCookieDao", "delete", Integer.valueOf(cookies.size()));
        transaction(new ALambdaS931S0100000_47(cookies, (List<C2228541C4b>) 55));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        try {
            db.execSQL("CREATE TABLE cookies(id integer primary key autoincrement,name TEXT NOT NULL,value TEXT NOT NULL,domain TEXT NOT NULL,version INTEGER NOT NULL DEFAULT 1,expires_utc INTEGER NOT NULL,path TEXT NOT NULL,is_secure INTEGER NOT NULL,is_httponly INTEGER NOT NULL,is_persistent INTEGER NOT NULL DEFAULT 1,host_only INTEGER NOT NULL DEFAULT 1,creation_utc INTEGER NOT NULL,last_access_utc INTEGER NOT NULL,UNIQUE (domain, name, path));");
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ne.coo.min155", "oc", "android/database/SQLException", ProfileManager.VERSION);
            BdpLogger.e("MiniAppCookieDao", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2228531C4a(Context context, String path) {
        super(context, path, null, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
