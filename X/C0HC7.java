package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.MultiProcessSharedProvider;

/* renamed from: X.0HC7, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HC7 {
    public final Context LIZ;

    public C0HC7(Context context) {
        this.LIZ = context.getApplicationContext();
        Logger.debug();
    }

    public final String LIZ(String str, String str2) {
        try {
            return MultiProcessSharedProvider.getStringValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), MultiProcessSharedProvider.getContentUri(this.LIZ, str, "string"), null, null, null, null), str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider$MultiProcessShared", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }
}
