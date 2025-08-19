package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONObject;

/* renamed from: X.11ZR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZR {
    public static volatile C11ZR LIZIZ;
    public final SQLiteDatabase LIZ;

    public static boolean LIZJ() {
        if (DownloadSetting.obtainGlobal().optInt("click_event_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    public static C11ZR LIZ() {
        if (LIZIZ == null) {
            synchronized (C11ZR.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C11ZR();
                }
            }
        }
        return LIZIZ;
    }

    public C11ZR() {
        try {
            this.LIZ = new C19584111cy(C11XO.LIZ()).getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.ev.ClickEventHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, th, "ClickEventHelper");
        }
    }

    public final boolean LIZIZ(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        boolean z = false;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                String strOptString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                cursorQuery = this.LIZ.query("click_event", C19584111cy.a, "time > ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString}, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    z = true;
                }
                cursorQuery.close();
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.ClickEventHelper", "hasClickRecord", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
