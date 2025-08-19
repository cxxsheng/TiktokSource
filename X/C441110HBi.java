package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441110HBi {
    public final Context LIZ;
    public final SharedPreferences LIZIZ;

    public final C441100HBh LIZ() {
        return new C441100HBh(this.LIZ);
    }

    public C441110HBi(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = KevaSpAopHook.getSharedPreferences(applicationContext.getApplicationContext(), "push_multi_process_config", 4);
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("PushService", "MultiProcessShared create");
        }
    }

    public final boolean LIZIZ(String str, boolean z) {
        try {
            if (!PushMultiProcessSharedProvider.sCurIsProviderProcess && PushMultiProcessSharedProvider.allowStartOthersProcess(this.LIZ)) {
                return PushMultiProcessSharedProvider.getBooleanValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(this.LIZ, str, "boolean"), null, null, null, null), z);
            }
            return this.LIZIZ.getBoolean(str, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider$MultiProcessShared", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    public final int LIZJ(String str, int i) {
        try {
            if (!PushMultiProcessSharedProvider.sCurIsProviderProcess && PushMultiProcessSharedProvider.allowStartOthersProcess(this.LIZ)) {
                return PushMultiProcessSharedProvider.getIntValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(this.LIZ, str, "integer"), null, null, null, null), i);
            }
            return this.LIZIZ.getInt(str, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider$MultiProcessShared", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public final long LIZLLL(String str, long j) {
        try {
            if (!PushMultiProcessSharedProvider.sCurIsProviderProcess && PushMultiProcessSharedProvider.allowStartOthersProcess(this.LIZ)) {
                return PushMultiProcessSharedProvider.getLongValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(this.LIZ, str, "long"), null, null, null, null), j);
            }
            return this.LIZIZ.getLong(str, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider$MultiProcessShared", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }

    public final String LJ(String str, String str2) {
        try {
            if (!PushMultiProcessSharedProvider.sCurIsProviderProcess && PushMultiProcessSharedProvider.allowStartOthersProcess(this.LIZ)) {
                return PushMultiProcessSharedProvider.getStringValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(this.LIZ, str, "string"), null, null, null, null), str2);
            }
            return this.LIZIZ.getString(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider$MultiProcessShared", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }
}
