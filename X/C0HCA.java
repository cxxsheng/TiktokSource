package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.AuthTokenMultiProcessSharedProvider;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HCA, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HCA {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final SharedPreferences LIZJ;

    public final C0HC9 LIZ() {
        return new C0HC9(this.LIZ);
    }

    public final String LIZIZ(String str) {
        try {
            if (this.LIZIZ) {
                String string = this.LIZJ.getString(str, "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mSharedPreferences main getString get key = ");
                sb.append(str);
                sb.append(" value = ");
                sb.append(C0VZ8.LJIIIZ(string));
                C0VYC.LIZ("AuthTokenMultiProcessShared", StringBuilderCache.release(sb));
                return string;
            }
            String stringValue = AuthTokenMultiProcessSharedProvider.getStringValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), AuthTokenMultiProcessSharedProvider.getContentUri(this.LIZ, str, "string"), null, null, null, null), "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" MultiProcessShared getString get key = ");
            sb2.append(str);
            sb2.append(" value = ");
            sb2.append(C0VZ8.LJIIIZ(stringValue));
            C0VYC.LIZ("AuthTokenMultiProcessShared", StringBuilderCache.release(sb2));
            return stringValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider$MultiProcessShared", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(th);
            return "";
        }
    }

    public C0HCA(Context context, String str, boolean z) {
        this.LIZIZ = z;
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        AuthTokenMultiProcessSharedProvider.sSpName = str;
        this.LIZJ = KevaSpAopHook.getSharedPreferences(applicationContext.getApplicationContext(), AuthTokenMultiProcessSharedProvider.sSpName, 4);
        C0VYC.LIZ("AuthTokenMultiProcessShared", "MultiProcessShared create");
    }
}
