package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IPD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPD {
    public static SharedPreferences LIZ;
    public static volatile C0IPD LIZIZ;

    public static C0IPD LIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C0IPD.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0IPD(context);
                }
            }
        }
        return LIZIZ;
    }

    public C0IPD(Context context) {
        if (context != null && !TextUtils.isEmpty("zlink_sdk_sp.prefs")) {
            try {
                LIZ = KevaSpAopHook.getSharedPreferences(context, "zlink_sdk_sp.prefs", 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.SharedPreferencesHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
