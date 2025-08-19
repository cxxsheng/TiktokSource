package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2374709Cc {
    public static final /* synthetic */ int LIZ = 0;

    public static Cursor LIZIZ(C0H2Z dbHelper) {
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        SQLiteDatabase writableDatabase = dbHelper.getWritableDatabase();
        try {
            try {
                return writableDatabase.query("CertificateDatabase", null, null, null, null, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.da.cer2", "qcer1tainf1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                writableDatabase.close();
                return null;
            }
        } finally {
            writableDatabase.close();
        }
    }

    public static void LIZ(C0H2Z dbHelper, CertificateTaskStruct certificateTaskInfo) {
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        SQLiteDatabase writableDatabase = dbHelper.getWritableDatabase();
        try {
            try {
                writableDatabase.delete("CertificateDatabase", "downloadId = ?", new String[]{certificateTaskInfo.getDownloadId()});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.da.cer2", "delcer1tai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            writableDatabase.close();
        }
    }
}
