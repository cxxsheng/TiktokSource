package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0nP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1437550nP4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveEffectSQLHelper a;
    public final /* synthetic */ String b;

    public RunnableC1437550nP4(LiveEffectSQLHelper liveEffectSQLHelper, String str) {
        this.a = liveEffectSQLHelper;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveEffectSQLHelper liveEffectSQLHelper = this.a;
        String str = this.b;
        int iLIZJ = liveEffectSQLHelper.LIZJ(str) + 1;
        liveEffectSQLHelper.LIZLLL("", true);
        SQLiteDatabase writableDatabase = liveEffectSQLHelper.getWritableDatabase();
        Cursor cursor = null;
        try {
            Cursor cursorQuery = writableDatabase.query("live_effect_count", null, "effect_id=?", new String[]{str}, null, null, null);
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("effect_id", str);
                contentValues.put("count", Integer.valueOf(iLIZJ));
                if (cursorQuery.getCount() == 0) {
                    writableDatabase.insert("live_effect_count", null, contentValues);
                } else {
                    writableDatabase.update("live_effect_count", contentValues, "effect_id=?", new String[]{str});
                }
                cursorQuery.close();
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ef.liv298", "saefusecoudat", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("LiveEffectSQLHelper", th);
                    writableDatabase.close();
                    liveEffectSQLHelper.LIZLLL("updateEffectUseCount", false);
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        writableDatabase.close();
        liveEffectSQLHelper.LIZLLL("updateEffectUseCount", false);
    }
}
