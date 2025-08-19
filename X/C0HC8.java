package X;

import android.content.ContentValues;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.MultiProcessSharedProvider;

/* renamed from: X.0HC8, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HC8 {
    public final Context LIZ;
    public final ContentValues LIZIZ = new ContentValues();

    public final synchronized void LIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZ.getContentResolver(), MultiProcessSharedProvider.getContentUri(this.LIZ, "key", "type"), this.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider$Editor", "app1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C0HC8(Context context) {
        this.LIZ = context.getApplicationContext();
    }
}
