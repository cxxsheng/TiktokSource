package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.List;

/* renamed from: X.0IJE, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IJE {
    public String LIZ = "default_config";

    public final SharedPreferences LJ(Context context) {
        if (context == null) {
            return null;
        }
        if (!TextUtils.isEmpty(this.LIZ)) {
            return KevaSpAopHook.getSharedPreferences(context, this.LIZ, 0);
        }
        throw new IllegalStateException("filename can not bo null");
    }

    public final int LIZJ(Context context, String str) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return 0;
        }
        return sharedPreferencesLJ.getInt(str, 0);
    }

    public final String LJFF(Context context, String str) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return null;
        }
        return sharedPreferencesLJ.getString(str, "");
    }

    public final List LIZ(Context context, Class cls) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return null;
        }
        String string = sharedPreferencesLJ.getString("aweme_gecko_offline_host_prefix", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return JsonParseUtils.LIZIZ(string, cls);
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha2.bas11", "gar", "java/lang/Error", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha2.bas11", "gar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public final boolean LIZIZ(Context context, String str, boolean z) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return false;
        }
        return sharedPreferencesLJ.getBoolean(str, z);
    }

    public final String LJI(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return null;
        }
        return sharedPreferencesLJ.getString(str, str2);
    }

    public final void LJII(Context context, String str, boolean z) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesLJ.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final void LJIIIIZZ(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, this.LIZ, 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final void LJIIIZ(Context context, String str, long j) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesLJ.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public final void LJIIJJI(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesLJ.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final <T> T LIZLLL(Context context, String str, Class<T> cls) {
        SharedPreferences sharedPreferencesLJ = LJ(context);
        if (sharedPreferencesLJ == null) {
            return null;
        }
        String string = sharedPreferencesLJ.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (T) JsonParseUtils.LIZJ(string, cls);
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha2.bas11", "gob", "java/lang/Error", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha2.bas11", "gob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public final void LJIIJ(Context context, Object obj, String str) {
        try {
            SharedPreferences sharedPreferencesLJ = LJ(context);
            if (sharedPreferencesLJ != null && obj != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesLJ.edit();
                editorEdit.putString(str, JsonParseUtils.LIZLLL(obj));
                editorEdit.apply();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha2.bas11", "seob", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
